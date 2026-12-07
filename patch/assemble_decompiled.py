"""Assemble the per-function decompiler output into a shippable tree.

Layout: decompiled/fXXXXX-YY/F00042.js -- chunked so no directory holds more
than 500 files, keeping git and file browsers usable.

Also emitted: INDEX.json (function id to path, plus verification stats) and
strings.json (the whole 12,647-entry string table, which is where all 481
Chinese UI strings live -- they are object-buffer data, not code, so they
never appear inside decompiled functions).
"""

from __future__ import annotations

import argparse
import json
import shutil
import subprocess
import sys
from pathlib import Path

CHUNK = 500


def node_parseable_all(paths: list[Path]) -> set[Path]:
    """Validate every file in one node process; 11k spawns costs minutes.

    A file counts as good when the whole source parses as a function --
    running it is not the test, since references like `dependencyMap` and
    `closure_1_2` are only resolvable inside the bundle's runtime.
    """
    script = (
        "const fs=require('fs'),vm=require('vm');"
        "for(const p of process.argv.slice(1)){"
        "try{new vm.Script(fs.readFileSync(p,'utf8'),{filename:p});"
        "console.log('1 '+p);}catch(e){console.log('0 '+p);}}"
    )
    good: set[Path] = set()
    batch: list[str] = []
    for path in paths:
        batch.append(str(path.absolute()))
        if len(batch) < 400:            # keep argv under the Windows limit
            continue
        good |= _run_validator(script, batch)
        batch.clear()
    if batch:
        good |= _run_validator(script, batch)
    return good


def _run_validator(script: str, batch: list[str]) -> set[Path]:
    done = subprocess.run(["node", "-e", script, *batch], capture_output=True, timeout=900)
    if done.returncode != 0:
        raise SystemExit("validation process failed: "
                         + done.stderr.decode("utf-8", "replace")[:200])
    good: set[Path] = set()
    for line in done.stdout.decode("utf-8", "replace").splitlines():
        state, _, path = line.partition(" ")
        if state == "1":
            good.add(Path(path).resolve())
    return good


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("functions", type=Path, help="directory of fNNNNN.js")
    parser.add_argument("fixed", type=Path, help="directory of repaired files")
    parser.add_argument("--target", type=Path, required=True)
    parser.add_argument("--strings", type=Path, help="hermes-decomp dump --kind strings --json")
    options = parser.parse_args()

    root = options.target
    root.mkdir(parents=True, exist_ok=True)
    for stale in root.glob("f*"):
        if stale.is_dir():
            shutil.rmtree(stale)

    sources = sorted(options.functions.glob("f*.js"))
    index: list[dict] = []
    ok = repaired = broken = 0
    broken_ids: list[str] = []

    # Copy everything first, then validate the assembled tree in one node
    # process so the stats describe what actually ships.
    placed: list[tuple[int, Path, str]] = []
    for path in sources:
        fixed = options.fixed / path.name
        chosen = fixed if fixed.is_file() else path
        function_id = int(path.stem[1:])
        bucket = (function_id // CHUNK) * CHUNK
        chunk = root / f"f{bucket:05d}-{bucket + CHUNK - 1:05d}"
        chunk.mkdir(exist_ok=True)
        destination = chunk / path.name
        shutil.copyfile(chosen, destination)
        placed.append((function_id, destination, "repaired" if fixed.is_file() else "original"))

    good = node_parseable_all([path for _, path, _ in placed])
    for function_id, destination, state in placed:
        parses = destination.resolve() in good
        if state == "repaired":
            repaired += 1
        if parses:
            ok += 1
        else:
            broken += 1
            broken_ids.append(f"f{function_id:05d}")
        index.append({"id": function_id, "path": destination.relative_to(root).as_posix(),
                      "state": state, "parses": parses})

    payload = {
        "generated_from": str(options.functions),
        "functions": len(sources),
        "parseable": ok,
        "repaired": repaired,
        "unparseable": broken,
        "unparseable_ids": broken_ids,
        "files": index,
    }
    (root / "INDEX.json").write_text(json.dumps(payload, indent=1), encoding="utf-8")

    if options.strings and options.strings.is_file():
        strings = json.loads(options.strings.read_text(encoding="utf-8"))
        entries = strings if isinstance(strings, list) else strings.get("strings", [])
        (root / "strings.json").write_text(
            json.dumps(entries, ensure_ascii=False, indent=1), encoding="utf-8")

    print(f"functions:   {len(sources)}")
    print(f"parseable:   {ok} ({ok / len(sources) * 100:.2f}%)")
    print(f"repaired:    {repaired}")
    print(f"broken:      {broken} {broken_ids}")
    print(f"total size:  {sum(p.stat().st_size for p in root.rglob('*.js')) / 1e6:.1f} MB")
    return 0


if __name__ == "__main__":
    sys.exit(main())