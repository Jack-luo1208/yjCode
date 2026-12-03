import hashlib
import os

BASE = r"F:\proiect\workbuddy-patch"
src = os.path.join(BASE, "index.android.bundle")
orig = os.path.join(BASE, "index.android.bundle.orig")

SHA1_NUM_BYTES = 20


def fix_sha1(path, out=None):
    d = bytearray(open(path, "rb").read())
    body = bytes(d[:-SHA1_NUM_BYTES])
    tail = bytes(d[-SHA1_NUM_BYTES:])
    calc = hashlib.sha1(body).digest()
    print(f"{os.path.basename(path)}: stored={tail.hex()} calc={calc.hex()} match={tail == calc}")
    d[-SHA1_NUM_BYTES:] = calc
    out = out or path
    open(out, "wb").write(d)
    return calc


# report original
d0 = open(orig, "rb").read()
print("orig sha1 tail:", bytes(d0[-SHA1_NUM_BYTES:]).hex())
print("orig calc     :", hashlib.sha1(bytes(d0[:-SHA1_NUM_BYTES])).hexdigest())

# fix patched
fix_sha1(src)

# verify
d1 = open(src, "rb").read()
print("patched calc  :", hashlib.sha1(bytes(d1[:-SHA1_NUM_BYTES])).hexdigest())
print("patched tail  :", bytes(d1[-SHA1_NUM_BYTES:]).hex())
print("sizes:", len(d0), len(d1))
