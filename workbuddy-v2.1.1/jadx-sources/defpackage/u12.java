package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u12 extends et0 implements en1 {
    public int i;
    public int j;
    public int k;
    public v12 l;
    public q22 m;
    public int n;
    public List o;
    public List p;

    public static u12 g() {
        u12 u12Var = new u12();
        u12Var.l = v12.TRUE;
        u12Var.m = q22.A;
        List list = Collections.EMPTY_LIST;
        u12Var.o = list;
        u12Var.p = list;
        return u12Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        w12 f = f();
        if (f.b()) {
            return f;
        }
        throw new qf();
    }

    public final Object clone() {
        u12 g = g();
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
            q61 r1 = defpackage.w12.t     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            w12 r1 = new w12     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.h(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            w12 r4 = (defpackage.w12) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u12.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        h((w12) jt0Var);
        return this;
    }

    public final w12 f() {
        w12 w12Var = new w12(this);
        int i = this.i;
        int i2 = (i & 1) != 1 ? 0 : 1;
        w12Var.j = this.j;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        w12Var.k = this.k;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        w12Var.l = this.l;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        w12Var.m = this.m;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        w12Var.n = this.n;
        if ((i & 32) == 32) {
            this.o = Collections.unmodifiableList(this.o);
            this.i &= -33;
        }
        w12Var.o = this.o;
        if ((this.i & 64) == 64) {
            this.p = Collections.unmodifiableList(this.p);
            this.i &= -65;
        }
        w12Var.p = this.p;
        w12Var.i = i2;
        return w12Var;
    }

    public final void h(w12 w12Var) {
        q22 q22Var;
        if (w12Var == w12.s) {
            return;
        }
        int i = w12Var.i;
        if ((i & 1) == 1) {
            int i2 = w12Var.j;
            this.i = 1 | this.i;
            this.j = i2;
        }
        if ((i & 2) == 2) {
            int i3 = w12Var.k;
            this.i = 2 | this.i;
            this.k = i3;
        }
        if ((i & 4) == 4) {
            v12 v12Var = w12Var.l;
            v12Var.getClass();
            this.i = 4 | this.i;
            this.l = v12Var;
        }
        if ((w12Var.i & 8) == 8) {
            q22 q22Var2 = w12Var.m;
            if ((this.i & 8) != 8 || (q22Var = this.m) == q22.A) {
                this.m = q22Var2;
            } else {
                p22 r = q22.r(q22Var);
                r.i(q22Var2);
                this.m = r.g();
            }
            this.i |= 8;
        }
        if ((w12Var.i & 16) == 16) {
            int i4 = w12Var.n;
            this.i = 16 | this.i;
            this.n = i4;
        }
        if (!w12Var.o.isEmpty()) {
            if (this.o.isEmpty()) {
                this.o = w12Var.o;
                this.i &= -33;
            } else {
                if ((this.i & 32) != 32) {
                    this.o = new ArrayList(this.o);
                    this.i |= 32;
                }
                this.o.addAll(w12Var.o);
            }
        }
        if (!w12Var.p.isEmpty()) {
            if (this.p.isEmpty()) {
                this.p = w12Var.p;
                this.i &= -65;
            } else {
                if ((this.i & 64) != 64) {
                    this.p = new ArrayList(this.p);
                    this.i |= 64;
                }
                this.p.addAll(w12Var.p);
            }
        }
        this.h = this.h.h(w12Var.h);
    }
}
