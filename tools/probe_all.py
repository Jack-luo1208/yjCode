#!/usr/bin/env python3
"""
WorkBuddy 模型批量测速器

对供应商配置里的每个模型逐个发流式 chat 请求，区分：
  chat_ok       流式 200，能正常对话
  upstream_503  上游故障（可重试）
  http_400      参数/模型不兼容
  not_found     模型不存在
  non_chat      返回体无 choices（embed/rerank/vision 等非对话模型）
  timeout       超时

用法:
  python probe_all.py --key KEY [--base URL] [--concurrency 8] [--retries 2]
                      [--report report.json] [--only-failed-prev]

结果写入 report.json，供 apply_filter.py 使用。
"""

import argparse
import concurrent.futures
import json
import os
import sys
import time
import urllib.error
import urllib.request

DEFAULT_BASE = "https://x666.me/v1"
DEFAULT_CFG = r"F:\proiect\workbuddy-patch\providers.json"


def chat_stream(base, key, model, timeout=90):
    """发一个流式 chat 请求，只读第一帧判断可用性。"""
    body = json.dumps({
        "model": model,
        "messages": [{"role": "user", "content": "hi"}],
        "max_tokens": 8,
        "stream": True,
    }).encode()
    req = urllib.request.Request(
        base.rstrip("/") + "/chat/completions",
        data=body,
        headers={"Authorization": f"Bearer {key}", "Content-Type": "application/json"},
        method="POST",
    )
    try:
        with urllib.request.urlopen(req, timeout=timeout) as r:
            ctype = (r.headers.get("Content-Type") or "").lower()
            first = r.read(400).decode(errors="replace")
            if "event-stream" in ctype or first.lstrip().startswith("data:"):
                return "chat_ok", "stream 200"
            # 非流式回落
            if '"choices"' in first:
                return "chat_ok", "json 200"
            return "non_chat", first[:70]
    except urllib.error.HTTPError as e:
        raw = e.read().decode(errors="replace")
        try:
            err = json.loads(raw).get("error", {})
            code = err.get("code", "")
            msg = err.get("message", "")
        except Exception:
            code, msg = "", raw
        blob = f"{code} {msg}"
        if e.code == 503 or "503" in blob:
            return "upstream_503", blob[:70]
        if e.code == 404 or "model_not_found" in blob:
            return "not_found", blob[:70]
        if e.code == 400:
            return "http_400", blob[:70]
        return f"http_{e.code}", blob[:70]
    except Exception as e:
        name = type(e).__name__
        if "timeout" in name.lower() or "Timeout" in str(e):
            return "timeout", str(e)[:70]
        return "error", f"{name}: {e}"[:70]


def probe_one(base, key, model, retries, backoff=2.0, delay=0.0):
    """带重试的探测。只有 upstream_503 / timeout / error / http_429 会重试。"""
    retryable = {"upstream_503", "timeout", "error", "http_429"}
    attempts = []
    for i in range(retries + 1):
        if delay:
            time.sleep(delay)
        status, detail = chat_stream(base, key, model)
        attempts.append({"try": i + 1, "status": status, "detail": detail})
        if status not in retryable:
            break
        if i < retries:
            # 429 需要更长的退避
            mult = 3.0 if status == "http_429" else 1.0
            time.sleep(backoff * mult * (i + 1))
    final = attempts[-1]["status"]
    return {
        "model": model,
        "status": final,
        "ok": final == "chat_ok",
        "tries": len(attempts),
        "attempts": attempts,
    }


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--key", required=True)
    ap.add_argument("--base", default=DEFAULT_BASE)
    ap.add_argument("--concurrency", type=int, default=4)
    ap.add_argument("--retries", type=int, default=2)
    ap.add_argument("--delay", type=float, default=0.4, help="每个请求前的间隔秒数，防触发限流")
    ap.add_argument("--config", default=DEFAULT_CFG)
    ap.add_argument("--report", default=r"F:\proiect\workbuddy-patch\report.json")
    ap.add_argument("--models", nargs="*", help="只测这些模型（默认读配置里的全部）")
    args = ap.parse_args()

    if args.models:
        models = args.models
    else:
        cfg = json.load(open(args.config, encoding="utf-8"))
        models = cfg[0]["models"]

    print(f"testing {len(models)} models, concurrency={args.concurrency}, retries={args.retries}")
    t0 = time.time()

    results = []
    with concurrent.futures.ThreadPoolExecutor(max_workers=args.concurrency) as ex:
        futs = {ex.submit(probe_one, args.base, args.key, m, args.retries, 2.0, args.delay): m for m in models}
        done = 0
        for fut in concurrent.futures.as_completed(futs):
            r = fut.result()
            results.append(r)
            done += 1
            mark = "OK " if r["ok"] else "FAIL"
            print(f"  [{done:2d}/{len(models)}] {mark} {r['model']:42s} {r['status']:13s} tries={r['tries']}")

    results.sort(key=lambda r: (not r["ok"], r["model"]))
    ok = [r["model"] for r in results if r["ok"]]
    bad = [r for r in results if not r["ok"]]

    by_status = {}
    for r in bad:
        by_status.setdefault(r["status"], []).append(r["model"])

    report = {
        "base": args.base,
        "generated_at": time.strftime("%Y-%m-%dT%H:%M:%S"),
        "elapsed_s": round(time.time() - t0, 1),
        "total": len(models),
        "ok_count": len(ok),
        "fail_count": len(bad),
        "ok": ok,
        "failed": [{"model": r["model"], "status": r["status"], "tries": r["tries"]} for r in bad],
        "by_status": by_status,
        "details": results,
    }
    json.dump(report, open(args.report, "w", encoding="utf-8"), ensure_ascii=False, indent=2)

    print()
    print(f"OK   {len(ok)}/{len(models)}")
    print(f"FAIL {len(bad)}/{len(models)}")
    for st, ms in sorted(by_status.items(), key=lambda kv: -len(kv[1])):
        print(f"  {st:14s} {len(ms):3d}  {', '.join(ms[:4])}{' ...' if len(ms) > 4 else ''}")
    print()
    print(f"report -> {args.report}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
