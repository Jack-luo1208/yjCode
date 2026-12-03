package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a12 extends et0 implements en1 {
    public int i;
    public b12 j;
    public long k;
    public float l;
    public double m;
    public int n;
    public int o;
    public int p;
    public f12 q;
    public List r;
    public int s;
    public int t;

    public static a12 g() {
        a12 a12Var = new a12();
        a12Var.j = b12.BYTE;
        a12Var.q = f12.n;
        a12Var.r = Collections.EMPTY_LIST;
        return a12Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        c12 f = f();
        if (f.b()) {
            return f;
        }
        throw new qf();
    }

    public final Object clone() {
        a12 g = g();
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
            q61 r1 = defpackage.c12.x     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            c12 r1 = new c12     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.h(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            c12 r4 = (defpackage.c12) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a12.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        h((c12) jt0Var);
        return this;
    }

    public final c12 f() {
        c12 c12Var = new c12(this);
        int i = this.i;
        int i2 = (i & 1) != 1 ? 0 : 1;
        c12Var.j = this.j;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        c12Var.k = this.k;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        c12Var.l = this.l;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        c12Var.m = this.m;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        c12Var.n = this.n;
        if ((i & 32) == 32) {
            i2 |= 32;
        }
        c12Var.o = this.o;
        if ((i & 64) == 64) {
            i2 |= 64;
        }
        c12Var.p = this.p;
        if ((i & 128) == 128) {
            i2 |= 128;
        }
        c12Var.q = this.q;
        if ((i & 256) == 256) {
            this.r = Collections.unmodifiableList(this.r);
            this.i &= -257;
        }
        c12Var.r = this.r;
        if ((i & 512) == 512) {
            i2 |= 256;
        }
        c12Var.s = this.s;
        if ((i & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
            i2 |= 512;
        }
        c12Var.t = this.t;
        c12Var.i = i2;
        return c12Var;
    }

    public final void h(c12 c12Var) {
        f12 f12Var;
        if (c12Var == c12.w) {
            return;
        }
        if ((c12Var.i & 1) == 1) {
            b12 b12Var = c12Var.j;
            b12Var.getClass();
            this.i = 1 | this.i;
            this.j = b12Var;
        }
        int i = c12Var.i;
        if ((i & 2) == 2) {
            long j = c12Var.k;
            this.i |= 2;
            this.k = j;
        }
        if ((i & 4) == 4) {
            float f = c12Var.l;
            this.i = 4 | this.i;
            this.l = f;
        }
        if ((i & 8) == 8) {
            double d = c12Var.m;
            this.i |= 8;
            this.m = d;
        }
        if ((i & 16) == 16) {
            int i2 = c12Var.n;
            this.i = 16 | this.i;
            this.n = i2;
        }
        if ((i & 32) == 32) {
            int i3 = c12Var.o;
            this.i = 32 | this.i;
            this.o = i3;
        }
        if ((i & 64) == 64) {
            int i4 = c12Var.p;
            this.i = 64 | this.i;
            this.p = i4;
        }
        if ((i & 128) == 128) {
            f12 f12Var2 = c12Var.q;
            if ((this.i & 128) != 128 || (f12Var = this.q) == f12.n) {
                this.q = f12Var2;
            } else {
                e12 e12Var = new e12(0);
                e12Var.k = Collections.EMPTY_LIST;
                e12Var.i(f12Var);
                e12Var.i(f12Var2);
                this.q = e12Var.f();
            }
            this.i |= 128;
        }
        if (!c12Var.r.isEmpty()) {
            if (this.r.isEmpty()) {
                this.r = c12Var.r;
                this.i &= -257;
            } else {
                if ((this.i & 256) != 256) {
                    this.r = new ArrayList(this.r);
                    this.i |= 256;
                }
                this.r.addAll(c12Var.r);
            }
        }
        int i5 = c12Var.i;
        if ((i5 & 256) == 256) {
            int i6 = c12Var.s;
            this.i |= 512;
            this.s = i6;
        }
        if ((i5 & 512) == 512) {
            int i7 = c12Var.t;
            this.i |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            this.t = i7;
        }
        this.h = this.h.h(c12Var.h);
    }
}
