import os

BASE = r"F:\proiect\workbuddy-patch"
src = os.path.join(BASE, "index.android.bundle.orig")
dst = os.path.join(BASE, "index.android.bundle")

d = bytearray(open(src, "rb").read())
base = 0x000CC0FA

# 5 preset template pairs: openai/deepseek/moonshot/openrouter/ollama
# each pair = 10 bytes: 01 03 | 23 02 XX 57 | 5a 01 03 NN   (NN = dense index)
starts = [0x13C, 0x146, 0x150, 0x15A, 0x164]
names = ["openai", "deepseek", "moonshot", "openrouter", "ollama"]

print("before:")
for n, s in zip(names, starts):
    print(f"  {n:11s} off=0x{base+s+9:06x} idx={d[base+s+9]}")

# redirect all 5 presets to dense slot 5; the custom object overwrites it last,
# so slots 0..4 stay holes -> Array.prototype.map skips them -> grid shows only custom
for s in starts:
    d[base + s + 9] = 5

open(dst, "wb").write(d)

d2 = open(dst, "rb").read()
print("after:")
for n, s in zip(names + ["custom"], starts + [0x16E]):
    print(f"  {n:11s} idx={d2[base+s+9]}")
print("size orig/patched:", len(d), len(d2))

# sanity: no other byte changed
diff = [i for i in range(len(d)) if d[i] != d2[i]]
print("changed byte offsets:", [hex(x) for x in diff])
