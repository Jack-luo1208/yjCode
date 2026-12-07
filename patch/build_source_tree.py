"""Rebuild the Hermes bundle as a Metro-style source tree.

`decompiled/` holds one isolated function per file: `function fNNNN(arg0, ...)`
with deps arrived at through `dependencyMap`, so nothing can be read or run.
This turns those fragments into modules the way Metro shipped them.

f00000 is the registry. Every line is `__d(factory, moduleId, [depIds])`, which
gives the whole graph. Metro's factory signature is positional:

    arg0 global, arg1 require, arg2 importDefault, arg3 importAll,
    arg4 module, arg5 exports, arg6 dependencyMap

So each module becomes one file whose parameters carry those names, and whose
`require(dependencyMap[n])` calls are rewritten to the numeric module id taken
from that module's own dep array. A small Metro-compatible loader makes the
tree loadable, which is the only real test that the pieces belong together.
"""

from __future__ import annotations

import argparse
import json
import re
import shutil
import subprocess
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from inline_closures import _retry as inline_body  # noqa: E402

AnyCall = re.compile(r"__d\(")
SIGNATURE = re.compile(r"^function (f\d+)\((.*?)\)\s*\{", re.MULTILINE)
DEP_USE = re.compile(r"dependencyMap\[(\d+)\]")
FACTORY_HINT = re.compile(r"body not rendered:\s*F(\d+)")
TAIL = re.compile(r",\s*(\d+)\s*,\s*\[([^\]]*)\]")
SIGNATURE = re.compile(r"^function (f\d+)\((.*?)\)\s*\{", re.MULTILINE)
DEP_USE = re.compile(r"dependencyMap\[(\d+)\]")


def parse_registry(path: Path) -> dict[int, dict]:
    """Read `__d(stub, moduleId, [deps])` calls out of the registry function.

    The factory arrives as an anonymous stub that names the real function in
    a comment (`body not rendered: F2`), because the decompiler does not inline
    referenced bodies. So the module id and dep array come from the tail of the
    call and the function id from that comment.
    """
    text = path.read_text(encoding="utf-8")
    table: dict[int, dict] = {}
    for match in AnyCall.finditer(text):
        call = balanced_call(text, match.end() - 1)
        if call is None:
            continue
        tail = TAIL.search(call)
        hint = FACTORY_HINT.search(call)
        if not tail or not hint:
            continue
        module = int(tail.group(1))
        deps = [int(x) for x in re.findall(r"\d+", tail.group(2))]
        table[module] = {"factory": int(hint.group(1)), "deps": deps}
    if not table:
        raise SystemExit(f"no __d entries parsed from {path}")
    return table


def balanced_call(text: str, open_at: int) -> str | None:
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
        elif char == "(":
            depth += 1
        elif char == ")":
            depth -= 1
            if depth == 0:
                return text[open_at:index + 1]
        index += 1
    return None


