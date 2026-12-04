package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z22 extends et0 implements en1 {
    public int i;
    public int j;
    public int k;
    public a32 l;
    public int m;
    public int n;
    public b32 o;

    public static z22 g() {
        z22 z22Var = new z22();
        z22Var.l = a32.ERROR;
        z22Var.o = b32.LANGUAGE_VERSION;
        return z22Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        c32 f = f();
        f.b();
        return f;
    }

    public final Object clone() {
        z22 g = g();
        g.h(f());
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    @Override // defpackage.et0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.et0 d(defpackage.ls r2, defpackage.pg0 r3) {
        /*
            r1 = this;
            r3 = 0
            q61 r0 = defpackage.c32.s     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            c32 r0 = new c32     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.h(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            j0 r0 = r2.h     // Catch: java.lang.Throwable -> Lf
            c32 r0 = (defpackage.c32) r0     // Catch: java.lang.Throwable -> Lf
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            r3 = r0
        L19:
            if (r3 == 0) goto L1e
            r1.h(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z22.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        h((c32) jt0Var);
        return this;
    }

    public final c32 f() {
        c32 c32Var = new c32(this);
        int i = this.i;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c32Var.j = this.j;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c32Var.k = this.k;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c32Var.l = this.l;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        c32Var.m = this.m;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        c32Var.n = this.n;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        c32Var.o = this.o;
        c32Var.i = i2;
        return c32Var;
    }

    public final void h(c32 c32Var) {
        if (c32Var == c32.r) {
            return;
        }
        int i = c32Var.i;
        if ((i & 1) == 1) {
            int i2 = c32Var.j;
            this.i = 1 | this.i;
            this.j = i2;
        }
        if ((i & 2) == 2) {
            int i3 = c32Var.k;
            this.i = 2 | this.i;
            this.k = i3;
        }
        if ((i & 4) == 4) {
            a32 a32Var = c32Var.l;
            a32Var.getClass();
            this.i = 4 | this.i;
            this.l = a32Var;
        }
        int i4 = c32Var.i;
        if ((i4 & 8) == 8) {
            int i5 = c32Var.m;
            this.i = 8 | this.i;
            this.m = i5;
        }
        if ((i4 & 16) == 16) {
            int i6 = c32Var.n;
            this.i = 16 | this.i;
            this.n = i6;
        }
        if ((i4 & 32) == 32) {
            b32 b32Var = c32Var.o;
            b32Var.getClass();
            this.i = 32 | this.i;
            this.o = b32Var;
        }
        this.h = this.h.h(c32Var.h);
    }
}
