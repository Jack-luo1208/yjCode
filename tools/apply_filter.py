#!/usr/bin/env python3
"""
用测速报告过滤供应商模型清单，并写回设备。

用法:
  python apply_filter.py [--report report.json] [--keep 400,410,429]
                         [--dry-run] [--push]

默认只删除"确定不可用"的状态：not_found / http_400 / http_410
http_429（限流）和时间类失败默认保留，它们属于临时故障。
"""

import argparse
import json
import os
import subprocess
import sys

ADB = r"C:\tools\platform-tools\adb.exe"
SERIAL = "AVAY025429000719"
PKG = "ai.workbuddy.mobile"
REMOTE = "files/workbuddy-providers.json"

HERE = r"F:\proiect\workbuddy-patch"
LOCAL_CFG = os.path.join(HERE, "providers.json")
LOCAL_REPORT = os.path.join(HERE, "report.json")

# 临时性失败：默认保留，可通过 --drop 强制删除
TRANSIENT = {"http_429", "timeout", "error"}


def push_cfg(path):
    data = open(path, "rb").read()
    p = subprocess.run(
        [ADB, "-s", SERIAL, "shell", "run-as", PKG, "tee", REMOTE],
        input=data, capture_output=True,
    )
    if p.returncode != 0:
        raise RuntimeError(p.stderr.decode(errors="replace"))
    print(f"pushed {len(data)} bytes -> {REMOTE}")


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--report", default=LOCAL_REPORT)
    ap.add_argument("--config", default=LOCAL_CFG)
    ap.add_argument("--keep", default="", help="额外保留的状态，逗号分隔")
    ap.add_argument("--drop", default="", help="额外删除的状态，逗号分隔")
    ap.add_argument("--dry-run", action="store_true")
    ap.add_argument("--push", action="store_true", help="写回设备")
    args = ap.parse_args()

    report = json.load(open(args.report, encoding="utf-8"))
    cfg = json.load(open(args.config, encoding="utf-8"))

    keep_extra = {s.strip() for s in args.keep.split(",") if s.strip()}
    drop_extra = {s.strip() for s in args.drop.split(",") if s.strip()}

    status_of = {d["model"]: d["status"] for d in report["details"]}

    for prov in cfg:
        before = list(prov.get("models", []))
        kept, removed = [], []
        for m in before:
            st = status_of.get(m, "untested")
            if st == "chat_ok" or st in keep_extra:
                kept.append(m)
            elif st in TRANSIENT and st not in drop_extra:
                kept.append(m)          # 临时故障默认保留
            elif st == "untested":
                kept.append(m)          # 没测过的保留
            else:
                removed.append((m, st))
        prov["models"] = kept
        print(f"provider {prov['name']}: {len(before)} -> {len(kept)} models (removed {len(removed)})")
        for m, st in removed:
            print(f"   - {m:44s} {st}")

    out = os.path.join(HERE, "providers.filtered.json")
    json.dump(cfg, open(out, "w", encoding="utf-8"), ensure_ascii=False)
    print(f"\nwritten -> {out}")

    if args.dry_run:
        print("dry-run: not pushing")
        return 0

    if args.push:
        push_cfg(out)
        print("restarting app...")
        subprocess.run([ADB, "-s", SERIAL, "shell", "am", "force-stop", PKG], capture_output=True)
        subprocess.run([ADB, "-s", SERIAL, "shell", "am", "start", "-n", f"{PKG}/.MainActivity"], capture_output=True)
        print("done")
    else:
        print("add --push to write to device")
    return 0


if __name__ == "__main__":
    sys.exit(main())
