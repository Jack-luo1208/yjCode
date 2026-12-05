#!/usr/bin/env python3
"""Rebrand the verified v2.1.1 test APK to yjCode: package id, label, scheme, icon."""
from __future__ import annotations

import argparse
import copy
import hashlib
import os
import secrets
import struct
import subprocess
import tempfile
import zipfile
from pathlib import Path

BASE_SHA256 = "f428ba07654b94ebc4a3b86d47fea3910d92d0e05ca631f2578690885f5980a4"
OLD_ID, NEW_ID = "ai.workbuddy.attch2", "ai.yjcode.app"
OLD_LABEL = "WorkBuddy (Attachment Test v2)"
NEW_LABEL = "yjCode"
OLD_SCHEME, NEW_SCHEME = "wbtestap2", "yjcode"
RENAME = {
    OLD_ID: NEW_ID,
    f"{OLD_ID}.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION":
        f"{NEW_ID}.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION",
    f"{OLD_ID}.FileSystemFileProvider": f"{NEW_ID}.FileSystemFileProvider",
    f"{OLD_ID}.ClipboardFileProvider": f"{NEW_ID}.ClipboardFileProvider",
    f"{OLD_ID}.androidx-startup": f"{NEW_ID}.androidx-startup",
    OLD_LABEL: NEW_LABEL,
    OLD_SCHEME: NEW_SCHEME,
}
DENSITIES = {"mdpi": 48, "hdpi": 72, "xhdpi": 96, "xxhdpi": 144, "xxxhdpi": 192}
SIGN_PASSWORD = "WB_YJCODE_SIGN_PASSWORD"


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


def write_length(value: int, utf8: bool) -> bytes:
    if utf8:
        return bytes(((value & 0x7F) | 0x80, (value >> 8) & 0xFF)) if value > 0x7F else bytes((value,))
    return struct.pack("<HH", (value >> 16) | 0x8000, value & 0xFFFF) if value > 0x7FFF else struct.pack("<H", value)


def read_string(buf: bytes, pos: int, utf8: bool) -> str:
    if utf8:
        _, pos = read_length(buf, pos, True)      # character count
        size, pos = read_length(buf, pos, True)   # byte count
        return buf[pos:pos + size].decode("utf-8")
    units, pos = read_length(buf, pos, False)
    return buf[pos:pos + units * 2].decode("utf-16le")


