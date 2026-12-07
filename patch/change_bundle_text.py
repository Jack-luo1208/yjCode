#!/usr/bin/env python3
"""Rewrite one string inside a Hermes bytecode bundle, in place.

The bundle is segmented and Hermes ships no assembler, so rebuilding it from
the decompiled dump is not an option. What is an option: the string table
stores each string at its own (offset, length), and a shorter or
equal-length replacement fits in the bytes the old string already owned.
Changing the length bits and the bytes touches nothing else, so every other
entry stays valid. The trailing SHA-1 footer is recomputed afterwards.

Parsing and validation both go through hermes_dec's own HBCReader, which is
the tool that produced the decompiled dump in the first place. Wrong-format
guessing is what would brick the file, so this never guesses.
"""
from __future__ import annotations

import argparse
import hashlib
import struct
import sys
from pathlib import Path

from hermes_dec.parsers.hbc_file_parser import HBCReader


def parse(data: bytes):
    import io
    reader = HBCReader()
    reader.read_whole_file(io.BytesIO(data))
    return reader


def table_range(reader) -> tuple[int, int]:
    """File offsets of the small string table, from the reader's own position."""
    count = reader.header.stringCount
    # read_whole_file reads the table with one readinto of exactly 4*count bytes,
    # so its start follows directly from where the cursor ended up.
    return reader.table_start, reader.table_start + 4 * count


def locate_table(data: bytes) -> tuple[int, int, object]:
    """Walk the file exactly as HBCReader.read_whole_file does, stopping after the
    string storage, so both offsets come from the parser's own alignment rules.

    The small string table is followed by the overflow table and only then by the
    storage, which is why storage_start is not simply table_start + 4*stringCount.
    """
    import io
    buffer = io.BytesIO(data)
    reader = HBCReader()
    reader.file_buffer = buffer
    reader.read_header_from_buffer()
    reader.read_functions()
    reader.read_string_kinds()
    reader.read_identifier_hashes()
    before = buffer.tell()
    reader.read_small_string_table()
    after_table = buffer.tell()
    reader.read_overflow_string_table()
    storage_start = buffer.tell()
    table_start = after_table - 4 * reader.header.stringCount
    if table_start < before:
        raise SystemExit("String table position went backwards; parser assumptions broken")
    return table_start, storage_start, reader


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("bundle", type=Path)
    parser.add_argument("--old", required=True, help="string whose entry is retargeted")
    parser.add_argument("--repoint-to", required=True,
                        help="existing string whose storage the entry is pointed at")
    parser.add_argument("--new-length", type=int, required=True,
                        help="characters to take from the start of that storage")
    parser.add_argument("--output", type=Path)
    options = parser.parse_args()

    data = options.bundle.read_bytes()
    reader = parse(data)
    strings = reader.strings

    if options.old not in strings:
        raise SystemExit(f"string not present in the bundle: {options.old!r}")
    if options.repoint_to not in strings:
        raise SystemExit(f"source string not present in the bundle: {options.repoint_to!r}")

    indices = [index for index, text in enumerate(strings) if text == options.old]
    source_index = strings.index(options.repoint_to)
    source = reader.small_string_table[source_index]
    target = reader.small_string_table[indices[0]]
    if bool(source.isUTF16) != bool(target.isUTF16):
        raise SystemExit("source and target disagree on encoding; refusing to patch")
    if not 1 <= options.new_length <= source.length:
        raise SystemExit(f"source is {source.length} characters; new-length must be within 1..{source.length}")
    expected = options.repoint_to[:options.new_length]

    table_start, _, located = locate_table(data)
    reader = located

    data = bytearray(data)
    for index in indices:
        at = table_start + 4 * index
        utf16 = 1 if reader.small_string_table[index].isUTF16 else 0
        entry = ((options.new_length & 0xFF) << 24) | ((source.offset & 0x7FFFFF) << 1) | utf16
        struct.pack_into("<I", data, at, entry)
    # Hermes verifies a trailing SHA-1 over everything before it.
    data[-20:] = hashlib.sha1(bytes(data[:-20])).digest()

    verify = parse(bytes(data))
    changed = [i for i, (a, b) in enumerate(zip(strings, verify.strings)) if a != b]
    if changed != indices:
        raise SystemExit(f"unexpected set of changed strings: {changed} (wanted {indices})")
    for index in indices:
        if verify.strings[index] != expected:
            raise SystemExit(f"index {index} became {verify.strings[index]!r}, expected {expected!r}")

    print(f"indices {indices}: {options.old!r} -> {expected!r} "
          f"(now reads {options.new_length} chars from storage of {options.repoint_to!r})")
    if options.output:
        options.output.write_bytes(bytes(data))
        print(f"wrote {options.output}")


if __name__ == "__main__":
    main()
