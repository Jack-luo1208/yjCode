package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b22 extends ft0 {
    public int k;
    public List l;
    public List m;
    public List n;
    public w22 o;
    public d32 p;

    public static b22 h() {
        b22 b22Var = new b22();
        List list = Collections.EMPTY_LIST;
        b22Var.l = list;
        b22Var.m = list;
        b22Var.n = list;
        b22Var.o = w22.n;
        b22Var.p = d32.l;
        return b22Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        c22 g = g();
        if (g.b()) {
            return g;
        }
        throw new qf();
    }

    public final Object clone() {
        b22 h = h();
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
            q61 r1 = defpackage.c22.s     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            c22 r1 = new c22     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.i(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            c22 r4 = (defpackage.c22) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b22.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        i((c22) jt0Var);
        return this;
    }

    public final c22 g() {
        c22 c22Var = new c22(this);
        int i = this.k;
        if ((i & 1) == 1) {
            this.l = Collections.unmodifiableList(this.l);
            this.k &= -2;
        }
        c22Var.k = this.l;
        if ((this.k & 2) == 2) {
            this.m = Collections.unmodifiableList(this.m);
            this.k &= -3;
        }
        c22Var.l = this.m;
        if ((this.k & 4) == 4) {
            this.n = Collections.unmodifiableList(this.n);
            this.k &= -5;
        }
        c22Var.m = this.n;
        int i2 = (i & 8) != 8 ? 0 : 1;
        c22Var.n = this.o;
        if ((i & 16) == 16) {
            i2 |= 2;
        }
        c22Var.o = this.p;
        c22Var.j = i2;
        return c22Var;
    }

    public final void i(c22 c22Var) {
        d32 d32Var;
        w22 w22Var;
        if (c22Var == c22.r) {
            return;
        }
        if (!c22Var.k.isEmpty()) {
            if (this.l.isEmpty()) {
                this.l = c22Var.k;
                this.k &= -2;
            } else {
                if ((this.k & 1) != 1) {
                    this.l = new ArrayList(this.l);
                    this.k |= 1;
                }
                this.l.addAll(c22Var.k);
            }
        }
        if (!c22Var.l.isEmpty()) {
            if (this.m.isEmpty()) {
                this.m = c22Var.l;
                this.k &= -3;
            } else {
                if ((this.k & 2) != 2) {
                    this.m = new ArrayList(this.m);
                    this.k |= 2;
                }
                this.m.addAll(c22Var.l);
            }
        }
        if (!c22Var.m.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = c22Var.m;
                this.k &= -5;
            } else {
                if ((this.k & 4) != 4) {
                    this.n = new ArrayList(this.n);
                    this.k |= 4;
                }
                this.n.addAll(c22Var.m);
            }
        }
        if ((c22Var.j & 1) == 1) {
            w22 w22Var2 = c22Var.n;
            if ((this.k & 8) != 8 || (w22Var = this.o) == w22.n) {
                this.o = w22Var2;
            } else {
                e12 i = w22.i(w22Var);
                i.j(w22Var2);
                this.o = i.g();
            }
            this.k |= 8;
        }
        if ((c22Var.j & 2) == 2) {
            d32 d32Var2 = c22Var.o;
            if ((this.k & 16) != 16 || (d32Var = this.p) == d32.l) {
                this.p = d32Var2;
            } else {
                m12 m12Var = new m12(2);
                m12Var.k = Collections.EMPTY_LIST;
                m12Var.m(d32Var);
                m12Var.m(d32Var2);
                this.p = m12Var.i();
            }
            this.k |= 16;
        }
        f(c22Var);
        this.h = this.h.h(c22Var.i);
    }
}
