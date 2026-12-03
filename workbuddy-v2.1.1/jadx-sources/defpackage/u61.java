package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u61 extends et0 implements en1 {
    public int i;
    public s61 j;
    public t61 k;
    public t61 l;
    public t61 m;
    public t61 n;

    public static u61 g() {
        u61 u61Var = new u61();
        u61Var.j = s61.n;
        t61 t61Var = t61.n;
        u61Var.k = t61Var;
        u61Var.l = t61Var;
        u61Var.m = t61Var;
        u61Var.n = t61Var;
        return u61Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        v61 f = f();
        f.b();
        return f;
    }

    public final Object clone() {
        u61 g = g();
        g.h(f());
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    @Override // defpackage.et0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.et0 d(defpackage.ls r3, defpackage.pg0 r4) {
        /*
            r2 = this;
            r0 = 0
            q61 r1 = defpackage.v61.r     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            v61 r1 = new v61     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.h(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            v61 r4 = (defpackage.v61) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.h(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u61.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        h((v61) jt0Var);
        return this;
    }

    public final v61 f() {
        v61 v61Var = new v61(this);
        int i = this.i;
        int i2 = (i & 1) != 1 ? 0 : 1;
        v61Var.j = this.j;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        v61Var.k = this.k;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        v61Var.l = this.l;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        v61Var.m = this.m;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        v61Var.n = this.n;
        v61Var.i = i2;
        return v61Var;
    }

    public final void h(v61 v61Var) {
        t61 t61Var;
        t61 t61Var2;
        t61 t61Var3;
        t61 t61Var4;
        s61 s61Var;
        if (v61Var == v61.q) {
            return;
        }
        if ((v61Var.i & 1) == 1) {
            s61 s61Var2 = v61Var.j;
            if ((this.i & 1) != 1 || (s61Var = this.j) == s61.n) {
                this.j = s61Var2;
            } else {
                r61 r61Var = new r61(0);
                r61Var.h(s61Var);
                r61Var.h(s61Var2);
                this.j = r61Var.f();
            }
            this.i |= 1;
        }
        if ((v61Var.i & 2) == 2) {
            t61 t61Var5 = v61Var.k;
            if ((this.i & 2) != 2 || (t61Var4 = this.k) == t61.n) {
                this.k = t61Var5;
            } else {
                r61 i = t61.i(t61Var4);
                i.i(t61Var5);
                this.k = i.g();
            }
            this.i |= 2;
        }
        if (v61Var.i()) {
            t61 t61Var6 = v61Var.l;
            if ((this.i & 4) != 4 || (t61Var3 = this.l) == t61.n) {
                this.l = t61Var6;
            } else {
                r61 i2 = t61.i(t61Var3);
                i2.i(t61Var6);
                this.l = i2.g();
            }
            this.i |= 4;
        }
        if ((v61Var.i & 8) == 8) {
            t61 t61Var7 = v61Var.m;
            if ((this.i & 8) != 8 || (t61Var2 = this.m) == t61.n) {
                this.m = t61Var7;
            } else {
                r61 i3 = t61.i(t61Var2);
                i3.i(t61Var7);
                this.m = i3.g();
            }
            this.i |= 8;
        }
        if ((v61Var.i & 16) == 16) {
            t61 t61Var8 = v61Var.n;
            if ((this.i & 16) != 16 || (t61Var = this.n) == t61.n) {
                this.n = t61Var8;
            } else {
                r61 i4 = t61.i(t61Var);
                i4.i(t61Var8);
                this.n = i4.g();
            }
            this.i |= 16;
        }
        this.h = this.h.h(v61Var.h);
    }
}