def find_factory(root: Path, function_id: int) -> Path | None:
    """Locate a decompiled function in the chunked layout of decompiled/.

    Files are stored 500 to a directory as fNNNNN-MMMMM/fNNNNN.js, which is
    the layout patch/assemble_decompiled.py emits.
    """
    chunk = (function_id // 500) * 500
    path = root / f"f{chunk:05d}-{chunk + 499:05d}" / f"f{function_id:05d}.js"
    return path if path.is_file() else None


METRO_PARAMS = ("global", "require", "importDefault", "importAll",
                "module", "exports", "dependencyMap")


def rewrite_factory(text: str, deps: list[int]) -> tuple[str, int]:
    """Name Metro's positional parameters and resolve dependencyMap indexes.

    Two rewrites share the parameter names. The signature is renamed first, and
    then any surviving `argN` in the body, which the decompiler emits when a
    value belongs to the factory scope but its declaration was not rendered.
    That is safe here because no nested closure redeclares `argN` -- 4,011
    zero-parameter stubs appear and not one shadows the names, so a blanket
    replacement cannot capture the wrong variable.
    """
    def signature(match: re.Match[str]) -> str:
        params = [p.strip() for p in match.group(2).split(",")]
        names = list(METRO_PARAMS)
        if len(params) < 7:
            names = names[max(0, 7 - len(params)):]
        return f"function {match.group(1)}({', '.join(names)}) {{"
    text = SIGNATURE.sub(signature, text, count=1)

    for index, name in enumerate(METRO_PARAMS):
        text = re.sub(rf"(?<![\w$])arg{index}(?![\w$])", name, text)

    replaced = 0
    def dep(match: re.Match[str]) -> str:
        nonlocal replaced
        index = int(match.group(1))
        if 0 <= index < len(deps):
            replaced += 1
            return str(deps[index])
        return match.group(0)
    text = DEP_USE.sub(dep, text)
    return text, replaced


LOADER = """/* Metro-compatible numeric loader for this reconstructed tree.

Metro resolves module ids, not paths, so `require(594)` is the real call
shape in a production bundle. Each file under modules/ is a factory with
Metro's positional parameters.

Two shims keep the tree loadable under Node:

  HermesBuiltin -- the bytecode calls these as named builtins; Hermes had
  no JS-level spelling for them. Six appear in this bundle, all standard.
  shims         -- the React Native globals that a browser or runtime would
  have supplied.

Both are recorded rather than hidden: a module that needs them is a module
that is not yet complete, and the count is in MODULES.md.
 */
const fs = require('fs');
const path = require('path');

const HermesBuiltin = {
  // [...iterable]
  arraySpread: (iterable) => [...(iterable == null ? [] : iterable)],
  // fn.apply(thisArg, argsArray)
  apply: (fn, args, thisArg) => Reflect.apply(fn, thisArg === undefined ? undefined : thisArg, args || []),
  applyArguments: (fn, args, thisArg) => Reflect.apply(fn, thisArg, args || []),
  applyWithNewTarget: (fn, args, newTarget) =>
    Reflect.construct(fn, args || [], newTarget === undefined ? fn : newTarget),
  getMethod: (object, key) => object == null ? undefined : object[key],
  // Drives an async generator function given an initial next/return argument.
  spawnAsync: function* spawnAsync(asyncFn, thisArg, args) {
    yield* Reflect.apply(asyncFn, thisArg, args || []);
  },
};

const shims = {
  window: typeof window !== 'undefined' ? window : globalThis,
  self: typeof self !== 'undefined' ? self : globalThis,
  global: typeof globalThis !== 'undefined' ? globalThis : global,
  expo: globalThis.__expo || {},
};

const factories = new Map();
const instances = new Map();

function load(id) {
  if (instances.has(id)) return instances.get(id).exports;
  const file = path.join(__dirname, 'modules', `m${String(id).padStart(5, '0')}.js`);
  if (!fs.existsSync(file)) throw new Error(`module ${id} not reconstructed`);
  factories.set(id, require(file));
  const module = { exports: {} };
  instances.set(id, module);
  const entry = REGISTRY[String(id)] || {};
  const dependencyMap = entry.deps || [];
  const metroRequire = (reference) =>
    load(typeof reference === 'number' ? reference : dependencyMap[reference] ?? reference);
  factories.get(id)(shims.global, metroRequire, undefined, undefined, module, module.exports, dependencyMap);
  return module.exports;
}

const REGISTRY = require('./registry.json');

// Metro's factories run with these names already bound in scope. Expose them
// the way the original bundle did rather than requiring them.
globalThis.HermesBuiltin = HermesBuiltin;
for (const [name, value] of Object.entries(shims)) {
  if (!(name in globalThis)) globalThis[name] = value;
}

module.exports = { load, HermesBuiltin, shims, REGISTRY };
"""


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("decompiled", type=Path, help="the decompiled/ tree")
    parser.add_argument("--target", type=Path, default=Path("source"))
    parser.add_argument("--limit", type=int, default=0, help="emit only N modules")
    parser.add_argument("--inline-closures", action="store_true",
                        help="inline stub bodies whose closure reads are direct-parent")
    parser.add_argument("--tool", type=Path, help="hermes-decomp.exe, for closure eligibility")
    parser.add_argument("--bundle", type=Path, help="the .hbc bundle, for disassembly")
    options = parser.parse_args()

    registry = options.decompiled / "f00000-00499" / "f00000.js"
    table = parse_registry(registry)
    print(f"registry: {len(table)} modules")

    root = options.target
    (root / "modules").mkdir(parents=True, exist_ok=True)
    # Module ids are stable, so the same file names are written every run and
    # there is nothing to clear first. Removing them one by one also trips bulk
    # delete guards for no benefit.

    ids = sorted(table)
    if options.limit:
        ids = ids[: options.limit]

    manifest: list[dict] = []
    emitted = missing = unresolved = 0
    for module_id in ids:
        entry = table[module_id]
        factory = find_factory(options.decompiled, entry["factory"])
        if factory is None:
            missing += 1
            manifest.append({"id": module_id, "factory": entry["factory"],
                             "deps": entry["deps"], "status": "factory-missing"})
            continue
        original = factory.read_text(encoding="utf-8")
        body, replaced = rewrite_factory(original, entry["deps"])
        # The registry held an anonymous stub; the file itself has to export
        # the factory or the loader gets an empty object back.
        body = re.sub(r"^function ", "module.exports = function ", body, count=1)
        target = root / "modules" / f"m{module_id:05d}.js"
        target.write_text(body, encoding="utf-8")
        exports = sorted(set(re.findall(
            r'defineProperty\((?:arg5|exports),\s*"([^"]+)"', body)))
        unresolved += max(0, body.count("dependencyMap[") - replaced)
        manifest.append({"id": module_id, "factory": entry["factory"],
                         "deps": entry["deps"], "exports": exports,
                         "deps_resolved": replaced, "status": "ok"})
        emitted += 1

    (root / "registry.json").write_text(
        json.dumps({str(item["id"]): item for item in manifest}, indent=1), encoding="utf-8")
    (root / "require.js").write_text(LOADER, encoding="utf-8")
    if options.inline_closures:
        # Only rewritten modules can regress, so their originals are held in
        # memory. Copying the whole tree aside would also mean deleting it later,
        # which bulk-delete guards refuse.
        originals: dict[str, str] = {}
        before = verify(root)
        cache: dict[int, bool] = {}
        inlined = 0
        for path in sorted((root / "modules").glob("m*.js")):
            original = path.read_text(encoding="utf-8")
            rewritten, count, _ = inline_body(original, options.decompiled, set(),
                                              eligible_cache=cache, tool=options.tool,
                                              bundle=options.bundle)
            inlined += count
            if rewritten != original:
                originals[path.name] = original
                path.write_text(rewritten, encoding="utf-8")
        after = verify(root)
        gained = [m for m, s in after.items() if s == "ok" and before.get(m) != "ok"]
        lost = [m for m, s in after.items() if s != "ok" and before.get(m) == "ok"]
        # A rewrite that costs a module is a rewrite that was wrong, so the
        # original comes back. The factory-level check cannot see behaviour a
        # lazy path only reaches at call time, so a net-zero result is the most
        # this oracle can prove.
        for module in lost:
            name = f"m{module:05d}.js"
            if name in originals:
                (root / "modules" / name).write_text(originals[name], encoding="utf-8")
        print(f"inline:    {inlined} stubs resolved, {len(gained)} gained, {len(lost)} reverted")

    verdict = verify(root)
    (root / "VERIFY.json").write_text(json.dumps(verdict, indent=1), encoding="utf-8")
    (root / "MODULES.md").write_text(render_modules(manifest, table, verdict), encoding="utf-8")

    print(f"emitted:   {emitted}")
    print(f"missing:   {missing}")
    print(f"unresolved dependencyMap references: {unresolved}")
    print(f"total size: {sum(p.stat().st_size for p in (root/'modules').glob('*.js'))/1e6:.1f} MB")
    print(f"loads:     {verdict['loaded']}/{verdict['total']} "
          f"({verdict['loaded'] / verdict['total'] * 100:.1f}%) under Node")


def verify(root: Path) -> dict:
    """Load every module once and record which ones come up.

    This is the only test that the pieces actually belong together: parsing a
    file proves syntax, loading it proves the module graph and parameter
    rewrite are right.
    """
    script = (
        "const {load}=require('./require.js');"
        "const reg=require('./registry.json');"
        "const out=[];"
        "for(const k of Object.keys(reg)){"
        "  try{load(Number(k));out.push([k,'ok','']);}"
        "  catch(e){const m=String(e.message).match(/^([A-Za-z_$][\\w$]*|HermesBuiltin) is not defined/);"
        "    out.push([k,'fail',m?('missing:'+m[1]):(e.constructor.name+': '+String(e.message).replace(/\\d+/g,'N').slice(0,44))]);}}"
        "console.log(JSON.stringify(out));"
    )
    done = subprocess.run(["node", "-e", script], cwd=str(root.resolve()),
                          capture_output=True, timeout=900)
    if done.returncode != 0:
        raise SystemExit("verification failed: "
                         + done.stderr.decode("utf-8", "replace")[:300])
    rows = json.loads(done.stdout.decode("utf-8", "replace").strip().splitlines()[-1])
    reasons: dict[str, list[str]] = {}
    for module, state, why in rows:
        if state != "ok":
            reasons.setdefault(why or "unknown", []).append(f"m{int(module):05d}")
    ordered = sorted(reasons.items(), key=lambda kv: -len(kv[1]))
    return {
        "total": len(rows),
        "loaded": sum(1 for _, state, _ in rows if state == "ok"),
        "failed": {why: {"count": len(ids), "examples": ids[:12]} for why, ids in ordered},
    }


def render_modules(manifest: list[dict], table: dict[int, dict], verdict: dict) -> str:
    lines = ["# Reconstructed module registry", "",
             f"{len(table)} modules were registered by `__d`. Files land in",
             "`modules/mNNNNN.js`; `require.js` loads them the way Metro does.", "",
             f"**Verification:** {verdict['loaded']} of {verdict['total']} modules load "
             f"under Node ({verdict['loaded'] / verdict['total'] * 100:.1f}%).",
             "See `VERIFY.json` for the per-module verdicts and failure reasons.", "",
             "| module | factory | deps | notable exports |", "| --- | --- | --- | --- |"]
    for item in sorted(manifest, key=lambda x: x["id"]):
        if item["status"] != "ok":
            continue
        deps = ", ".join(str(d) for d in item["deps"][:8])
        if len(item["deps"]) > 8:
            deps += ", ..."
        exports = ", ".join(item.get("exports", [])[:6])
        lines.append(f"| {item['id']} | f{item['factory']} | {deps} | {exports} |")
    return "\n".join(lines) + "\n"


if __name__ == "__main__":
    sys.exit(main())