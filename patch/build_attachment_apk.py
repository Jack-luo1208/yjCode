#!/usr/bin/env python3
"""Build the attachment-button test APK for the verified local v2.1.1 base."""
from __future__ import annotations

import argparse
import copy
import hashlib
import os
import re
import secrets
import subprocess
import tempfile
import zipfile
from pathlib import Path


BASE_SHA256 = "d3581812393b83562587e00eca654191cef390d348aecd78c5150ce221672da7"
HERE = Path(__file__).resolve().parent
BUTTON = "Lai/workbuddy/mobile/attachment/AttachmentButton;"
ACTIVITY = "ai/workbuddy/mobile/MainActivity.smali"
ATTACH = f"invoke-static {{p0}}, {BUTTON}->attach(Landroid/app/Activity;)V"
PICKER_RESULT = (
    f"invoke-static {{p0, p1, p2, p3}}, {BUTTON}"
    "->onPickerResult(Landroid/app/Activity;IILandroid/content/Intent;)V"
)
TEST_PASSWORD = "WB_ATTACHMENT_TEST_PASSWORD"


def run(*command: str | Path, env: dict[str, str] | None = None) -> None:
    subprocess.run([str(arg) for arg in command], check=True, env=env)


def sha256(path: Path) -> str:
    with path.open("rb") as file:
        return hashlib.file_digest(file, "sha256").hexdigest()


def patch_method(file: Path, signature: str, instruction: str, *, before: str = "return-void") -> None:
    text = file.read_text(encoding="utf-8")
    method = re.compile(r"(?m)^\.method [^\n]* " + re.escape(signature) + r"\n[\s\S]*?^\.end method$")
    matches = list(method.finditer(text))
    if len(matches) != 1:
        raise ValueError(f"Expected exactly one {signature} in {file.name}")
    match = matches[0]
    anchor = f"    {before}"
    body, count = re.subn(r"(?m)^" + re.escape(anchor) + r"$", f"    {instruction}\n\n{anchor}", match.group())
    if count != 1:
        raise ValueError(f"Expected one insertion point in {file.name}:{signature}")
    file.write_text(text[:match.start()] + body + text[match.end():], encoding="utf-8", newline="\n")


def is_signature(name: str) -> bool:
    parts = name.upper().split("/")
    return (len(parts) == 2 and parts[0] == "META-INF" and
            (parts[1] == "MANIFEST.MF" or parts[1].startswith("SIG-") or
             parts[1].endswith((".SF", ".RSA", ".DSA", ".EC"))))


def assemble_archive(base: Path, output: Path, main_dex: Path, button_dex: Path) -> None:
    with zipfile.ZipFile(base) as original, zipfile.ZipFile(output, "x") as archive:
        names = original.namelist()
        if names.count("classes.dex") != 1 or "classes2.dex" in names or len(set(names)) != len(names):
            raise ValueError("Unexpected DEX layout in the input APK")
        archive.comment = original.comment
        for entry in original.infolist():
            if not is_signature(entry.filename):
                data = main_dex.read_bytes() if entry.filename == "classes.dex" else original.read(entry)
                archive.writestr(copy.copy(entry), data)
        archive.write(button_dex, "classes2.dex", compress_type=zipfile.ZIP_DEFLATED)


def verify_payload(base: Path, signed: Path, main_dex: Path, button_dex: Path) -> None:
    with zipfile.ZipFile(base) as original, zipfile.ZipFile(signed) as result:
        original_names = {name for name in original.namelist() if not is_signature(name)}
        result_names = {name for name in result.namelist() if not is_signature(name)}
        if result_names != original_names | {"classes2.dex"}:
            raise ValueError("The APK contains unexpected entry changes")
        unchanged = original_names - {"classes.dex"}
        if any(original.read(name) != result.read(name) or
               original.getinfo(name).compress_type != result.getinfo(name).compress_type for name in unchanged):
            raise ValueError("An unrelated APK entry changed")
        if (result.read("classes.dex") != main_dex.read_bytes() or
                result.read("classes2.dex") != button_dex.read_bytes()):
            raise ValueError("The compiled DEX entries do not match the final APK")
        print(f"Verified {len(unchanged)} unchanged payload entries; only classes.dex and classes2.dex differ.", flush=True)


