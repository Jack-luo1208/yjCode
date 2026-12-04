package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xi2 implements Closeable {
    public bm h;
    public final c9 i;
    public final k32 j;
    public final String k;
    public final int l;
    public final ru0 m;
    public final xu0 n;
    public final yi2 o;
    public final xi2 p;
    public final xi2 q;
    public final xi2 r;
    public final long s;
    public final long t;
    public final c5 u;

    public xi2(c9 c9Var, k32 k32Var, String str, int i, ru0 ru0Var, xu0 xu0Var, yi2 yi2Var, xi2 xi2Var, xi2 xi2Var2, xi2 xi2Var3, long j, long j2, c5 c5Var) {
        c9Var.getClass();
        k32Var.getClass();
        str.getClass();
        this.i = c9Var;
        this.j = k32Var;
        this.k = str;
        this.l = i;
        this.m = ru0Var;
        this.n = xu0Var;
        this.o = yi2Var;
        this.p = xi2Var;
        this.q = xi2Var2;
        this.r = xi2Var3;
        this.s = j;
        this.t = j2;
        this.u = c5Var;
    }

    public final bm b() {
        bm bmVar = this.h;
        if (bmVar != null) {
            return bmVar;
        }
        int i = bm.n;
        bm C = fr0.C(this.n);
        this.h = C;
        return C;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        yi2 yi2Var = this.o;
        if (yi2Var != null) {
            yi2Var.close();
        } else {
            w82.r("response is not eligible for a body and must not be closed");
        }
    }

    public final boolean j() {
        int i = this.l;
        return 200 <= i && 299 >= i;
    }

    public final wi2 m() {
        wi2 wi2Var = new wi2();
        wi2Var.a = this.i;
        wi2Var.b = this.j;
        wi2Var.c = this.l;
        wi2Var.d = this.k;
        wi2Var.e = this.m;
        wi2Var.f = this.n.k();
        wi2Var.g = this.o;
        wi2Var.h = this.p;
        wi2Var.i = this.q;
        wi2Var.j = this.r;
        wi2Var.k = this.s;
        wi2Var.l = this.t;
        wi2Var.m = this.u;
        return wi2Var;
    }

    public final String toString() {
        return "Response{protocol=" + this.j + ", code=" + this.l + ", message=" + this.k + ", url=" + ((sw0) this.i.j) + '}';
    }
}
