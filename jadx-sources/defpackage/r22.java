package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r22 extends ft0 {
    public int k;
    public int l;
    public int m;
    public List n;
    public q22 o;
    public int p;
    public q22 q;
    public int r;
    public List s;
    public List t;
    public List u;

    public static r22 h() {
        r22 r22Var = new r22();
        r22Var.l = 6;
        List list = Collections.EMPTY_LIST;
        r22Var.n = list;
        q22 q22Var = q22.A;
        r22Var.o = q22Var;
        r22Var.q = q22Var;
        r22Var.s = list;
        r22Var.t = list;
        r22Var.u = list;
        return r22Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        s22 g = g();
        if (g.b()) {
            return g;
        }
        throw new qf();
    }

    public final Object clone() {
        r22 h = h();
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
            q61 r1 = defpackage.s22.x     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            s22 r1 = new s22     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.i(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            s22 r4 = (defpackage.s22) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r22.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        i((s22) jt0Var);
        return this;
    }

    public final s22 g() {
        s22 s22Var = new s22(this);
        int i = this.k;
        int i2 = (i & 1) != 1 ? 0 : 1;
        s22Var.k = this.l;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        s22Var.l = this.m;
        if ((i & 4) == 4) {
            this.n = Collections.unmodifiableList(this.n);
            this.k &= -5;
        }
        s22Var.m = this.n;
        if ((i & 8) == 8) {
            i2 |= 4;
        }
        s22Var.n = this.o;
        if ((i & 16) == 16) {
            i2 |= 8;
        }
        s22Var.o = this.p;
        if ((i & 32) == 32) {
            i2 |= 16;
        }
        s22Var.p = this.q;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        s22Var.q = this.r;
        if ((this.k & 128) == 128) {
            this.s = Collections.unmodifiableList(this.s);
            this.k &= -129;
        }
        s22Var.r = this.s;
        if ((this.k & 256) == 256) {
            this.t = Collections.unmodifiableList(this.t);
            this.k &= -257;
        }
        s22Var.s = this.t;
        if ((this.k & 512) == 512) {
            this.u = Collections.unmodifiableList(this.u);
            this.k &= -513;
        }
        s22Var.t = this.u;
        s22Var.j = i2;
        return s22Var;
    }

    public final void i(s22 s22Var) {
        q22 q22Var;
        q22 q22Var2;
        if (s22Var == s22.w) {
            return;
        }
        int i = s22Var.j;
        if ((i & 1) == 1) {
            int i2 = s22Var.k;
            this.k = 1 | this.k;
            this.l = i2;
        }
        if ((i & 2) == 2) {
            int i3 = s22Var.l;
            this.k = 2 | this.k;
            this.m = i3;
        }
        if (!s22Var.m.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = s22Var.m;
                this.k &= -5;
            } else {
                if ((this.k & 4) != 4) {
                    this.n = new ArrayList(this.n);
                    this.k |= 4;
                }
                this.n.addAll(s22Var.m);
            }
        }
        if ((s22Var.j & 4) == 4) {
            q22 q22Var3 = s22Var.n;
            if ((this.k & 8) != 8 || (q22Var2 = this.o) == q22.A) {
                this.o = q22Var3;
            } else {
                p22 r = q22.r(q22Var2);
                r.i(q22Var3);
                this.o = r.g();
            }
            this.k |= 8;
        }
        int i4 = s22Var.j;
        if ((i4 & 8) == 8) {
            int i5 = s22Var.o;
            this.k |= 16;
            this.p = i5;
        }
        if ((i4 & 16) == 16) {
            q22 q22Var4 = s22Var.p;
            if ((this.k & 32) != 32 || (q22Var = this.q) == q22.A) {
                this.q = q22Var4;
            } else {
                p22 r2 = q22.r(q22Var);
                r2.i(q22Var4);
                this.q = r2.g();
            }
            this.k |= 32;
        }
        if ((s22Var.j & 32) == 32) {
            int i6 = s22Var.q;
            this.k |= 64;
            this.r = i6;
        }
        if (!s22Var.r.isEmpty()) {
            if (this.s.isEmpty()) {
                this.s = s22Var.r;
                this.k &= -129;
            } else {
                if ((this.k & 128) != 128) {
                    this.s = new ArrayList(this.s);
                    this.k |= 128;
                }
                this.s.addAll(s22Var.r);
            }
        }
        if (!s22Var.s.isEmpty()) {
            if (this.t.isEmpty()) {
                this.t = s22Var.s;
                this.k &= -257;
            } else {
                if ((this.k & 256) != 256) {
                    this.t = new ArrayList(this.t);
                    this.k |= 256;
                }
                this.t.addAll(s22Var.s);
            }
        }
        if (!s22Var.t.isEmpty()) {
            if (this.u.isEmpty()) {
                this.u = s22Var.t;
                this.k &= -513;
            } else {
                if ((this.k & 512) != 512) {
                    this.u = new ArrayList(this.u);
                    this.k |= 512;
                }
                this.u.addAll(s22Var.t);
            }
        }
        f(s22Var);
        this.h = this.h.h(s22Var.i);
    }
}
