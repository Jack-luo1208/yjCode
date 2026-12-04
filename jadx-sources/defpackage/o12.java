package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o12 extends et0 implements en1 {
    public int i;
    public p12 j;
    public List k;
    public w12 l;
    public q12 m;

    public static o12 g() {
        o12 o12Var = new o12();
        o12Var.j = p12.RETURNS_CONSTANT;
        o12Var.k = Collections.EMPTY_LIST;
        o12Var.l = w12.s;
        o12Var.m = q12.AT_MOST_ONCE;
        return o12Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        r12 f = f();
        if (f.b()) {
            return f;
        }
        throw new qf();
    }

    public final Object clone() {
        o12 g = g();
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
            q61 r1 = defpackage.r12.q     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r12 r1 = new r12     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.h(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            r12 r4 = (defpackage.r12) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o12.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        h((r12) jt0Var);
        return this;
    }

    public final r12 f() {
        r12 r12Var = new r12(this);
        int i = this.i;
        int i2 = (i & 1) != 1 ? 0 : 1;
        r12Var.j = this.j;
        if ((i & 2) == 2) {
            this.k = Collections.unmodifiableList(this.k);
            this.i &= -3;
        }
        r12Var.k = this.k;
        if ((i & 4) == 4) {
            i2 |= 2;
        }
        r12Var.l = this.l;
        if ((i & 8) == 8) {
            i2 |= 4;
        }
        r12Var.m = this.m;
        r12Var.i = i2;
        return r12Var;
    }

    public final void h(r12 r12Var) {
        w12 w12Var;
        if (r12Var == r12.p) {
            return;
        }
        if ((r12Var.i & 1) == 1) {
            p12 p12Var = r12Var.j;
            p12Var.getClass();
            this.i = 1 | this.i;
            this.j = p12Var;
        }
        if (!r12Var.k.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = r12Var.k;
                this.i &= -3;
            } else {
                if ((this.i & 2) != 2) {
                    this.k = new ArrayList(this.k);
                    this.i |= 2;
                }
                this.k.addAll(r12Var.k);
            }
        }
        if ((r12Var.i & 2) == 2) {
            w12 w12Var2 = r12Var.l;
            if ((this.i & 4) != 4 || (w12Var = this.l) == w12.s) {
                this.l = w12Var2;
            } else {
                u12 g = u12.g();
                g.h(w12Var);
                g.h(w12Var2);
                this.l = g.f();
            }
            this.i |= 4;
        }
        if ((r12Var.i & 4) == 4) {
            q12 q12Var = r12Var.m;
            q12Var.getClass();
            this.i |= 8;
            this.m = q12Var;
        }
        this.h = this.h.h(r12Var.h);
    }
}
