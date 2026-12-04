package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wi2 {
    public c9 a;
    public k32 b;
    public String d;
    public ru0 e;
    public yi2 g;
    public xi2 h;
    public xi2 i;
    public xi2 j;
    public long k;
    public long l;
    public c5 m;
    public int c = -1;
    public wu0 f = new wu0();

    public static void b(String str, xi2 xi2Var) {
        if (xi2Var != null) {
            if (xi2Var.o != null) {
                ya.f(str.concat(".body != null"));
                return;
            }
            if (xi2Var.p != null) {
                ya.f(str.concat(".networkResponse != null"));
            } else if (xi2Var.q != null) {
                ya.f(str.concat(".cacheResponse != null"));
            } else {
                if (xi2Var.r == null) {
                    return;
                }
                ya.f(str.concat(".priorResponse != null"));
            }
        }
    }

    public final xi2 a() {
        int i = this.c;
        if (!(i >= 0)) {
            w82.c(this.c, "code < 0: ");
            return null;
        }
        c9 c9Var = this.a;
        if (c9Var == null) {
            w82.r("request == null");
            return null;
        }
        k32 k32Var = this.b;
        if (k32Var == null) {
            w82.r("protocol == null");
            return null;
        }
        String str = this.d;
        if (str != null) {
            return new xi2(c9Var, k32Var, str, i, this.e, this.f.f(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        w82.r("message == null");
        return null;
    }
}
