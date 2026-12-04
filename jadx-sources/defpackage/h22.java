package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h22 extends et0 implements en1 {
    public int i;
    public int j;
    public int k;
    public i22 l;

    public static h22 g() {
        h22 h22Var = new h22();
        h22Var.j = -1;
        h22Var.l = i22.PACKAGE;
        return h22Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        j22 f = f();
        if (f.b()) {
            return f;
        }
        throw new qf();
    }

    public final Object clone() {
        h22 g = g();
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
            q61 r0 = defpackage.j22.p     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            j22 r0 = new j22     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.h(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            j0 r0 = r2.h     // Catch: java.lang.Throwable -> Lf
            j22 r0 = (defpackage.j22) r0     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h22.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        h((j22) jt0Var);
        return this;
    }

    public final j22 f() {
        j22 j22Var = new j22(this);
        int i = this.i;
        int i2 = (i & 1) != 1 ? 0 : 1;
        j22Var.j = this.j;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        j22Var.k = this.k;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        j22Var.l = this.l;
        j22Var.i = i2;
        return j22Var;
    }

    public final void h(j22 j22Var) {
        if (j22Var == j22.o) {
            return;
        }
        int i = j22Var.i;
        if ((i & 1) == 1) {
            int i2 = j22Var.j;
            this.i = 1 | this.i;
            this.j = i2;
        }
        if ((i & 2) == 2) {
            int i3 = j22Var.k;
            this.i = 2 | this.i;
            this.k = i3;
        }
        if ((i & 4) == 4) {
            i22 i22Var = j22Var.l;
            i22Var.getClass();
            this.i = 4 | this.i;
            this.l = i22Var;
        }
        this.h = this.h.h(j22Var.h);
    }
}
