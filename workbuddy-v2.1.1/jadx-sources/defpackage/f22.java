package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f22 extends ft0 {
    public List A;
    public List B;
    public List C;
    public List D;
    public List E;
    public List F;
    public List G;
    public int k;
    public int l;
    public int m;
    public int n;
    public q22 o;
    public int p;
    public List q;
    public q22 r;
    public int s;
    public List t;
    public List u;
    public List v;
    public y22 w;
    public int x;
    public int y;
    public List z;

    public static f22 h() {
        f22 f22Var = new f22();
        f22Var.l = 518;
        f22Var.m = 2054;
        q22 q22Var = q22.A;
        f22Var.o = q22Var;
        List list = Collections.EMPTY_LIST;
        f22Var.q = list;
        f22Var.r = q22Var;
        f22Var.t = list;
        f22Var.u = list;
        f22Var.v = list;
        f22Var.w = y22.u;
        f22Var.z = list;
        f22Var.A = list;
        f22Var.B = list;
        f22Var.C = list;
        f22Var.D = list;
        f22Var.E = list;
        f22Var.F = list;
        f22Var.G = list;
        return f22Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        g22 g = g();
        if (g.b()) {
            return g;
        }
        throw new qf();
    }

    public final Object clone() {
        f22 h = h();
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
            q61 r1 = defpackage.g22.K     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            g22 r1 = new g22     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.i(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            g22 r4 = (defpackage.g22) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f22.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        i((g22) jt0Var);
        return this;
    }

    public final g22 g() {
        g22 g22Var = new g22(this);
        int i = this.k;
        int i2 = (i & 1) != 1 ? 0 : 1;
        g22Var.k = this.l;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        g22Var.l = this.m;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        g22Var.m = this.n;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        g22Var.n = this.o;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        g22Var.o = this.p;
        if ((i & 32) == 32) {
            this.q = Collections.unmodifiableList(this.q);
            this.k &= -33;
        }
        g22Var.p = this.q;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        g22Var.q = this.r;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        g22Var.r = this.s;
        if ((this.k & 256) == 256) {
            this.t = Collections.unmodifiableList(this.t);
            this.k &= -257;
        }
        g22Var.s = this.t;
        if ((this.k & 512) == 512) {
            this.u = Collections.unmodifiableList(this.u);
            this.k &= -513;
        }
        g22Var.t = this.u;
        if ((this.k & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
            this.v = Collections.unmodifiableList(this.v);
            this.k &= -1025;
        }
        g22Var.v = this.v;
        if ((i & 2048) == 2048) {
            i2 |= 128;
        }
        g22Var.w = this.w;
        if ((i & StringScratchKt.MAX_RETAINED_STRING_UNITS) == 4096) {
            i2 |= 256;
        }
        g22Var.x = this.x;
        if ((i & 8192) == 8192) {
            i2 |= 512;
        }
        g22Var.y = this.y;
        if ((this.k & 16384) == 16384) {
            this.z = Collections.unmodifiableList(this.z);
            this.k &= -16385;
        }
        g22Var.z = this.z;
        if ((this.k & 32768) == 32768) {
            this.A = Collections.unmodifiableList(this.A);
            this.k &= -32769;
        }
        g22Var.A = this.A;
        if ((this.k & WorkletsWebSocket.MAX_HANDSHAKE_BYTES) == 65536) {
            this.B = Collections.unmodifiableList(this.B);
            this.k &= -65537;
        }
        g22Var.B = this.B;
        if ((this.k & 131072) == 131072) {
            this.C = Collections.unmodifiableList(this.C);
            this.k &= -131073;
        }
        g22Var.C = this.C;
        if ((this.k & 262144) == 262144) {
            this.D = Collections.unmodifiableList(this.D);
            this.k &= -262145;
        }
        g22Var.D = this.D;
        if ((this.k & 524288) == 524288) {
            this.E = Collections.unmodifiableList(this.E);
            this.k &= -524289;
        }
        g22Var.E = this.E;
        if ((this.k & 1048576) == 1048576) {
            this.F = Collections.unmodifiableList(this.F);
            this.k &= -1048577;
        }
        g22Var.F = this.F;
        if ((this.k & 2097152) == 2097152) {
            this.G = Collections.unmodifiableList(this.G);
            this.k &= -2097153;
        }
        g22Var.G = this.G;
        g22Var.j = i2;
        return g22Var;
    }

    public final void i(g22 g22Var) {
        y22 y22Var;
        q22 q22Var;
        q22 q22Var2;
        if (g22Var == g22.J) {
            return;
        }
        int i = g22Var.j;
        if ((i & 1) == 1) {
            int i2 = g22Var.k;
            this.k = 1 | this.k;
            this.l = i2;
        }
        if ((i & 2) == 2) {
            int i3 = g22Var.l;
            this.k = 2 | this.k;
            this.m = i3;
        }
        if ((i & 4) == 4) {
            int i4 = g22Var.m;
            this.k = 4 | this.k;
            this.n = i4;
        }
        if ((i & 8) == 8) {
            q22 q22Var3 = g22Var.n;
            if ((this.k & 8) != 8 || (q22Var2 = this.o) == q22.A) {
                this.o = q22Var3;
            } else {
                p22 r = q22.r(q22Var2);
                r.i(q22Var3);
                this.o = r.g();
            }
            this.k |= 8;
        }
        if ((g22Var.j & 16) == 16) {
            int i5 = g22Var.o;
            this.k = 16 | this.k;
            this.p = i5;
        }
        if (!g22Var.p.isEmpty()) {
            if (this.q.isEmpty()) {
                this.q = g22Var.p;
                this.k &= -33;
            } else {
                if ((this.k & 32) != 32) {
                    this.q = new ArrayList(this.q);
                    this.k |= 32;
                }
                this.q.addAll(g22Var.p);
            }
        }
        if ((g22Var.j & 32) == 32) {
            q22 q22Var4 = g22Var.q;
            if ((this.k & 64) != 64 || (q22Var = this.r) == q22.A) {
                this.r = q22Var4;
            } else {
                p22 r2 = q22.r(q22Var);
                r2.i(q22Var4);
                this.r = r2.g();
            }
            this.k |= 64;
        }
        if ((g22Var.j & 64) == 64) {
            int i6 = g22Var.r;
            this.k |= 128;
            this.s = i6;
        }
        if (!g22Var.s.isEmpty()) {
            if (this.t.isEmpty()) {
                this.t = g22Var.s;
                this.k &= -257;
            } else {
                if ((this.k & 256) != 256) {
                    this.t = new ArrayList(this.t);
                    this.k |= 256;
                }
                this.t.addAll(g22Var.s);
            }
        }
        if (!g22Var.t.isEmpty()) {
            if (this.u.isEmpty()) {
                this.u = g22Var.t;
                this.k &= -513;
            } else {
                if ((this.k & 512) != 512) {
                    this.u = new ArrayList(this.u);
                    this.k |= 512;
                }
                this.u.addAll(g22Var.t);
            }
        }
        if (!g22Var.v.isEmpty()) {
            if (this.v.isEmpty()) {
                this.v = g22Var.v;
                this.k &= -1025;
            } else {
                if ((this.k & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 1024) {
                    this.v = new ArrayList(this.v);
                    this.k |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                }
                this.v.addAll(g22Var.v);
            }
        }
        if ((g22Var.j & 128) == 128) {
            y22 y22Var2 = g22Var.w;
            if ((this.k & 2048) != 2048 || (y22Var = this.w) == y22.u) {
                this.w = y22Var2;
            } else {
                x22 h = x22.h();
                h.i(y22Var);
                h.i(y22Var2);
                this.w = h.g();
            }
            this.k |= 2048;
        }
        int i7 = g22Var.j;
        if ((i7 & 256) == 256) {
            int i8 = g22Var.x;
            this.k |= StringScratchKt.MAX_RETAINED_STRING_UNITS;
            this.x = i8;
        }
        if ((i7 & 512) == 512) {
            int i9 = g22Var.y;
            this.k |= 8192;
            this.y = i9;
        }
        if (!g22Var.z.isEmpty()) {
            if (this.z.isEmpty()) {
                this.z = g22Var.z;
                this.k &= -16385;
            } else {
                if ((this.k & 16384) != 16384) {
                    this.z = new ArrayList(this.z);
                    this.k |= 16384;
                }
                this.z.addAll(g22Var.z);
            }
        }
        if (!g22Var.A.isEmpty()) {
            if (this.A.isEmpty()) {
                this.A = g22Var.A;
                this.k &= -32769;
            } else {
                if ((this.k & 32768) != 32768) {
                    this.A = new ArrayList(this.A);
                    this.k |= 32768;
                }
                this.A.addAll(g22Var.A);
            }
        }
        if (!g22Var.B.isEmpty()) {
            if (this.B.isEmpty()) {
                this.B = g22Var.B;
                this.k &= -65537;
            } else {
                if ((this.k & WorkletsWebSocket.MAX_HANDSHAKE_BYTES) != 65536) {
                    this.B = new ArrayList(this.B);
                    this.k |= WorkletsWebSocket.MAX_HANDSHAKE_BYTES;
                }
                this.B.addAll(g22Var.B);
            }
        }
        if (!g22Var.C.isEmpty()) {
            if (this.C.isEmpty()) {
                this.C = g22Var.C;
                this.k &= -131073;
            } else {
                if ((this.k & 131072) != 131072) {
                    this.C = new ArrayList(this.C);
                    this.k |= 131072;
                }
                this.C.addAll(g22Var.C);
            }
        }
        if (!g22Var.D.isEmpty()) {
            if (this.D.isEmpty()) {
                this.D = g22Var.D;
                this.k &= -262145;
            } else {
                if ((this.k & 262144) != 262144) {
                    this.D = new ArrayList(this.D);
                    this.k |= 262144;
                }
                this.D.addAll(g22Var.D);
            }
        }
        if (!g22Var.E.isEmpty()) {
            if (this.E.isEmpty()) {
                this.E = g22Var.E;
                this.k &= -524289;
            } else {
                if ((this.k & 524288) != 524288) {
                    this.E = new ArrayList(this.E);
                    this.k |= 524288;
                }
                this.E.addAll(g22Var.E);
            }
        }
        if (!g22Var.F.isEmpty()) {
            if (this.F.isEmpty()) {
                this.F = g22Var.F;
                this.k &= -1048577;
            } else {
                if ((this.k & 1048576) != 1048576) {
                    this.F = new ArrayList(this.F);
                    this.k |= 1048576;
                }
                this.F.addAll(g22Var.F);
            }
        }
        if (!g22Var.G.isEmpty()) {
            if (this.G.isEmpty()) {
                this.G = g22Var.G;
                this.k &= -2097153;
            } else {
                if ((this.k & 2097152) != 2097152) {
                    this.G = new ArrayList(this.G);
                    this.k |= 2097152;
                }
                this.G.addAll(g22Var.G);
            }
        }
        f(g22Var);
        this.h = this.h.h(g22Var.i);
    }
}
