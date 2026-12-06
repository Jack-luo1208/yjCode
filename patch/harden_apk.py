#!/usr/bin/env python3
"""Harden the yjCode APK: unlock rotation, drop debuggable/backup, neutralise the
hardcoded LAN IP in the cleartext allowlist. Manifest and resource XML only."""
from __future__ import annotations

import argparse
import hashlib
import os
import secrets
import struct
import subprocess
import tempfile
import zipfile
from pathlib import Path

BASE_SHA256 = "3eae0d2c0e050bea8dadd2001a73ad31362c680eb88b56a79019471a416abddb"
SIGN_PASSWORD = "WB_YJCODE_SIGN_PASSWORD"

# android: attribute resource IDs we touch
ATTR_DEBUGGABLE = 0x0101000F
ATTR_SCREEN_ORIENTATION = 0x0101001E
ATTR_ALLOW_BACKUP = 0x01010280

TYPE_INT_DEC = 0x10
TYPE_INT_BOOLEAN = 0x12
FULL_SENSOR = 10  # SCREEN_ORIENTATION_FULL_SENSOR

TARGET_IP = "192.168.5.170"

CHUNK_STRING_POOL = 0x0001
CHUNK_RESOURCE_MAP = 0x0180
CHUNK_START_ELEMENT = 0x0102
CHUNK_END_ELEMENT = 0x0103
CHUNK_CDATA = 0x0104


def run(*command: str | Path, env: dict[str, str] | None = None) -> None:
    subprocess.run([str(arg) for arg in command], check=True, env=env)


def sha256(path: Path) -> str:
    with path.open("rb") as file:
        return hashlib.file_digest(file, "sha256").hexdigest()


def is_signature(name: str) -> bool:
    parts = name.upper().split("/")
    return (len(parts) == 2 and parts[0] == "META-INF" and
            (parts[1] == "MANIFEST.MF" or parts[1].startswith("SIG-") or
             parts[1].endswith((".SF", ".RSA", ".DSA", ".EC"))))


def read_length(buf: bytes, pos: int, utf8: bool) -> tuple[int, int]:
    if utf8:
        first = buf[pos]
        if first & 0x80:
            return ((first & 0x7F) << 8) | buf[pos + 1], pos + 2
        return first, pos + 1
    first, = struct.unpack_from("<H", buf, pos)
    if first & 0x8000:
        second, = struct.unpack_from("<H", buf, pos + 2)
        return ((first & 0x7FFF) << 16) | second, pos + 4
    return first, pos + 2


def read_string(buf: bytes, pos: int, utf8: bool) -> str:
    if utf8:
        _, pos = read_length(buf, pos, True)
        size, pos = read_length(buf, pos, True)
        return buf[pos:pos + size].decode("utf-8")
    units, pos = read_length(buf, pos, False)
    return buf[pos:pos + units * 2].decode("utf-16le")


