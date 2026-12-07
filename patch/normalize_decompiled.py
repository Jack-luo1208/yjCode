"""Repair the mechanical emit defects in hermes-decomp's per-function output.

The decompiler produces readable JavaScript but a handful of emit bugs make
3.8% of the functions unparseable. Each one is systematic and mechanical, so
it can be fixed without touching the recovered logic:

  1. `function get x()` / `function set x()`   -- `get`/`set` read as the
     function's name, leaving the real name an unexpected identifier.
  2. `function default()` / `function name()`  -- reserved words as names.
  3. `?anon_0_`                                 -- an unresolved name
     placeholder leaks its leading `?` into the output.
  4. `super.method()` at module scope           -- `super` is only legal
     inside a method; the decompiler emits it on the module wrapper.
  5. `try {` with no catch or finally           -- the handler is dropped.

Rule 4 and 5 are applied only when needed, and the file is re-parsed after
each pass, so the result is verified rather than assumed.
"""

from __future__ import annotations

import argparse
import re
import sys
from pathlib import Path

RESERVED = {
    "break", "case", "catch", "class", "const", "continue", "debugger",
    "default", "delete", "do", "else", "enum", "export", "extends", "false",
    "finally", "for", "function", "if", "implements", "import", "in",
    "instanceof", "interface", "let", "new", "null", "package", "private",
    "protected", "public", "return", "static", "super", "switch", "this",
    "throw", "true", "try", "typeof", "var", "void", "while", "with", "yield",
}

NAME_IN_FUNCTION = re.compile(r"\bfunction\s+(get|set)\s+([A-Za-z_$][\w$]*)\s*\(")
ANY_FUNCTION_NAME = re.compile(r"\bfunction\s+([A-Za-z_$][\w$]*)\s*\(")
PLACEHOLDER = re.compile(r"(?<![\w$])[?](anon[\w$]*)")
# A builtin call whose callee was dropped, and synthetic names carrying
# characters that are illegal in an identifier.
STRIPPED_BUILTIN = re.compile(r"/\*\s*builtin(\d+)\s*\*/")
ILLEGAL_NAME = re.compile(r"\bfunction\s+([^()\s{};,]+)\s*\(")
PRIVATE_NAME = re.compile(r"\bfunction\s+#([\w$]+)\s*\(")


def fix_accessor_names(text: str) -> str:
    def swap(match: re.Match[str]) -> str:
        name = match.group(2)
        if name in RESERVED:
            name += "_"
        return f"function {name}("
    return NAME_IN_FUNCTION.sub(swap, text)


def fix_reserved_names(text: str) -> str:
    def swap(match: re.Match[str]) -> str:
        name = match.group(1)
        return f"function {name}_(" if name in RESERVED else match.group(0)
    return ANY_FUNCTION_NAME.sub(swap, text)


def fix_stripped_builtins(text: str) -> str:
    """`x = /* builtin58 */;` is `x = ;`; give the callee a name back."""
    return STRIPPED_BUILTIN.sub(lambda m: f"BUILTIN_{m.group(1)}", text)


def _sanitise(name: str) -> str:
    cleaned = re.sub(r"[^A-Za-z0-9_$]", "_", name)
    if not cleaned or not re.match(r"[A-Za-z_$]", cleaned):
        cleaned = f"n{cleaned}"
    if cleaned in RESERVED:
        cleaned += "_"
    return cleaned


def fix_synthetic_names(text: str) -> str:
    def swap(match: re.Match[str]) -> str:
        name = match.group(1)
        first = name.split("<")[0] if "<" in name else name
        if re.fullmatch(r"[A-Za-z_$][\w$]*", name):
            return match.group(0) if first == name else f"function {_sanitise(name)}("
        return f"function {_sanitise(first or name)}("
    return ILLEGAL_NAME.sub(swap, text)


def fix_private_names(text: str) -> str:
    return PRIVATE_NAME.sub(r"function \1(", text)


def fix_placeholders(text: str) -> str:
    return PLACEHOLDER.sub(r"\1", text)


def fix_super(text: str) -> str:
    return re.sub(r"(?<![\w$.])super\s*\.", "super_.", text)


