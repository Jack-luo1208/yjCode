package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d22 extends ft0 {
    public int k;
    public l22 l;
    public k22 m;
    public c22 n;
    public List o;

    public static d22 h() {
        d22 d22Var = new d22();
        d22Var.l = l22.l;
        d22Var.m = k22.l;
        d22Var.n = c22.r;
        d22Var.o = Collections.EMPTY_LIST;
        return d22Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        e22 g = g();
        if (g.b()) {
            return g;
        }
        throw new qf();
    }

    public final Object clone() {
        d22 h = h();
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
            q61 r1 = defpackage.e22.r     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            e22 r1 = new e22     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.i(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            e22 r4 = (defpackage.e22) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d22.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        i((e22) jt0Var);
        return this;
    }

    public final e22 g() {
        e22 e22Var = new e22(this);
        int i = this.k;
        int i2 = (i & 1) != 1 ? 0 : 1;
        e22Var.k = this.l;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        e22Var.l = this.m;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        e22Var.m = this.n;
        if ((i & 8) == 8) {
            this.o = Collections.unmodifiableList(this.o);
            this.k &= -9;
        }
        e22Var.n = this.o;
        e22Var.j = i2;
        return e22Var;
    }

    public final void i(e22 e22Var) {
        c22 c22Var;
        k22 k22Var;
        l22 l22Var;
        if (e22Var == e22.q) {
            return;
        }
        if ((e22Var.j & 1) == 1) {
            l22 l22Var2 = e22Var.k;
            if ((this.k & 1) != 1 || (l22Var = this.l) == l22.l) {
                this.l = l22Var2;
            } else {
                m12 m12Var = new m12(3);
                m12Var.k = ue1.i;
                m12Var.l(l22Var);
                m12Var.l(l22Var2);
                this.l = m12Var.h();
            }
            this.k |= 1;
        }
        if ((e22Var.j & 2) == 2) {
            k22 k22Var2 = e22Var.l;
            if ((this.k & 2) != 2 || (k22Var = this.m) == k22.l) {
                this.m = k22Var2;
            } else {
                m12 m12Var2 = new m12(1);
                m12Var2.k = Collections.EMPTY_LIST;
                m12Var2.k(k22Var);
                m12Var2.k(k22Var2);
                this.m = m12Var2.g();
            }
            this.k |= 2;
        }
        if ((e22Var.j & 4) == 4) {
            c22 c22Var2 = e22Var.m;
            if ((this.k & 4) != 4 || (c22Var = this.n) == c22.r) {
                this.n = c22Var2;
            } else {
                b22 h = b22.h();
                h.i(c22Var);
                h.i(c22Var2);
                this.n = h.g();
            }
            this.k |= 4;
        }
        if (!e22Var.n.isEmpty()) {
            if (this.o.isEmpty()) {
                this.o = e22Var.n;
                this.k &= -9;
            } else {
                if ((this.k & 8) != 8) {
                    this.o = new ArrayList(this.o);
                    this.k |= 8;
                }
                this.o.addAll(e22Var.n);
            }
        }
        f(e22Var);
        this.h = this.h.h(e22Var.i);
    }
}