class Axml:
    """Minimal reader/writer for Android binary XML: enough to patch attribute
    values and string references without touching the chunk tree."""

    def __init__(self, data: bytes) -> None:
        kind, header, size = struct.unpack_from("<HHI", data)
        if kind != 0x0003 or header != 8 or size != len(data):
            raise ValueError("Not Android binary XML")
        self.data = bytearray(data)
        pool_kind, pool_header, pool_size = struct.unpack_from("<HHI", data, 8)
        if pool_kind != CHUNK_STRING_POOL:
            raise ValueError("String pool must be the first chunk")
        self.pool_at = 8
        self.pool_size = pool_size
        count, _, flags, strings_start, _ = struct.unpack_from("<5I", data, 16)
        self.utf8 = bool(flags & 0x100)
        base = self.pool_at + strings_start
        offsets = struct.unpack_from(f"<{count}I", data, self.pool_at + pool_header)
        self.strings = [read_string(data, base + offset, self.utf8) for offset in offsets]
        self.resource_map: dict[int, int] = {}
        offset = self.pool_at + pool_size
        while offset + 8 <= len(data):
            ctype, chead, csize = struct.unpack_from("<HHI", data, offset)
            if csize == 0 or offset + csize > len(data):
                break
            if ctype == CHUNK_RESOURCE_MAP:
                ids = struct.unpack_from(f"<{(csize - chead) // 4}I", data, offset + chead)
                self.resource_map = {index: rid for index, rid in enumerate(ids) if rid}
            offset += csize

    def attributes(self):
        """Yield (chunk offset, attribute offset) for every attribute in the file."""
        offset = self.pool_at + self.pool_size
        while offset + 8 <= len(self.data):
            ctype, chead, csize = struct.unpack_from("<HHI", self.data, offset)
            if csize == 0 or offset + csize > len(self.data):
                return
            if ctype == CHUNK_START_ELEMENT:
                attribute_start, attribute_size, attribute_count = struct.unpack_from(
                    "<HHH", self.data, offset + chead + 8)
                for index in range(attribute_count):
                    at = offset + chead + attribute_start + index * attribute_size
                    if at + 20 <= offset + csize:
                        yield offset, at
            offset += csize

    def set_attribute(self, rid: int, value: int, data_type: int) -> int:
        """Set one attribute's typed value. Returns how many were changed."""
        if not self.resource_map:
            raise ValueError("No resource map: cannot resolve attribute ids")
        changed = 0
        for _, at in self.attributes():
            name_index, = struct.unpack_from("<I", self.data, at + 4)
            if self.resource_map.get(name_index) != rid:
                continue
            struct.pack_into("<HBB", self.data, at + 12, 8, 0, data_type)
            struct.pack_into("<I", self.data, at + 16, value)
            changed += 1
        return changed

    def string_index(self, text: str) -> int:
        return self.strings.index(text)

    def remove_domain(self, host: str) -> int:
        """Delete the <domain>host</domain> element and shrink every enclosing size.

        Android rejects duplicate domains, so repointing the string to an existing
        entry crashes at launch; the element has to go.
        """
        source = self.string_index(host)
        stack: list[tuple[int, int]] = []   # (chunk offset, size) of open elements
        offset = self.pool_at + self.pool_size
        while offset + 8 <= len(self.data):
            ctype, chead, csize = struct.unpack_from("<HHI", self.data, offset)
            if csize == 0 or offset + csize > len(self.data):
                break
            if ctype == CHUNK_START_ELEMENT:
                stack.append((offset, csize))
            elif ctype == CHUNK_END_ELEMENT:
                if stack:
                    stack.pop()
            elif ctype == CHUNK_CDATA:
                # ResXMLTree_cdataExt stores the string ref right after the node header.
                value, = struct.unpack_from("<I", self.data, offset + chead)
                if value == source:
                    if not stack:
                        raise ValueError(f"{host} appears outside any element")
                    domain_at = stack[-1][0]
                    end_at = self._matching_end(offset, csize)
                    span = end_at + self._chunk_size(end_at) - domain_at
                    # Element chunks do not span their children, so only the file
                    # total needs to shrink.
                    self._shrink_file(span)
                    del self.data[domain_at:domain_at + span]
                    return 1
            offset += csize
        return 0

    def _chunk_size(self, at: int) -> int:
        return struct.unpack_from("<I", self.data, at + 4)[0]

    def _shrink(self, at: int, amount: int) -> None:
        size = self._chunk_size(at)
        if size <= amount:
            raise ValueError("Enclosing element smaller than the removed range")
        struct.pack_into("<I", self.data, at + 4, size - amount)

    def _shrink_file(self, amount: int) -> None:
        total, = struct.unpack_from("<I", self.data, 4)
        struct.pack_into("<I", self.data, 4, total - amount)

    def _matching_end(self, cdata_at: int, cdata_size: int) -> int:
        """Offset of the end-element chunk that closes the element holding this cdata."""
        offset = cdata_at + cdata_size
        while offset + 8 <= len(self.data):
            ctype, _, csize = struct.unpack_from("<HHI", self.data, offset)
            if csize == 0:
                break
            if ctype == CHUNK_END_ELEMENT:
                return offset
            offset += csize
        raise ValueError("Unclosed element around the removed cdata")

    def dump_strings(self) -> list[str]:
        return list(self.strings)


def patch_manifest(data: bytes) -> tuple[bytes, list[str]]:
    xml = Axml(data)
    notes = []
    for rid, value, dtype, label in (
        (ATTR_SCREEN_ORIENTATION, FULL_SENSOR, TYPE_INT_DEC, "screenOrientation -> fullSensor"),
        (ATTR_DEBUGGABLE, 0, TYPE_INT_BOOLEAN, "debuggable -> false"),
        (ATTR_ALLOW_BACKUP, 0, TYPE_INT_BOOLEAN, "allowBackup -> false"),
    ):
        count = xml.set_attribute(rid, value, dtype)
        if count != 1:
            raise ValueError(f"Expected exactly one {label.split(' ->')[0]} attribute, found {count}")
        notes.append(label)
    return bytes(xml.data), notes


def patch_network_config(data: bytes) -> tuple[bytes, list[str]]:
    xml = Axml(data)
    if TARGET_IP not in xml.strings:
        raise ValueError(f"{TARGET_IP} is not in the network security config")
    count = xml.remove_domain(TARGET_IP)
    if count != 1:
        raise ValueError(f"Expected one <domain> for {TARGET_IP}, found {count}")
    # The pool keeps the unused string; nothing references it any more.
    return bytes(xml.data), [f"<domain>{TARGET_IP}</domain> removed from the cleartext allowlist"]


