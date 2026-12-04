#!/usr/bin/env python3
"""从设备导出/写回 workbuddy-providers.json（二进制安全，UTF-8）。"""
import subprocess
import sys

ADB = r"C:\tools\platform-tools\adb.exe"
SERIAL = "AVAY025429000719"
PKG = "ai.workbuddy.mobile"
REMOTE = "files/workbuddy-providers.json"
LOCAL = r"F:\proiect\workbuddy-patch\providers.json"


def sh(*args, binary=True):
    p = subprocess.run([ADB, "-s", SERIAL, *args], capture_output=True)
    if p.returncode != 0:
        raise RuntimeError(p.stderr.decode(errors="replace"))
    return p.stdout if binary else p.stdout.decode(errors="replace")


def pull():
    data = sh("exec-out", "run-as", PKG, "cat", REMOTE)
    open(LOCAL, "wb").write(data)
    text = data.decode("utf-8")
    print(f"pulled {len(data)} bytes -> {LOCAL}")
    print(text[:200] + ("..." if len(text) > 200 else ""))
    return data


def push():
    data = open(LOCAL, "rb").read()
    print(f"pushing {len(data)} bytes")
    # run-as 下用 dd 覆写，避免 cat 重定向的编码问题
    for chunk_cmd in ("sh", "-c", f"run-as {PKG} dd of={REMOTE} bs=4096 2>/dev/null"):
        pass
    p = subprocess.run(
        [ADB, "-s", SERIAL, "shell", "run-as", PKG, "tee", REMOTE],
        input=data, capture_output=True,
    )
    if p.returncode != 0:
        print("tee failed:", p.stderr.decode(errors="replace"))
        return False
    print("pushed ok")
    return True


if __name__ == "__main__":
    cmd = sys.argv[1] if len(sys.argv) > 1 else "pull"
    if cmd == "pull":
        pull()
    elif cmd == "push":
        push()
    else:
        print("usage: sync_cfg.py pull|push")
