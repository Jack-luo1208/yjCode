#!/usr/bin/env python3
"""Swap the Hermes bundle inside an APK and re-sign it.

Resources are never recompiled: the entry is replaced byte for byte in the ZIP,
then aligned and signed. That keeps the resource table and every other entry
exactly as the base APK shipped them, which is the only way to be sure the
patched bundle is the only thing that changed.
"""
from __future__ import annotations

import argparse
import hashlib
import os
import secrets
import subprocess
import tempfile
import zipfile
from pathlib import Path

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


def check_footer(path: Path) -> None:
    """Hermes refuses a bundle whose trailing SHA-1 does not cover the rest."""
    data = path.read_bytes()
    expected = data[-20:]
    actual = hashlib.sha1(data[:-20]).digest()
    if expected != actual:
        raise SystemExit("Bundle footer mismatch: Hermes would refuse to load it")
    print(f"footer ok ({len(data)} bytes, sha1 {actual.hex()[:16]}…)")


def build(base: Path, bundle: Path, sdk: Path, output: Path) -> None:
    if output.suffix.lower() != ".apk" or output.exists() or not output.parent.is_dir():
        raise SystemExit("Use a new APK filename in an existing output directory")
    tools = sdk / "build-tools" / "35.0.0"
    align, aapt = tools / "zipalign.exe", tools / "aapt.exe"
    signer = tools / "lib" / "apksigner.jar"
    for path in (align, aapt, signer):
        if not path.is_file():
            raise FileNotFoundError(path)
    check_footer(bundle)

    with tempfile.TemporaryDirectory(prefix="wb-bundle-", dir=output.parent) as temp:
        work = Path(temp)
        raw, aligned, signed = (work / name for name in ("raw.apk", "aligned.apk", "signed.apk"))
        with zipfile.ZipFile(base) as original, zipfile.ZipFile(raw, "x") as archive:
            archive.comment = original.comment
            replaced = False
            for entry in original.infolist():
                if is_signature(entry.filename):
                    continue
                if entry.filename == "assets/index.android.bundle":
                    archive.writestr(entry, bundle.read_bytes())
                    replaced = True
                else:
                    archive.writestr(entry, original.read(entry))
            if not replaced:
                raise SystemExit("Base APK has no assets/index.android.bundle")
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

        with zipfile.ZipFile(base) as original, zipfile.ZipFile(signed) as result:
            names = {name for name in original.namelist() if not is_signature(name)}
            if names != {name for name in result.namelist() if not is_signature(name)}:
                raise SystemExit("ZIP entry list changed")
            for name in names - {"assets/index.android.bundle"}:
                if original.read(name) != result.read(name):
                    raise SystemExit(f"Unrelated entry changed: {name}")
        with signed.open("rb") as src, output.open("xb") as dst:
            while block := src.read(1024 * 1024):
                dst.write(block)
    print(f"APK: {output}\nSHA256: {sha256(output)}")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--base", type=Path, required=True)
    parser.add_argument("--bundle", type=Path, required=True)
    parser.add_argument("--sdk", type=Path, required=True)
    parser.add_argument("--output", type=Path, required=True)
    options = parser.parse_args()
    build(options.base.resolve(), options.bundle.resolve(), options.sdk.resolve(), options.output.resolve())


if __name__ == "__main__":
    main()