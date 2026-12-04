package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k12 extends ft0 {
    public int k;
    public int l;
    public List m;
    public List n;
    public List o;
    public List p;

    public static k12 h() {
        k12 k12Var = new k12();
        k12Var.l = 6;
        List list = Collections.EMPTY_LIST;
        k12Var.m = list;
        k12Var.n = list;
        k12Var.o = list;
        k12Var.p = list;
        return k12Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        l12 g = g();
        if (g.b()) {
            return g;
        }
        throw new qf();
    }

    public final Object clone() {
        k12 h = h();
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
            q61 r1 = defpackage.l12.s     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            l12 r1 = new l12     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.i(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            l12 r4 = (defpackage.l12) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k12.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        i((l12) jt0Var);
        return this;
    }

    public final l12 g() {
        l12 l12Var = new l12(this);
        int i = this.k;
        int i2 = (i & 1) != 1 ? 0 : 1;
        l12Var.k = this.l;
        if ((i & 2) == 2) {
            this.m = Collections.unmodifiableList(this.m);
            this.k &= -3;
        }
        l12Var.l = this.m;
        if ((this.k & 4) == 4) {
            this.n = Collections.unmodifiableList(this.n);
            this.k &= -5;
        }
        l12Var.m = this.n;
        if ((this.k & 8) == 8) {
            this.o = Collections.unmodifiableList(this.o);
            this.k &= -9;
        }
        l12Var.n = this.o;
        if ((this.k & 16) == 16) {
            this.p = Collections.unmodifiableList(this.p);
            this.k &= -17;
        }
        l12Var.o = this.p;
        l12Var.j = i2;
        return l12Var;
    }

    public final void i(l12 l12Var) {
        if (l12Var == l12.r) {
            return;
        }
        if ((l12Var.j & 1) == 1) {
            int i = l12Var.k;
            this.k = 1 | this.k;
            this.l = i;
        }
        if (!l12Var.l.isEmpty()) {
            if (this.m.isEmpty()) {
                this.m = l12Var.l;
                this.k &= -3;
            } else {
                if ((this.k & 2) != 2) {
                    this.m = new ArrayList(this.m);
                    this.k |= 2;
                }
                this.m.addAll(l12Var.l);
            }
        }
        if (!l12Var.m.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = l12Var.m;
                this.k &= -5;
            } else {
                if ((this.k & 4) != 4) {
                    this.n = new ArrayList(this.n);
                    this.k |= 4;
                }
                this.n.addAll(l12Var.m);
            }
        }
        if (!l12Var.n.isEmpty()) {
            if (this.o.isEmpty()) {
                this.o = l12Var.n;
                this.k &= -9;
            } else {
                if ((this.k & 8) != 8) {
                    this.o = new ArrayList(this.o);
                    this.k |= 8;
                }
                this.o.addAll(l12Var.n);
            }
        }
        if (!l12Var.o.isEmpty()) {
            if (this.p.isEmpty()) {
                this.p = l12Var.o;
                this.k &= -17;
            } else {
                if ((this.k & 16) != 16) {
                    this.p = new ArrayList(this.p);
                    this.k |= 16;
                }
                this.p.addAll(l12Var.o);
            }
        }
        f(l12Var);
        this.h = this.h.h(l12Var.i);
    }
}
