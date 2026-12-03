package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s12 extends ft0 {
    public int k;
    public int l;
    public List m;

    @Override // defpackage.et0
    public final j0 c() {
        t12 g = g();
        if (g.b()) {
            return g;
        }
        throw new qf();
    }

    public final Object clone() {
        s12 s12Var = new s12();
        s12Var.m = Collections.EMPTY_LIST;
        s12Var.h(g());
        return s12Var;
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
            q61 r1 = defpackage.t12.p     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            t12 r1 = new t12     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.h(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            t12 r4 = (defpackage.t12) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s12.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        h((t12) jt0Var);
        return this;
    }

    public final t12 g() {
        t12 t12Var = new t12(this);
        int i = this.k;
        int i2 = (i & 1) != 1 ? 0 : 1;
        t12Var.k = this.l;
        if ((i & 2) == 2) {
            this.m = Collections.unmodifiableList(this.m);
            this.k &= -3;
        }
        t12Var.l = this.m;
        t12Var.j = i2;
        return t12Var;
    }

    public final void h(t12 t12Var) {
        if (t12Var == t12.o) {
            return;
        }
        if ((t12Var.j & 1) == 1) {
            int i = t12Var.k;
            this.k = 1 | this.k;
            this.l = i;
        }
        if (!t12Var.l.isEmpty()) {
            if (this.m.isEmpty()) {
                this.m = t12Var.l;
                this.k &= -3;
            } else {
                if ((this.k & 2) != 2) {
                    this.m = new ArrayList(this.m);
                    this.k |= 2;
                }
                this.m.addAll(t12Var.l);
            }
        }
        f(t12Var);
        this.h = this.h.h(t12Var.i);
    }
}
