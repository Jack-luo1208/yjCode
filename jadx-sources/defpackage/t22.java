package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t22 extends ft0 {
    public int k;
    public int l;
    public int m;
    public boolean n;
    public u22 o;
    public List p;
    public List q;

    public static t22 h() {
        t22 t22Var = new t22();
        t22Var.o = u22.INV;
        List list = Collections.EMPTY_LIST;
        t22Var.p = list;
        t22Var.q = list;
        return t22Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        v22 g = g();
        if (g.b()) {
            return g;
        }
        throw new qf();
    }

    public final Object clone() {
        t22 h = h();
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
            q61 r1 = defpackage.v22.u     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            v22 r1 = new v22     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.i(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            v22 r4 = (defpackage.v22) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t22.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        i((v22) jt0Var);
        return this;
    }

    public final v22 g() {
        v22 v22Var = new v22(this);
        int i = this.k;
        int i2 = (i & 1) != 1 ? 0 : 1;
        v22Var.k = this.l;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        v22Var.l = this.m;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        v22Var.m = this.n;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        v22Var.n = this.o;
        if ((i & 16) == 16) {
            this.p = Collections.unmodifiableList(this.p);
            this.k &= -17;
        }
        v22Var.o = this.p;
        if ((this.k & 32) == 32) {
            this.q = Collections.unmodifiableList(this.q);
            this.k &= -33;
        }
        v22Var.p = this.q;
        v22Var.j = i2;
        return v22Var;
    }

    public final void i(v22 v22Var) {
        if (v22Var == v22.t) {
            return;
        }
        int i = v22Var.j;
        if ((i & 1) == 1) {
            int i2 = v22Var.k;
            this.k = 1 | this.k;
            this.l = i2;
        }
        if ((i & 2) == 2) {
            int i3 = v22Var.l;
            this.k = 2 | this.k;
            this.m = i3;
        }
        if ((i & 4) == 4) {
            boolean z = v22Var.m;
            this.k = 4 | this.k;
            this.n = z;
        }
        if ((i & 8) == 8) {
            u22 u22Var = v22Var.n;
            u22Var.getClass();
            this.k = 8 | this.k;
            this.o = u22Var;
        }
        if (!v22Var.o.isEmpty()) {
            if (this.p.isEmpty()) {
                this.p = v22Var.o;
                this.k &= -17;
            } else {
                if ((this.k & 16) != 16) {
                    this.p = new ArrayList(this.p);
                    this.k |= 16;
                }
                this.p.addAll(v22Var.o);
            }
        }
        if (!v22Var.p.isEmpty()) {
            if (this.q.isEmpty()) {
                this.q = v22Var.p;
                this.k &= -33;
            } else {
                if ((this.k & 32) != 32) {
                    this.q = new ArrayList(this.q);
                    this.k |= 32;
                }
                this.q.addAll(v22Var.p);
            }
        }
        f(v22Var);
        this.h = this.h.h(v22Var.i);
    }
}
