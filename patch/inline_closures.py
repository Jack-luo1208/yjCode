"""Inline closure stubs and resolve `closure_N_M` against the module factory.

`/* body not rendered: F1217 */` means the decompiler had the function but
did not render it into the parent. Each of those functions does exist in its
own file, and the disassembly says exactly what its `closure_1_M` references
mean:

    GetParentEnvironment r1, 0     -- r1 is the direct parent environment
    LoadFromEnvironment r0, r1, 2  -- r0 = r1[2], rendered as closure_1_2

So prefix 1 is the parent environment, which for a Metro module factory is
the factory's own environment -- the one that declared `closure_0` through
`closure_3`. The rewrite is therefore `closure_1_M` -> `closure_M`. Prefixes
of 2 and above reach the Metro runtime environment and are left untouched,
as are the large ones like `closure_129_M`, which are decompiler artifacts
with no environment behind them.

The insight that makes this safe without a full scope analysis: the loader
is an oracle. A rewrite that is right makes a module load that previously
threw; a rewrite that is wrong breaks one that worked. So each module is
compared against its own baseline and reverted when it regresses.
"""

from __future__ import annotations

import argparse
import re
import shutil
import subprocess
import sys
from pathlib import Path

STUB = re.compile(r"\{\s*/\*\s*body not rendered:\s*F(\d+)\s*\*/\s*\}")
# `closure_1_M` -- prefix 1 only. Prefix 2+ and the artifact prefixes are left alone.
PARENT_SLOT = re.compile(r"(?<![\w$])closure_1_(\d+)(?![\w$])")
# Own-environment creation. A function carrying any of these has slots of its
# own, so its `closure_1_M` may name its own environment rather than the
# parent's, and inlining it would silently capture the wrong variable.
OWN_ENV = re.compile(r"\b(NewEnvironment|CreateEnvironment|GetEnvironment)\b")
# A walk further up than the direct parent reaches the Metro runtime, which
# the module scope does not hold.
DEEP_PARENT = re.compile(r"GetParentEnvironment\s+r\d+,\s*[1-9]")


def eligible(decompiled: Path, function_id: int, tool: Path, bundle: Path) -> bool:
    """True when a stub target's closure references are all direct-parent reads.

    Verified from the disassembly rather than inferred from the rendered names,
    because the same spelling `closure_1_M` names a parent slot in one function
    and the function's own slot in another. Anything with its own environment,
    or that walks above the direct parent, is left as a stub.
    """
    path = locate(decompiled, function_id)
    if path is None or not tool.is_file() or not bundle.is_file():
        return False
    try:
        out = subprocess.run([str(tool), "disasm", str(bundle), "--function",
                              str(function_id)], capture_output=True, timeout=60)
    except subprocess.TimeoutExpired:
        return False
    if out.returncode != 0:
        return False
    text = out.stdout.decode("utf-8", "replace")
    if OWN_ENV.search(text) or DEEP_PARENT.search(text):
        return False
    # Every environment register must come from a direct-parent walk, which is
    # the only shape whose slots the module factory can supply.
    return "GetParentEnvironment" in text


