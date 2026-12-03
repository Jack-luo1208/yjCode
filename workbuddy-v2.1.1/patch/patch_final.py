import hashlib
import os
import struct

BASE = r"F:\proiect\workbuddy-patch"
orig = os.path.join(BASE, "index.android.bundle.orig")
dst = os.path.join(BASE, "index.android.bundle")

d = bytearray(open(orig, "rb").read())

# ============================================================
# Patch 1: 模板数组只保留 custom
# ============================================================
F = 0x000CC0FA  # Function #1174

na = F + 0x138
assert d[na] == 0x09 and d[na + 2] == 0x06, "unexpected NewArray"
d[na + 2] = 0x01                                  # NewArray 6 -> 1

presets = [0x13C, 0x146, 0x150, 0x15A, 0x164]
names = ["openai", "deepseek", "moonshot", "openrouter", "ollama"]
for n, s in zip(names, presets):
    off = F + s + 6
    assert d[off] == 90, f"expected 90 at {hex(off)}"
    d[off] = 59        # LoadFromEnvironment
    d[off + 1] = 17    # dst R17 (protects R1 array + R3 object)

ci = F + 0x16E + 9
assert d[ci] == 5
d[ci] = 0                                          # custom -> slot 0
print("patch1: template array -> [custom] only")

# ============================================================
# Patch 2: 清除 ProvidersScreen 的 DeepSeek 默认值
# ============================================================
P = 0x00169A9B  # Function #7551 ProvidersScreen
STRING_CUSTOM = 318
STRING_EMPTY = 6449

fixes = [
    (0x07E, 1319, STRING_CUSTOM, "templateId 'deepseek' -> 'custom'"),
    (0x0D4, 1258, STRING_EMPTY,  "name 'DeepSeek' -> ''"),
    (0x12A, 1873, STRING_EMPTY,  "baseUrl 'https://api.deepseek.com/v1' -> ''"),
]
for rel, expect, new, desc in fixes:
    off = P + rel
    assert d[off] == 144, f"expected LoadConstString at {hex(off)}"
    cur = d[off + 2] | (d[off + 3] << 8)
    assert cur == expect, f"expected id {expect}, got {cur}"
    d[off + 2] = new & 0xFF
    d[off + 3] = (new >> 8) & 0xFF
    print(f"patch2: {desc}")

# ============================================================
# Patch 3: 上下文上限 128000 -> 1000000
# ============================================================
CTX_OFF = 0x000C9515 + 0xC8   # Function #1124, LoadConstInt
NEW_CTX = 1_000_000

assert d[CTX_OFF] == 140, f"expected LoadConstInt(140), got {d[CTX_OFF]}"
old_ctx = struct.unpack("<i", d[CTX_OFF + 2:CTX_OFF + 6])[0]
assert old_ctx == 128000, f"expected 128000, got {old_ctx}"
d[CTX_OFF + 2:CTX_OFF + 6] = struct.pack("<i", NEW_CTX)
print(f"patch3: context limit {old_ctx} -> {NEW_CTX}  (128k -> 1M)")

# ============================================================
# 重算 Hermes SHA1
# ============================================================
d[-20:] = hashlib.sha1(bytes(d[:-20])).digest()
open(dst, "wb").write(d)

v = open(dst, "rb").read()
print()
print("verify NewArray len:", v[na + 2])
print("verify custom idx  :", v[ci])
print("verify ctx         :", struct.unpack("<i", v[CTX_OFF + 2:CTX_OFF + 6])[0])
print("verify sha1        :", v[-20:] == hashlib.sha1(v[:-20]).digest())
print("size unchanged     :", len(v) == len(open(orig, "rb").read()))
