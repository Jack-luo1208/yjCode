package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p22 extends ft0 {
    public int k;
    public List l;
    public boolean m;
    public int n;
    public q22 o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public q22 u;
    public int v;
    public q22 w;
    public int x;
    public int y;

    public static p22 h() {
        p22 p22Var = new p22();
        p22Var.l = Collections.EMPTY_LIST;
        q22 q22Var = q22.A;
        p22Var.o = q22Var;
        p22Var.u = q22Var;
        p22Var.w = q22Var;
        return p22Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        q22 g = g();
        if (g.b()) {
            return g;
        }
        throw new qf();
    }

    public final Object clone() {
        p22 h = h();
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
            q61 r1 = defpackage.q22.B     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            q22 r1 = new q22     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.i(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            q22 r4 = (defpackage.q22) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p22.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        i((q22) jt0Var);
        return this;
    }

    public final q22 g() {
        q22 q22Var = new q22(this);
        int i = this.k;
        if ((i & 1) == 1) {
            this.l = Collections.unmodifiableList(this.l);
            this.k &= -2;
        }
        q22Var.k = this.l;
        int i2 = (i & 2) != 2 ? 0 : 1;
        q22Var.l = this.m;
        if ((i & 4) == 4) {
            i2 |= 2;
        }
        q22Var.m = this.n;
        if ((i & 8) == 8) {
            i2 |= 4;
        }
        q22Var.n = this.o;
        if ((i & 16) == 16) {
            i2 |= 8;
        }
        q22Var.o = this.p;
        if ((i & 32) == 32) {
            i2 |= 16;
        }
        q22Var.p = this.q;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        q22Var.q = this.r;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        q22Var.r = this.s;
        if ((i & 256) == 256) {
            i2 |= 128;
        }
        q22Var.s = this.t;
        if ((i & 512) == 512) {
            i2 |= 256;
        }
        q22Var.t = this.u;
        if ((i & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
            i2 |= 512;
        }
        q22Var.u = this.v;
        if ((i & 2048) == 2048) {
            i2 |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
        }
        q22Var.v = this.w;
        if ((i & StringScratchKt.MAX_RETAINED_STRING_UNITS) == 4096) {
            i2 |= 2048;
        }
        q22Var.w = this.x;
        if ((i & 8192) == 8192) {
            i2 |= StringScratchKt.MAX_RETAINED_STRING_UNITS;
        }
        q22Var.x = this.y;
        q22Var.j = i2;
        return q22Var;
    }

    public final p22 i(q22 q22Var) {
        q22 q22Var2;
        q22 q22Var3;
        q22 q22Var4;
        q22 q22Var5 = q22.A;
        if (q22Var == q22Var5) {
            return this;
        }
        if (!q22Var.k.isEmpty()) {
            if (this.l.isEmpty()) {
                this.l = q22Var.k;
                this.k &= -2;
            } else {
                if ((this.k & 1) != 1) {
                    this.l = new ArrayList(this.l);
                    this.k |= 1;
                }
                this.l.addAll(q22Var.k);
            }
        }
        int i = q22Var.j;
        if ((i & 1) == 1) {
            boolean z = q22Var.l;
            this.k |= 2;
            this.m = z;
        }
        if ((i & 2) == 2) {
            int i2 = q22Var.m;
            this.k |= 4;
            this.n = i2;
        }
        if ((i & 4) == 4) {
            q22 q22Var6 = q22Var.n;
            if ((this.k & 8) != 8 || (q22Var4 = this.o) == q22Var5) {
                this.o = q22Var6;
            } else {
                p22 r = q22.r(q22Var4);
                r.i(q22Var6);
                this.o = r.g();
            }
            this.k |= 8;
        }
        if ((q22Var.j & 8) == 8) {
            int i3 = q22Var.o;
            this.k |= 16;
            this.p = i3;
        }
        if (q22Var.p()) {
            int i4 = q22Var.p;
            this.k |= 32;
            this.q = i4;
        }
        int i5 = q22Var.j;
        if ((i5 & 32) == 32) {
            int i6 = q22Var.q;
            this.k |= 64;
            this.r = i6;
        }
        if ((i5 & 64) == 64) {
            int i7 = q22Var.r;
            this.k |= 128;
            this.s = i7;
        }
        if ((i5 & 128) == 128) {
            int i8 = q22Var.s;
            this.k |= 256;
            this.t = i8;
        }
        if ((i5 & 256) == 256) {
            q22 q22Var7 = q22Var.t;
            if ((this.k & 512) != 512 || (q22Var3 = this.u) == q22Var5) {
                this.u = q22Var7;
            } else {
                p22 r2 = q22.r(q22Var3);
                r2.i(q22Var7);
                this.u = r2.g();
            }
            this.k |= 512;
        }
        int i9 = q22Var.j;
        if ((i9 & 512) == 512) {
            int i10 = q22Var.u;
            this.k |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
            this.v = i10;
        }
        if ((i9 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
            q22 q22Var8 = q22Var.v;
            if ((this.k & 2048) != 2048 || (q22Var2 = this.w) == q22Var5) {
                this.w = q22Var8;
            } else {
                p22 r3 = q22.r(q22Var2);
                r3.i(q22Var8);
                this.w = r3.g();
            }
            this.k |= 2048;
        }
        int i11 = q22Var.j;
        if ((i11 & 2048) == 2048) {
            int i12 = q22Var.w;
            this.k |= StringScratchKt.MAX_RETAINED_STRING_UNITS;
            this.x = i12;
        }
        if ((i11 & StringScratchKt.MAX_RETAINED_STRING_UNITS) == 4096) {
            int i13 = q22Var.x;
            this.k |= 8192;
            this.y = i13;
        }
        f(q22Var);
        this.h = this.h.h(q22Var.i);
        return this;
    }
}
