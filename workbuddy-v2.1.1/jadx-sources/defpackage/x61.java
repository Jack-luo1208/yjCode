package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x61 extends et0 implements en1 {
    public int i;
    public int j;
    public int k;
    public Object l;
    public y61 m;
    public List n;
    public List o;

    public static x61 g() {
        x61 x61Var = new x61();
        x61Var.j = 1;
        x61Var.l = "";
        x61Var.m = y61.NONE;
        List list = Collections.EMPTY_LIST;
        x61Var.n = list;
        x61Var.o = list;
        return x61Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        z61 f = f();
        f.b();
        return f;
    }

    public final Object clone() {
        x61 g = g();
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
            q61 r0 = defpackage.z61.u     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            z61 r0 = new z61     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.h(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            j0 r0 = r2.h     // Catch: java.lang.Throwable -> Lf
            z61 r0 = (defpackage.z61) r0     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x61.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        h((z61) jt0Var);
        return this;
    }

    public final z61 f() {
        z61 z61Var = new z61(this);
        int i = this.i;
        int i2 = (i & 1) != 1 ? 0 : 1;
        z61Var.j = this.j;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        z61Var.k = this.k;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        z61Var.l = this.l;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        z61Var.m = this.m;
        if ((i & 16) == 16) {
            this.n = Collections.unmodifiableList(this.n);
            this.i &= -17;
        }
        z61Var.n = this.n;
        if ((this.i & 32) == 32) {
            this.o = Collections.unmodifiableList(this.o);
            this.i &= -33;
        }
        z61Var.p = this.o;
        z61Var.i = i2;
        return z61Var;
    }

    public final void h(z61 z61Var) {
        if (z61Var == z61.t) {
            return;
        }
        int i = z61Var.i;
        if ((i & 1) == 1) {
            int i2 = z61Var.j;
            this.i = 1 | this.i;
            this.j = i2;
        }
        if ((i & 2) == 2) {
            int i3 = z61Var.k;
            this.i = 2 | this.i;
            this.k = i3;
        }
        if ((i & 4) == 4) {
            this.i |= 4;
            this.l = z61Var.l;
        }
        if ((i & 8) == 8) {
            y61 y61Var = z61Var.m;
            y61Var.getClass();
            this.i = 8 | this.i;
            this.m = y61Var;
        }
        if (!z61Var.n.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = z61Var.n;
                this.i &= -17;
            } else {
                if ((this.i & 16) != 16) {
                    this.n = new ArrayList(this.n);
                    this.i |= 16;
                }
                this.n.addAll(z61Var.n);
            }
        }
        if (!z61Var.p.isEmpty()) {
            if (this.o.isEmpty()) {
                this.o = z61Var.p;
                this.i &= -33;
            } else {
                if ((this.i & 32) != 32) {
                    this.o = new ArrayList(this.o);
                    this.i |= 32;
                }
                this.o.addAll(z61Var.p);
            }
        }
        this.h = this.h.h(z61Var.h);
    }
}