def build(base: Path, sdk: Path, apktool: Path, output: Path) -> None:
    if output.suffix.lower() != ".apk" or output.exists() or not output.parent.is_dir():
        raise ValueError("Use a new APK filename in an existing output directory")
    if sha256(base) != BASE_SHA256:
        raise ValueError("Input is not the verified local WorkBuddy v2.1.1 customized APK")
    tools = sdk / "build-tools" / "35.0.0"
    android = sdk / "platforms" / "android-35" / "android.jar"
    apksigner = tools / "lib" / "apksigner.jar"
    d8 = tools / "lib" / "d8.jar"
    align = tools / "zipalign.exe"
    dump = tools / "dexdump.exe"
    for path in (apktool, android, apksigner, d8, align, dump):
        if not path.is_file():
            raise FileNotFoundError(path)

    with tempfile.TemporaryDirectory(prefix="wb-attachment-", dir=output.parent) as temp:
        work = Path(temp)
        decoded = work / "decoded"
        compiled = work / "classes"
        addon = work / "addon"
        compiled.mkdir()
        addon.mkdir()

        run("java", "-jar", apktool, "d", "-r", "--no-assets", "--only-main-classes", "-o", decoded, base)
        smali = decoded / "smali"
        activity = smali / ACTIVITY
        # JADX can display obfuscated classes under a synthetic package.
        superclass = re.search(r"(?m)^\.super L([\w$-]+(?:/[\w$-]+)*);$", activity.read_text(encoding="utf-8"))
        if superclass is None:
            raise ValueError("Could not resolve the Activity superclass from the input DEX")
        host = smali / (superclass[1] + ".smali")
        patch_method(activity, "onCreate(Landroid/os/Bundle;)V", ATTACH)
        # The base method repurposes p0 for the delegate at this instruction.
        patch_method(host, "onActivityResult(IILandroid/content/Intent;)V", PICKER_RESULT,
                     before=f"iget-object p0, p0, L{superclass[1]};->F:Lf62;")
        run("java", "-jar", apktool, "b", "--no-apk", "--api-level", "24", decoded)
        main_dex = decoded / "build" / "apk" / "classes.dex"

        run("javac", "--release", "8", "-encoding", "UTF-8", "-classpath", android,
            "-d", compiled, HERE / "AttachmentButton.java")
        run("java", "-cp", d8, "com.android.tools.r8.D8", "--min-api", "24", "--lib", android,
            "--output", addon, *sorted(compiled.rglob("*.class")))
        button_dex = addon / "classes.dex"
        for dex in (main_dex, button_dex):
            run(dump, "-c", dex)

        raw, aligned, signed = (work / name for name in ("unpacked.apk", "aligned.apk", "signed.apk"))
        assemble_archive(base, raw, main_dex, button_dex)
        run(align, "-P", "16", "4", raw, aligned)

        # A separate test identity keeps the existing app and signing keys untouched.
        keystore = work / "attachment-test.p12"
        env = dict(os.environ, **{TEST_PASSWORD: secrets.token_urlsafe(24)})
        run("keytool", "-genkeypair", "-noprompt", "-keystore", keystore, "-storetype", "PKCS12",
            "-alias", "attachment-test", "-dname", "CN=WorkBuddy Attachment Test", "-keyalg", "RSA",
            "-keysize", "2048", "-validity", "365", "-storepass:env", TEST_PASSWORD, env=env)
        run("java", "-jar", apksigner, "sign", "--ks", keystore, "--ks-key-alias", "attachment-test",
            "--ks-pass", "env:" + TEST_PASSWORD, "--v4-signing-enabled", "false", "--out", signed, aligned, env=env)
        run("java", "-jar", apksigner, "verify", "--verbose", "--print-certs", signed)
        run(align, "-c", "-P", "16", "4", signed)
        verify_payload(base, signed, main_dex, button_dex)
        with signed.open("rb") as verified, output.open("xb") as deliverable:
            while block := verified.read(1024 * 1024):
                deliverable.write(block)
    print(f"Test APK: {output}\nSHA256: {sha256(output)}", flush=True)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--base", type=Path, required=True)
    parser.add_argument("--sdk", type=Path, required=True)
    parser.add_argument("--apktool", type=Path, required=True)
    parser.add_argument("--output", type=Path, required=True)
    options = parser.parse_args()
    build(options.base.resolve(), options.sdk.resolve(), options.apktool.resolve(), options.output.resolve())


if __name__ == "__main__":
    main()