def encode_string(text: str, utf8: bool) -> bytes:
    if utf8:
        raw = text.encode("utf-8")
        return write_length(len(text), True) + write_length(len(raw), True) + raw + b"\x00"
    raw = text.encode("utf-16le")
    return write_length(len(raw) // 2, False) + raw + b"\x00\x00"


def rebrand_manifest(xml: bytes) -> tuple[bytes, list[str]]:
    kind, header, size = struct.unpack_from("<HHI", xml)
    if kind != 0x0003 or header != 8 or size != len(xml):
        raise ValueError("Expected Android binary XML")
    pool_kind, pool_header, pool_size = struct.unpack_from("<HHI", xml, 8)
    if pool_kind != 0x0001:
        raise ValueError("Expected the string pool first")
    count, style_count, flags, strings_start, _ = struct.unpack_from("<5I", xml, 16)
    if style_count:
        raise ValueError("Styled string pools are not supported")
    utf8 = bool(flags & 0x100)
    offsets = struct.unpack_from(f"<{count}I", xml, 8 + pool_header)
    base = 8 + strings_start
    strings = [read_string(xml, base + offset, utf8) for offset in offsets]

    seen = set()
    replaced = []
    for index, value in enumerate(strings):
        if value in RENAME:
            strings[index] = RENAME[value]
            seen.add(value)
            replaced.append(f"{value} -> {RENAME[value]}")
    missing = set(RENAME) - seen
    if missing:
        raise ValueError(f"Manifest is missing expected identities: {sorted(missing)}")

    data = bytearray()
    new_offsets = []
    for value in strings:
        new_offsets.append(len(data))
        data.extend(encode_string(value, utf8))
    while len(data) % 4:
        data.append(0)
    strings_start = pool_header + count * 4
    pool = struct.pack("<HHI5I", 0x0001, pool_header, strings_start + len(data),
                       count, 0, flags & ~0x1, strings_start, 0)
    pool += struct.pack(f"<{count}I", *new_offsets) + bytes(data)

    tail = xml[8 + pool_size:]
    result = struct.pack("<HHI", 0x0003, 8, 8 + len(pool) + len(tail)) + pool + tail
    return result, replaced


def assemble(base: Path, output: Path, icons: Path, manifest: bytes) -> list[str]:
    icon_map = {}
    for density in DENSITIES:
        for name in ("ic_launcher.webp", "ic_launcher_round.webp"):
            source = icons / f"mipmap-{density}" / name
            if not source.is_file():
                raise FileNotFoundError(source)
            icon_map[f"res/mipmap-{density}/{name}"] = source.read_bytes()
    replaced = sorted(icon_map)
    with zipfile.ZipFile(base) as original, zipfile.ZipFile(output, "x") as archive:
        names = original.namelist()
        if len(set(names)) != len(names):
            raise ValueError("Duplicate ZIP entries in the input APK")
        archive.comment = original.comment
        for entry in original.infolist():
            if is_signature(entry.filename):
                continue
            if entry.filename == "AndroidManifest.xml":
                archive.writestr(copy.copy(entry), manifest)
            elif entry.filename in icon_map:
                archive.writestr(copy.copy(entry), icon_map.pop(entry.filename))
            else:
                archive.writestr(copy.copy(entry), original.read(entry))
        if icon_map:
            raise ValueError(f"APK is missing icon entries: {sorted(icon_map)}")
    return replaced


def build(base: Path, icons: Path, sdk: Path, output: Path) -> None:
    if output.suffix.lower() != ".apk" or output.exists() or not output.parent.is_dir():
        raise ValueError("Use a new APK filename in an existing output directory")
    if sha256(base) != BASE_SHA256:
        raise ValueError("Input is not the verified attachment test APK")
    tools = sdk / "build-tools" / "35.0.0"
    align, aapt = tools / "zipalign.exe", tools / "aapt.exe"
    signer = tools / "lib" / "apksigner.jar"
    for path in (align, aapt, signer):
        if not path.is_file():
            raise FileNotFoundError(path)

    with zipfile.ZipFile(base) as archive:
        manifest, replaced = rebrand_manifest(archive.read("AndroidManifest.xml"))
    print("Manifest strings replaced:", *replaced, sep="\n  ")

    with tempfile.TemporaryDirectory(prefix="wb-yjcode-", dir=output.parent) as temp:
        work = Path(temp)
        raw, aligned, signed = (work / name for name in ("raw.apk", "aligned.apk", "signed.apk"))
        replaced_icons = assemble(base, raw, icons, manifest)
        print(f"Replaced {len(replaced_icons)} icon files")
        run(align, "-P", "16", "4", raw, aligned)

        keystore = work / "yjcode.p12"
        env = dict(os.environ, **{SIGN_PASSWORD: secrets.token_urlsafe(24)})
        run("keytool", "-genkeypair", "-noprompt", "-keystore", keystore, "-storetype", "PKCS12",
            "-alias", "yjcode", "-dname", "CN=yjCode", "-keyalg", "RSA", "-keysize", "2048",
            "-validity", "3650", "-storepass:env", SIGN_PASSWORD, env=env)
        run("java", "-jar", signer, "sign", "--ks", keystore, "--ks-key-alias", "yjcode",
            "--ks-pass", "env:" + SIGN_PASSWORD, "--v4-signing-enabled", "false",
            "--out", signed, aligned, env=env)
        run("java", "-jar", signer, "verify", "--verbose", "--print-certs", signed)
        run(align, "-c", "-P", "16", "4", signed)

        info = subprocess.check_output([str(aapt), "dump", "badging", str(signed)]).decode("utf-8", "replace")
        if f"package: name='{NEW_ID}'" not in info:
            raise ValueError("Package id was not applied")
        if f"application-label:'{NEW_LABEL}'" not in info:
            raise ValueError("Application label was not applied")
        if "launchable-activity: name='ai.workbuddy.mobile.MainActivity'" not in info:
            raise ValueError("Launchable activity changed unexpectedly")

        tree = subprocess.check_output([str(aapt), "dump", "xmltree", str(signed),
                                        "AndroidManifest.xml"]).decode("utf-8", "replace")
        for old in (OLD_ID, OLD_LABEL, OLD_SCHEME):
            if f'"{old}"' in tree:
                raise ValueError(f"Old identity still present: {old}")

        with zipfile.ZipFile(base) as original, zipfile.ZipFile(signed) as result:
            names = {name for name in original.namelist() if not is_signature(name)}
            if names != {name for name in result.namelist() if not is_signature(name)}:
                raise ValueError("ZIP entry list changed")
            changed = {"AndroidManifest.xml"} | {name for name in names if name in replaced_icons}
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
    parser.add_argument("--icons", type=Path, required=True)
    parser.add_argument("--sdk", type=Path, required=True)
    parser.add_argument("--output", type=Path, required=True)
    options = parser.parse_args()
    build(options.base.resolve(), options.icons.resolve(), options.sdk.resolve(), options.output.resolve())


if __name__ == "__main__":
    main()
