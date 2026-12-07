#!/usr/bin/env python3
"""Read and shrink strings inside a Hermes bytecode file.

The v99 layout comes from hermes_dec's own parser
(site-packages/hermes_dec/parsers/hbc_file_parser.py):
  * BytecodeFileHeader with a 32-byte aligned end
  * small string table: stringCount entries, each a bit-packed u32
        isUTF16 (bit 0) | offset (bits 1-23) | length (bits 24-31)
  * overflow table: (offset, length) u32 pairs, used when length == 0xFF
  * string storage: stringStorageSize bytes

Shortening a string only needs the length bits of its own entry: the bytes
stay where they are, the tail becomes dead space, and no other entry moves.
That is the whole reason this is safe to do without a writer.
"""
from __future__ import annotations

import argparse
import struct
import sys
from pathlib import Path

OVERFLOW = 0xFF


class StringTable:
    def __init__(self, data: bytes) -> None:
        self.data = bytearray(data)
        self._parse_header()
        self._locate_table()
        self._load()

    def _parse_header(self) -> None:
        d = self.data
        if d[:8].hex() != "c61fbc03c103191f":
            raise ValueError("Not a Hermes bytecode file")
        self.version, = struct.unpack_from("<I", d, 8)
        if self.version < 97:
            raise ValueError(f"Only v97+ is handled, this is v{self.version}")
        cursor = 0x20                                   # fileLength
        (self.file_length, self.global_code_index, self.function_count,
         self.string_kind_count, self.identifier_count, self.string_count,
         self.overflow_count, self.storage_size) = struct.unpack_from("<8I", d, cursor)
        if self.storage_size == 0:
            raise ValueError("Empty string storage")

    def _locate_table(self) -> None:
        """Find the entry array by its bit-field signature, then derive the storage base.

        Several offsets satisfy the field constraints, so every candidate is scored
        by how many strings it decodes into printable ASCII or valid CJK, and the
        best one wins. A wrong guess would silently corrupt the file otherwise.
        """
        d = self.data
        count = self.string_count
        limit = min(len(d) - 4 * count, 0x60000)
        best: tuple[float, int] | None = None
        for start in range(0x80, limit, 4):
            if not self._plausible_run(start, 64):
                continue
            base = start + 4 * count
            score = self._score(base, start, count)
            if best is None or score > best[0]:
                best = (score, start)
        if best is None or best[0] < 0.5:
            raise ValueError("String table not found")
        self.table_at = best[1]
        self.storage_base = best[1] + 4 * count
        self.overflow_at = self.storage_base + self.storage_size

    def _score(self, base: int, table_at: int, count: int) -> float:
        d = self.data
        good = total = 0
        for index in range(min(count, 900)):
            entry, = struct.unpack_from("<I", d, table_at + 4 * index)
            length, offset, utf16 = (entry >> 24) & 0xFF, (entry >> 1) & 0x7FFFFF, entry & 1
            if length == OVERFLOW:
                continue
            begin = base + offset
            if begin + length > len(d):
                return 0.0
            raw = bytes(d[begin:begin + length])
            total += 1
            if utf16:
                try:
                    text = raw.decode("utf-16le")
                except UnicodeDecodeError:
                    continue
                if all(not ch.isspace() for ch in text) and text.strip():
                    good += 1
            elif raw and all(32 <= b < 127 for b in raw):
                good += 1
        return good / total if total else 0.0

    def _plausible_run(self, start: int, wanted: int) -> bool:
        d = self.data
        previous = -1
        for step in range(wanted):
            entry, = struct.unpack_from("<I", d, start + 4 * step)
            length, offset, utf16 = (entry >> 24) & 0xFF, (entry >> 1) & 0x7FFFFF, entry & 1
            if length > OVERFLOW or offset < previous or utf16 > 1:
                return False
            previous = offset
        return True

    def _load(self) -> None:
        d = self.data
        self.entries = [struct.unpack_from("<I", d, self.table_at + 4 * index)[0]
                        for index in range(self.string_count)]
        base = self.storage_base
        self.strings = []
        for index, entry in enumerate(self.entries):
            length, offset, utf16 = (entry >> 24) & 0xFF, (entry >> 1) & 0x7FFFFF, entry & 1
            if length == OVERFLOW:
                real_offset, real_length = struct.unpack_from("<II", d, self.overflow_at + 8 * offset)
            else:
                real_offset, real_length = offset, length
            begin = base + real_offset
            raw = bytes(d[begin:begin + real_length * (2 if utf16 else 1)])
            text = raw.decode("utf-16le", "surrogatepass") if utf16 else "".join(chr(b) for b in raw)
            self.strings.append(text)
        self.index_of = {text: index for index, text in enumerate(self.strings)}

    # -- the patch -----------------------------------------------------------
    def shorten(self, text: str, new_length: int) -> int:
        """Keep the first new_length characters of a string; the tail goes dead."""
        index = self.index_of.get(text)
        if index is None:
            raise ValueError(f"String not found in the table: {text!r}")
        current = self.entries[index]
        utf16 = current & 1
        length = (current >> 24) & 0xFF
        if length == OVERFLOW:
            raise ValueError("This string lives in the overflow table; length change not supported here")
        if new_length >= length:
            raise ValueError(f"{text!r} is only {length} characters long, cannot shorten to {new_length}")
        actual = self.strings[index]
        if actual[:new_length] != text[:new_length] or actual[new_length:] != text[new_length:]:
            raise ValueError("Refusing to shorten: the stored bytes do not match the input")
        self.entries[index] = (current & 0x00FFFFFF) | (new_length << 24)
        return index


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("bundle", type=Path)
    parser.add_argument("--info", action="store_true", help="print the table layout")
    parser.add_argument("--find")
    parser.add_argument("--shorten", nargs=2, metavar=("TEXT", "NEW_LENGTH"))
    parser.add_argument("--output", type=Path)
    options = parser.parse_args()

    table = StringTable(options.bundle.read_bytes())
    if options.info:
        print(f"version      {table.version}")
        print(f"strings      {table.string_count}")
        print(f"table at     {table.table_at:#x}")
        print(f"storage base {table.storage_base:#x}  size {table.storage_size:#x}")
        print("first strings", table.strings[:6])
    if options.find:
        for index, text in enumerate(table.strings):
            if text == options.find:
                entry = table.entries[index]
                print(f"index {index}  entry {entry:#010x}  utf16={entry & 1} "
                      f"offset={(entry >> 1) & 0x7FFFFF:#x} length={(entry >> 24) & 0xFF}")
                break
        else:
            print("not found")
    if options.shorten:
        text, new_length = options.shorten[0], int(options.shorten[1])
        index = table.shorten(text, new_length)
        entry = table.entries[index]
        print(f"shortened index {index}: length {(entry >> 24) & 0xFF}  now reads "
              f"{table.strings_of(entry)[:new_length]!r}" if False else
              f"shortened index {index} to {new_length} characters")
        if options.output:
            for position, entry in enumerate(table.entries):
                struct.pack_into("<I", table.data, table.table_at + 4 * position, entry)
            options.output.write_bytes(bytes(table.data))
            print(f"wrote {options.output}")


if __name__ == "__main__":
    main()