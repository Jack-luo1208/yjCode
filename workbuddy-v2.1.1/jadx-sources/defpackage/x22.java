package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x22 extends ft0 {
    public int k;
    public int l;
    public int m;
    public q22 n;
    public int o;
    public q22 p;
    public int q;
    public List r;
    public c12 s;

    public static x22 h() {
        x22 x22Var = new x22();
        q22 q22Var = q22.A;
        x22Var.n = q22Var;
        x22Var.p = q22Var;
        x22Var.r = Collections.EMPTY_LIST;
        x22Var.s = c12.w;
        return x22Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        y22 g = g();
        if (g.b()) {
            return g;
        }
        throw new qf();
    }

    public final Object clone() {
        x22 h = h();
        h.i(g());
        return h;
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
            q61 r1 = defpackage.y22.v     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            y22 r1 = new y22     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.i(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            y22 r4 = (defpackage.y22) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.i(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x22.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        i((y22) jt0Var);
        return this;
    }

    public final y22 g() {
        y22 y22Var = new y22(this);
        int i = this.k;
        int i2 = (i & 1) != 1 ? 0 : 1;
        y22Var.k = this.l;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        y22Var.l = this.m;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        y22Var.m = this.n;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        y22Var.n = this.o;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        y22Var.o = this.p;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        y22Var.p = this.q;
        if ((i & 64) == 64) {
            this.r = Collections.unmodifiableList(this.r);
            this.k &= -65;
        }
        y22Var.q = this.r;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        y22Var.r = this.s;
        y22Var.j = i2;
        return y22Var;
    }

    public final void i(y22 y22Var) {
        c12 c12Var;
        q22 q22Var;
        q22 q22Var2;
        if (y22Var == y22.u) {
            return;
        }
        int i = y22Var.j;
        if ((i & 1) == 1) {
            int i2 = y22Var.k;
            this.k = 1 | this.k;
            this.l = i2;
        }
        if ((i & 2) == 2) {
            int i3 = y22Var.l;
            this.k = 2 | this.k;
            this.m = i3;
        }
        if ((i & 4) == 4) {
            q22 q22Var3 = y22Var.m;
            if ((this.k & 4) != 4 || (q22Var2 = this.n) == q22.A) {
                this.n = q22Var3;
            } else {
                p22 r = q22.r(q22Var2);
                r.i(q22Var3);
                this.n = r.g();
            }
            this.k |= 4;
        }
        int i4 = y22Var.j;
        if ((i4 & 8) == 8) {
            int i5 = y22Var.n;
            this.k = 8 | this.k;
            this.o = i5;
        }
        if ((i4 & 16) == 16) {
            q22 q22Var4 = y22Var.o;
            if ((this.k & 16) != 16 || (q22Var = this.p) == q22.A) {
                this.p = q22Var4;
            } else {
                p22 r2 = q22.r(q22Var);
                r2.i(q22Var4);
                this.p = r2.g();
            }
            this.k |= 16;
        }
        if ((y22Var.j & 32) == 32) {
            int i6 = y22Var.p;
            this.k = 32 | this.k;
            this.q = i6;
        }
        if (!y22Var.q.isEmpty()) {
            if (this.r.isEmpty()) {
                this.r = y22Var.q;
                this.k &= -65;
            } else {
                if ((this.k & 64) != 64) {
                    this.r = new ArrayList(this.r);
                    this.k |= 64;
                }
                this.r.addAll(y22Var.q);
            }
        }
        if ((y22Var.j & 64) == 64) {
            c12 c12Var2 = y22Var.r;
            if ((this.k & 128) != 128 || (c12Var = this.s) == c12.w) {
                this.s = c12Var2;
            } else {
                a12 j = c12.j(c12Var);
                j.h(c12Var2);
                this.s = j.f();
            }
            this.k |= 128;
        }
        f(y22Var);
        this.h = this.h.h(y22Var.i);
    }
}
