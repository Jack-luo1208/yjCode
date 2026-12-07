"""Decompile every function in a Hermes bundle to its own .js file.

The full-bundle `hermes-decomp decompile` path panics on this bundle inside
its closure-context analysis (a BTreeMap range with start > end), and both
`modules` and `extract` go through the same code. Restricting to a single
function skips that stage entirely and works, so this drives the tool once
per function instead.
"""

from __future__ import annotations

import argparse
import subprocess
import sys
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("tool", type=Path, help="hermes-decomp.exe")
    parser.add_argument("bundle", type=Path)
    parser.add_argument("--out", type=Path, required=True)
    parser.add_argument("--count", type=int, required=True,
                        help="function count reported by `info`")
    parser.add_argument("--jobs", type=int, default=8)
    parser.add_argument("--timeout", type=int, default=90)
    options = parser.parse_args()

    options.out.mkdir(parents=True, exist_ok=True)
    tool = str(options.tool.resolve())
    bundle = str(options.bundle.resolve())

    def one(index: int) -> tuple[int, bool, str]:
        target = options.out / f"f{index:05d}.js"
        path = str(target.resolve())
        try:
            done = subprocess.run(
                [tool, "decompile", bundle, "--function", str(index), "-o", path],
                capture_output=True, timeout=options.timeout,
            )
        except subprocess.TimeoutExpired:
            return index, False, "timeout"
        if done.returncode != 0:
            return index, False, done.stderr.decode("utf-8", "replace")[:120]
        if not target.is_file() or target.stat().st_size == 0:
            return index, False, "empty"
        return index, True, ""

    failed: list[tuple[int, str]] = []
    with ThreadPoolExecutor(max_workers=options.jobs) as pool:
        for index, ok, why in pool.map(one, range(options.count)):
            if not ok:
                failed.append((index, why))
            if index % 500 == 0:
                print(f"  {index}/{options.count} done", file=sys.stderr)

    print(f"decompiled {options.count - len(failed)}/{options.count} functions")
    if failed:
        print(f"failed {len(failed)}:")
        for index, why in failed[:40]:
            print(f"  f{index}: {why}")


if __name__ == "__main__":
    main()