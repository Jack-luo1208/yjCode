package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m22 extends et0 implements en1 {
    public int i;
    public n22 j;
    public q22 k;
    public int l;

    public static m22 g() {
        m22 m22Var = new m22();
        m22Var.j = n22.INV;
        m22Var.k = q22.A;
        return m22Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        o22 f = f();
        if (f.b()) {
            return f;
        }
        throw new qf();
    }

    public final Object clone() {
        m22 g = g();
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
            q61 r1 = defpackage.o22.p     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            o22 r1 = new o22     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.h(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            o22 r4 = (defpackage.o22) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m22.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        h((o22) jt0Var);
        return this;
    }

    public final o22 f() {
        o22 o22Var = new o22(this);
        int i = this.i;
        int i2 = (i & 1) != 1 ? 0 : 1;
        o22Var.j = this.j;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        o22Var.k = this.k;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        o22Var.l = this.l;
        o22Var.i = i2;
        return o22Var;
    }

    public final void h(o22 o22Var) {
        q22 q22Var;
        if (o22Var == o22.o) {
            return;
        }
        if ((o22Var.i & 1) == 1) {
            n22 n22Var = o22Var.j;
            n22Var.getClass();
            this.i = 1 | this.i;
            this.j = n22Var;
        }
        if ((o22Var.i & 2) == 2) {
            q22 q22Var2 = o22Var.k;
            if ((this.i & 2) != 2 || (q22Var = this.k) == q22.A) {
                this.k = q22Var2;
            } else {
                p22 r = q22.r(q22Var);
                r.i(q22Var2);
                this.k = r.g();
            }
            this.i |= 2;
        }
        if ((o22Var.i & 4) == 4) {
            int i = o22Var.l;
            this.i = 4 | this.i;
            this.l = i;
        }
        this.h = this.h.h(o22Var.h);
    }
}