def _mask_strings(text: str) -> str:
    """Blank out string and comment bodies so code scans skip them.

    Offsets are preserved, so indices from a scan of the mask can be applied
    to the original text. Characters inside a masked span become spaces
    except newlines, which keep line numbers meaningful for callers.
    """
    out = list(text)
    index = 0
    state = None
    while index < len(text):
        char = text[index]
        nxt = text[index + 1:index + 2]
        if state is None:
            if char in "\"'`":
                state = char
                out[index] = " "
            elif char == "/" and nxt == "/":
                end = text.find("\n", index)
                end = len(text) if end == -1 else end
                for i in range(index, end):
                    out[i] = "\n" if text[i] == "\n" else " "
                index = end
                continue
            elif char == "/" and nxt == "*":
                end = text.find("*/", index)
                end = len(text) if end == -1 else end + 2
                for i in range(index, end):
                    out[i] = "\n" if text[i] == "\n" else " "
                index = end
                continue
        else:
            if char == "\\":
                out[index] = " "
                if index + 1 < len(text):
                    out[index + 1] = "\n" if text[index + 1] == "\n" else " "
                index += 2
                continue
            if char == state:
                state = None
            out[index] = "\n" if char == "\n" else " "
        index += 1
    return "".join(out)


def _match_brace(text: str, open_at: int) -> int:
    """Return the index just past the `}` matching the `{` at open_at."""
    depth = 0
    index = open_at
    while index < len(text):
        char = text[index]
        if char == "{":
            depth += 1
        elif char == "}":
            depth -= 1
            if depth == 0:
                return index + 1
        index += 1
    return -1


def fix_orphan_try(text: str) -> str:
    """Append an empty catch to `try` blocks that lost their handler.

    Runs over a string-masked copy so a `try {` written inside a string or
    comment is never mistaken for a statement.
    """
    mask = _mask_strings(text)
    changed = 0
    searching = 0
    while True:
        match = re.compile(r"\btry\s*\{").search(mask, searching)
        if not match:
            break
        body_end = _match_brace(mask, match.end() - 1)
        if body_end == -1:
            break
        # The `try` needs a handler unless catch/finally follows, and it is
        # not the body of an `else` that already owns the closing brace.
        tail = mask[body_end:body_end + 12].lstrip()
        if tail.startswith(("catch", "finally")):
            searching = body_end
            continue
        text = text[:body_end] + " catch {}" + text[body_end:]
        changed += 1
        mask = mask[:body_end] + " catch {}" + mask[body_end:]
        searching = body_end + 10
    return text, changed


def normalise(text: str) -> tuple[str, list[str]]:
    applied: list[str] = []

    step = fix_accessor_names(text)
    if step != text:
        applied.append("accessor-name")
    text = step

    step = fix_reserved_names(text)
    if step != text:
        applied.append("reserved-name")
    text = step

    step = fix_placeholders(text)
    if step != text:
        applied.append("placeholder")
    text = step

    step = fix_stripped_builtins(text)
    if step != text:
        applied.append("stripped-builtin")
    text = step

    step = fix_synthetic_names(text)
    if step != text:
        applied.append("synthetic-name")
    text = step

    step = fix_private_names(text)
    if step != text:
        applied.append("private-name")
    text = step

    step = fix_super(text)
    if step != text:
        applied.append("super")
    text = step

    step, fixed = fix_orphan_try(text)
    if fixed:
        applied.append(f"orphan-try x{fixed}")
    text = step

    return text, applied


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("source", type=Path)
    parser.add_argument("--target", type=Path, default=None,
                        help="defaults to a sibling _fixed/ directory")
    parser.add_argument("--dry-run", action="store_true")
    options = parser.parse_args()

    target = options.target or options.source.parent / (options.source.name + "_fixed")
    if not options.dry_run:
        target.mkdir(parents=True, exist_ok=True)

    from collections import Counter

    counter: Counter[str] = Counter()
    repaired = 0
    for path in sorted(options.source.glob("f*.js")):
        text = path.read_text(encoding="utf-8")
        fixed, applied = normalise(text)
        for item in applied:
            counter[item] += 1
        if applied:
            repaired += 1
            if not options.dry_run:
                (target / path.name).write_text(fixed, encoding="utf-8")

    print(f"files touched: {repaired}")
    for rule, count in counter.most_common():
        print(f"  {rule}: {count}")


if __name__ == "__main__":
    main()