def assemble(base: Path, output: Path, manifest: bytes, netsec: bytes) -> None:
    targets = {"AndroidManifest.xml": manifest, "res/xml/network_security_config.xml": netsec}
    with zipfile.ZipFile(base) as original, zipfile.ZipFile(output, "x") as archive:
        archive.comment = original.comment
        for entry in original.infolist():
            if is_signature(entry.filename):
                continue
            payload = targets.pop(entry.filename, None)
            archive.writestr(entry, payload if payload is not None else original.read(entry))
        if targets:
            raise ValueError(f"APK is missing entries: {sorted(targets)}")


def build(base: Path, sdk: Path, output: Path) -> None:
    if output.suffix.lower() != ".apk" or output.exists() or not output.parent.is_dir():
        raise ValueError("Use a new APK filename in an existing output directory")
    if sha256(base) != BASE_SHA256:
        raise ValueError("Input is not the verified yjCode APK")
    tools = sdk / "build-tools" / "35.0.0"
    align, aapt = tools / "zipalign.exe", tools / "aapt.exe"
    signer = tools / "lib" / "apksigner.jar"
    for path in (align, aapt, signer):
        if not path.is_file():
            raise FileNotFoundError(path)

    with zipfile.ZipFile(base) as archive:
        manifest, manifest_notes = patch_manifest(archive.read("AndroidManifest.xml"))
        netsec, netsec_notes = patch_network_config(archive.read("res/xml/network_security_config.xml"))
    for note in manifest_notes + netsec_notes:
        print("  patched:", note)

    with tempfile.TemporaryDirectory(prefix="wb-harden-", dir=output.parent) as temp:
        work = Path(temp)
        raw, aligned, signed = (work / name for name in ("raw.apk", "aligned.apk", "signed.apk"))
        assemble(base, raw, manifest, netsec)
        run(align, "-P", "16", "4", raw, aligned)

        keystore = work / "yjcode.p12"
        env = dict(os.environ, **{SIGN_PASSWORD: secrets.token_urlsafe(24)})
        run("keytool", "-genkeypair", "-noprompt", "-keystore", keystore, "-storetype", "PKCS12",
            "-alias", "yjcode", "-dname", "CN=yjCode", "-keyalg", "RSA", "-keysize", "2048",
            "-validity", "3650", "-storepass:env", SIGN_PASSWORD, env=env)
        run("java", "-jar", signer, "sign", "--ks", keystore, "--ks-key-alias", "yjcode",
            "--ks-pass", "env:" + SIGN_PASSWORD, "--v4-signing-enabled", "false",
            "--out", signed, aligned, env=env)
        run("java", "-jar", signer, "verify", "--print-certs", signed)
        run(align, "-c", "-P", "16", "4", signed)

        badging = subprocess.check_output([str(aapt), "dump", "badging", str(signed)]).decode("utf-8", "replace")
        if "application-debuggable" in badging:
            raise ValueError("debuggable survived the patch")
        with zipfile.ZipFile(signed) as written:
            check = Axml(written.read("AndroidManifest.xml"))
        seen = {}
        for _, at in check.attributes():
            name_index, = struct.unpack_from("<I", check.data, at + 4)
            rid = check.resource_map.get(name_index)
            if rid in (ATTR_SCREEN_ORIENTATION, ATTR_DEBUGGABLE, ATTR_ALLOW_BACKUP):
                seen[rid] = struct.unpack_from("<I", check.data, at + 16)[0]
        expected = {ATTR_SCREEN_ORIENTATION: FULL_SENSOR, ATTR_DEBUGGABLE: 0, ATTR_ALLOW_BACKUP: 0}
        for rid, value in expected.items():
            if seen.get(rid) != value:
                raise ValueError(f"attribute {rid:#010x} is {seen.get(rid)!r}, expected {value}")
        net = subprocess.check_output([str(aapt), "dump", "xmltree", str(signed),
                                       "res/xml/network_security_config.xml"]).decode("utf-8", "replace")
        if TARGET_IP in net:
            raise ValueError(f"{TARGET_IP} still present in the cleartext allowlist")

        with zipfile.ZipFile(base) as original, zipfile.ZipFile(signed) as result:
            names = {name for name in original.namelist() if not is_signature(name)}
            if names != {name for name in result.namelist() if not is_signature(name)}:
                raise ValueError("ZIP entry list changed")
            changed = {"AndroidManifest.xml", "res/xml/network_security_config.xml"}
            for name in names - changed:
                if original.read(name) != result.read(name):
                    raise ValueError(f"Unrelated entry changed: {name}")
        with signed.open("rb") as src, output.open("xb") as dst:
            while block := src.read(1024 * 1024):
                dst.write(block)
    print(f"APK: {output}\nSHA256: {sha256(output)}")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--base", type=Path, required=True)
    parser.add_argument("--sdk", type=Path, required=True)
    parser.add_argument("--output", type=Path, required=True)
    options = parser.parse_args()
    build(options.base.resolve(), options.sdk.resolve(), options.output.resolve())


if __name__ == "__main__":
    main()
