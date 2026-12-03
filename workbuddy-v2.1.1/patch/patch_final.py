import hashlib
import os

BASE = r"F:\proiect\workbuddy-patch"
orig = os.path.join(BASE, "index.android.bundle.orig")
dst = os.path.join(BASE, "index.android.bundle")

d = bytearray(open(orig, "rb").read())

# ---------- Patch 1: template array keeps only "custom" ----------
F = 0x000CC0FA  # Function #1174 file base

na = F + 0x138
assert d[na] == 0x09 and d[na + 2] == 0x06
d[na + 2] = 0x01  # NewArray 6 -> 1

presets = [0x13C, 0x146, 0x150, 0x15A, 0x164]
names = ["openai", "deepseek", "moonshot", "openrouter", "ollama"]
for n, s in zip(names, presets):
    off = F + s + 6
    assert d[off] == 90, f"expected 90 at {hex(off)}"
    d[off] = 59       # LoadFromEnvironment
    d[off + 1] = 17   # dst R17 (never R1/R3)

ci = F + 0x16E + 9
assert d[ci] == 5
d[ci] = 0            # custom -> slot 0
print("patch1: template array -> [custom] only")

# ---------- Patch 2: reset hardcoded DeepSeek useState defaults ----------
# LoadConstString = opcode 27, encoding [Reg8, UInt16]
# Function #7551 "ProvidersScreen" file base:
P = None
# locate from disasm: ProvidersScreen @ 0x0016? -> use known base from hasm
PC = 0x00169A9B  # Function #7551 ProvidersScreen @ offset 0x00169a9b
P = PC

STRING_CUSTOM = 318
STRING_EMPTY = 6449

fixes = [
    (0x07E, 1319, STRING_CUSTOM, "templateId 'deepseek' -> 'custom'"),
    (0x0D4, 1258, STRING_EMPTY,  "name 'DeepSeek' -> ''"),
    (0x12A, 1873, STRING_EMPTY,  "baseUrl 'https://api.deepseek.com/v1' -> ''"),
]

for rel, expect, new, desc in fixes:
    off = P + rel
    assert d[off] == 144, f"expected LoadConstString(144) at {hex(off)}, got {d[off]}"
    cur = d[off + 2] | (d[off + 3] << 8)
    assert cur == expect, f"expected string_id {expect} at {hex(off)}, got {cur}"
    d[off + 2] = new & 0xFF
    d[off + 3] = (new >> 8) & 0xFF
    print(f"patch2: {desc}")

# ---------- recompute SHA1 ----------
d[-20:] = hashlib.sha1(bytes(d[:-20])).digest()
open(dst, "wb").write(d)

v = open(dst, "rb").read()
print("NewArray len:", v[na + 2])
print("custom idx  :", v[ci])
for rel, _, new, _ in fixes:
    off = P + rel
    print(f"  @0x{off:06x} -> string_id {v[off+2] | (v[off+3]<<8)}")
print("sha1 ok:", v[-20:] == hashlib.sha1(v[:-20]).digest())
print("size:", len(v))