def locate(root: Path, function_id: int) -> Path | None:
    chunk = (function_id // 500) * 500
    path = root / f"f{chunk:05d}-{chunk + 499:05d}" / f"f{function_id:05d}.js"
    return path if path.is_file() else None


def body_of(text: str) -> tuple[dict, str] | None:
    """Split a decompiled file into its parameter list and body text."""
    open_at = text.find("{")
    if open_at < 0:
        return None
    close_at = matching_brace(text, open_at)
    if close_at < 0:
        return None
    params = text[:open_at]
    declared = [p.strip() for p in re.search(r"\(([^)]*)\)", params).group(1).split(",")] \
        if re.search(r"\(([^)]*)\)", params) else []
    return {"names": [p for p in declared if p]}, text[open_at + 1:close_at]


def matching_brace(text: str, open_at: int) -> int:
    depth = 0
    index = open_at
    inside = None
    while index < len(text):
        char = text[index]
        if inside:
            if char == "\\":
                index += 2
                continue
            if char == inside:
                inside = None
        elif char in "\"'`":
            inside = char
        elif char == "{":
            depth += 1
        elif char == "}":
            depth -= 1
            if depth == 0:
                return index
        index += 1
    return -1


def _retry(source: str, root: Path, seen: set[int], depth: int = 0,
           eligible_cache: dict | None = None, tool: Path | None = None,
           bundle: Path | None = None) -> tuple[str, int, int]:
    if depth > 3:
        return source, 0, 0
    cache = eligible_cache if eligible_cache is not None else {}
    inlined = 0
    unresolved = 0
    guard = set(seen)

    def replace(match: re.Match[str]) -> str:
        nonlocal inlined, unresolved
        target_id = int(match.group(1))
        if target_id in guard:
            unresolved += 1
            return match.group(0)
        if target_id not in cache and tool is not None and bundle is not None:
            cache[target_id] = eligible(root, target_id, tool, bundle)
        if not cache.get(target_id, False):
            unresolved += 1
            return match.group(0)
        path = locate(root, target_id)
        if path is None:
            unresolved += 1
            return match.group(0)
        split = body_of(path.read_text(encoding="utf-8"))
        if split is None:
            unresolved += 1
            return match.group(0)
        _params, body = split
        guard.add(target_id)
        body, nested, nested_missed = _retry(source=body, root=root, seen=guard,
                                           depth=depth + 1, eligible_cache=cache,
                                           tool=tool, bundle=bundle)
        inlined += 1 + nested
        unresolved += nested_missed
        # The wrapper in the parent may declare no parameters while the real
        # function takes several, and its body refers to them by name. Declare
        # them locally: nothing declares `argN` in module scope once Metro's
        # positional names replace the signature, so this shadows nothing and
        # restores the function's real arity.
        declared = _params.get("names", [])
        if declared:
            body = "  var " + ", ".join(declared) + ";\n" + body
        return "{\n" + PARENT_SLOT.sub(r"closure_\1", body) + "\n}"

    return STUB.sub(replace, source), inlined, unresolved


def verify(root: Path) -> dict:
    script = (
        "const {load}=require('./require.js');"
        "const reg=require('./registry.json');"
        "const out=[];"
        "for(const k of Object.keys(reg)){"
        "  try{load(Number(k));out.push([k,'ok','']);}"
        "  catch(e){const m=String(e.message).match(/^([A-Za-z_$][\\w$]*|HermesBuiltin) is not defined/);"
        "    out.push([k,'fail',m?('missing:'+m[1]):(e.constructor.name+': '+String(e.message).replace(/[0-9]+/g,'N').slice(0,44))]);}}"
        "console.log(JSON.stringify(out));"
    )
    done = subprocess.run(["node", "-e", script], cwd=str(root.resolve()),
                          capture_output=True, timeout=900)
    rows = json.loads(done.stdout.decode("utf-8", "replace").strip().splitlines()[-1])
    return {int(module): state for module, state, _ in rows}


import json  # noqa: E402  (used by verify)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("modules", type=Path, help="source/modules")
    parser.add_argument("decompiled", type=Path)
    parser.add_argument("--revert-on-regression", action="store_true",
                        help="keep the original for any module that stops loading")
    parser.add_argument("--tool", type=Path, default=None, help="hermes-decomp.exe")
    parser.add_argument("--bundle", type=Path, default=None, help="the .hbc bundle")
    options = parser.parse_args()

    before = verify(options.modules.parent)
    baseline = options.modules.parent / ".baseline"
    if baseline.exists():
        shutil.rmtree(baseline)
    baseline.mkdir()
    for path in options.modules.glob("m*.js"):
        shutil.copyfile(path, baseline / path.name)

    total_inlined = 0
    cache: dict[int, bool] = {}
    for path in sorted(options.modules.glob("m*.js")):
        original = path.read_text(encoding="utf-8")
        rewritten, inlined, _ = _retry(original, options.decompiled, set(),
                                        eligible_cache=cache, tool=options.tool,
                                        bundle=options.bundle)
        total_inlined += inlined
        if rewritten != original:
            path.write_text(rewritten, encoding="utf-8")

    after = verify(options.modules.parent)

    gained = [m for m, state in after.items() if state == "ok" and before.get(m) != "ok"]
    lost = [m for m, state in after.items() if state != "ok" and before.get(m) == "ok"]
    ok_after = sum(1 for s in after.values() if s == "ok")
    ok_before = sum(1 for s in before.values() if s == "ok")
    print(f"loaded before: {ok_before}/{len(before)}")
    print(f"loaded after:  {ok_after}/{len(after)}")
    print(f"stubs inlined: {total_inlined}")
    print(f"modules gained: {len(gained)} {gained[:12]}")
    print(f"modules lost:   {len(lost)} {lost[:12]}")

    if options.revert_on_regression and lost:
        for module in lost:
            name = f"m{module:05d}.js"
            saved = baseline / name
            if saved.is_file():
                shutil.copyfile(saved, options.modules / name)
        print(f"reverted {len(lost)} regressed modules")
        ok_after = sum(1 for s in verify(options.modules.parent).values() if s == "ok")
        print(f"loaded after revert: {ok_after}")


if __name__ == "__main__":
    sys.exit(main())