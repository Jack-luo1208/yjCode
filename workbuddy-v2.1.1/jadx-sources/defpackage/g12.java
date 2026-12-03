package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g12 extends ft0 {
    public int A;
    public q22 B;
    public int C;
    public List D;
    public List E;
    public List F;
    public List G;
    public w22 H;
    public List I;
    public d32 J;
    public List K;
    public int k;
    public int l;
    public int m;
    public int n;
    public List o;
    public List p;
    public List q;
    public List r;
    public List s;
    public List t;
    public List u;
    public List v;
    public List w;
    public List x;
    public List y;
    public List z;

    public static g12 h() {
        g12 g12Var = new g12();
        g12Var.l = 6;
        List list = Collections.EMPTY_LIST;
        g12Var.o = list;
        g12Var.p = list;
        g12Var.q = list;
        g12Var.r = list;
        g12Var.s = list;
        g12Var.t = list;
        g12Var.u = list;
        g12Var.v = list;
        g12Var.w = list;
        g12Var.x = list;
        g12Var.y = list;
        g12Var.z = list;
        g12Var.B = q22.A;
        g12Var.D = list;
        g12Var.E = list;
        g12Var.F = list;
        g12Var.G = list;
        g12Var.H = w22.n;
        g12Var.I = list;
        g12Var.J = d32.l;
        g12Var.K = list;
        return g12Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        i12 g = g();
        if (g.b()) {
            return g;
        }
        throw new qf();
    }

    public final Object clone() {
        g12 h = h();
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
            q61 r1 = defpackage.i12.T     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            i12 r1 = new i12     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.i(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            i12 r4 = (defpackage.i12) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g12.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        i((i12) jt0Var);
        return this;
    }

    public final i12 g() {
        i12 i12Var = new i12(this);
        int i = this.k;
        int i2 = (i & 1) != 1 ? 0 : 1;
        i12Var.k = this.l;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        i12Var.l = this.m;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        i12Var.m = this.n;
        if ((i & 8) == 8) {
            this.o = Collections.unmodifiableList(this.o);
            this.k &= -9;
        }
        i12Var.n = this.o;
        if ((this.k & 16) == 16) {
            this.p = Collections.unmodifiableList(this.p);
            this.k &= -17;
        }
        i12Var.o = this.p;
        if ((this.k & 32) == 32) {
            this.q = Collections.unmodifiableList(this.q);
            this.k &= -33;
        }
        i12Var.p = this.q;
        if ((this.k & 64) == 64) {
            this.r = Collections.unmodifiableList(this.r);
            this.k &= -65;
        }
        i12Var.r = this.r;
        if ((this.k & 128) == 128) {
            this.s = Collections.unmodifiableList(this.s);
            this.k &= -129;
        }
        i12Var.t = this.s;
        if ((this.k & 256) == 256) {
            this.t = Collections.unmodifiableList(this.t);
            this.k &= -257;
        }
        i12Var.u = this.t;
        if ((this.k & 512) == 512) {
            this.u = Collections.unmodifiableList(this.u);
            this.k &= -513;
        }
        i12Var.w = this.u;
        if ((this.k & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
            this.v = Collections.unmodifiableList(this.v);
            this.k &= -1025;
        }
        i12Var.x = this.v;
        if ((this.k & 2048) == 2048) {
            this.w = Collections.unmodifiableList(this.w);
            this.k &= -2049;
        }
        i12Var.y = this.w;
        if ((this.k & StringScratchKt.MAX_RETAINED_STRING_UNITS) == 4096) {
            this.x = Collections.unmodifiableList(this.x);
            this.k &= -4097;
        }
        i12Var.z = this.x;
        if ((this.k & 8192) == 8192) {
            this.y = Collections.unmodifiableList(this.y);
            this.k &= -8193;
        }
        i12Var.A = this.y;
        if ((this.k & 16384) == 16384) {
            this.z = Collections.unmodifiableList(this.z);
            this.k &= -16385;
        }
        i12Var.B = this.z;
        if ((i & 32768) == 32768) {
            i2 |= 8;
        }
        i12Var.D = this.A;
        if ((i & WorkletsWebSocket.MAX_HANDSHAKE_BYTES) == 65536) {
            i2 |= 16;
        }
        i12Var.E = this.B;
        if ((i & 131072) == 131072) {
            i2 |= 32;
        }
        i12Var.F = this.C;
        if ((this.k & 262144) == 262144) {
            this.D = Collections.unmodifiableList(this.D);
            this.k &= -262145;
        }
        i12Var.G = this.D;
        if ((this.k & 524288) == 524288) {
            this.E = Collections.unmodifiableList(this.E);
            this.k &= -524289;
        }
        i12Var.I = this.E;
        if ((this.k & 1048576) == 1048576) {
            this.F = Collections.unmodifiableList(this.F);
            this.k &= -1048577;
        }
        i12Var.J = this.F;
        if ((this.k & 2097152) == 2097152) {
            this.G = Collections.unmodifiableList(this.G);
            this.k &= -2097153;
        }
        i12Var.L = this.G;
        if ((i & 4194304) == 4194304) {
            i2 |= 64;
        }
        i12Var.M = this.H;
        if ((this.k & 8388608) == 8388608) {
            this.I = Collections.unmodifiableList(this.I);
            this.k &= -8388609;
        }
        i12Var.N = this.I;
        if ((i & WorkletsWebSocket.MAX_MESSAGE_BYTES) == 16777216) {
            i2 |= 128;
        }
        i12Var.O = this.J;
        if ((this.k & 33554432) == 33554432) {
            this.K = Collections.unmodifiableList(this.K);
            this.k &= -33554433;
        }
        i12Var.P = this.K;
        i12Var.j = i2;
        return i12Var;
    }

    public final void i(i12 i12Var) {
        d32 d32Var;
        w22 w22Var;
        q22 q22Var;
        if (i12Var == i12.S) {
            return;
        }
        int i = i12Var.j;
        if ((i & 1) == 1) {
            int i2 = i12Var.k;
            this.k = 1 | this.k;
            this.l = i2;
        }
        if ((i & 2) == 2) {
            int i3 = i12Var.l;
            this.k |= 2;
            this.m = i3;
        }
        if ((i & 4) == 4) {
            int i4 = i12Var.m;
            this.k = 4 | this.k;
            this.n = i4;
        }
        if (!i12Var.n.isEmpty()) {
            if (this.o.isEmpty()) {
                this.o = i12Var.n;
                this.k &= -9;
            } else {
                if ((this.k & 8) != 8) {
                    this.o = new ArrayList(this.o);
                    this.k |= 8;
                }
                this.o.addAll(i12Var.n);
            }
        }
        if (!i12Var.o.isEmpty()) {
            if (this.p.isEmpty()) {
                this.p = i12Var.o;
                this.k &= -17;
            } else {
                if ((this.k & 16) != 16) {
                    this.p = new ArrayList(this.p);
                    this.k |= 16;
                }
                this.p.addAll(i12Var.o);
            }
        }
        if (!i12Var.p.isEmpty()) {
            if (this.q.isEmpty()) {
                this.q = i12Var.p;
                this.k &= -33;
            } else {
                if ((this.k & 32) != 32) {
                    this.q = new ArrayList(this.q);
                    this.k |= 32;
                }
                this.q.addAll(i12Var.p);
            }
        }
        if (!i12Var.r.isEmpty()) {
            if (this.r.isEmpty()) {
                this.r = i12Var.r;
                this.k &= -65;
            } else {
                if ((this.k & 64) != 64) {
                    this.r = new ArrayList(this.r);
                    this.k |= 64;
                }
                this.r.addAll(i12Var.r);
            }
        }
        if (!i12Var.t.isEmpty()) {
            if (this.s.isEmpty()) {
                this.s = i12Var.t;
                this.k &= -129;
            } else {
                if ((this.k & 128) != 128) {
                    this.s = new ArrayList(this.s);
                    this.k |= 128;
                }
                this.s.addAll(i12Var.t);
            }
        }
        if (!i12Var.u.isEmpty()) {
            if (this.t.isEmpty()) {
                this.t = i12Var.u;
                this.k &= -257;
            } else {
                if ((this.k & 256) != 256) {
                    this.t = new ArrayList(this.t);
                    this.k |= 256;
                }
                this.t.addAll(i12Var.u);
            }
        }
        if (!i12Var.w.isEmpty()) {
            if (this.u.isEmpty()) {
                this.u = i12Var.w;
                this.k &= -513;
            } else {
                if ((this.k & 512) != 512) {
                    this.u = new ArrayList(this.u);
                    this.k |= 512;
                }
                this.u.addAll(i12Var.w);
            }
        }
        if (!i12Var.x.isEmpty()) {
            if (this.v.isEmpty()) {
                this.v = i12Var.x;
                this.k &= -1025;
            } else {
                if ((this.k & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 1024) {
                    this.v = new ArrayList(this.v);
                    this.k |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                }
                this.v.addAll(i12Var.x);
            }
        }
        if (!i12Var.y.isEmpty()) {
            if (this.w.isEmpty()) {
                this.w = i12Var.y;
                this.k &= -2049;
            } else {
                if ((this.k & 2048) != 2048) {
                    this.w = new ArrayList(this.w);
                    this.k |= 2048;
                }
                this.w.addAll(i12Var.y);
            }
        }
        if (!i12Var.z.isEmpty()) {
            if (this.x.isEmpty()) {
                this.x = i12Var.z;
                this.k &= -4097;
            } else {
                if ((this.k & StringScratchKt.MAX_RETAINED_STRING_UNITS) != 4096) {
                    this.x = new ArrayList(this.x);
                    this.k |= StringScratchKt.MAX_RETAINED_STRING_UNITS;
                }
                this.x.addAll(i12Var.z);
            }
        }
        if (!i12Var.A.isEmpty()) {
            if (this.y.isEmpty()) {
                this.y = i12Var.A;
                this.k &= -8193;
            } else {
                if ((this.k & 8192) != 8192) {
                    this.y = new ArrayList(this.y);
                    this.k |= 8192;
                }
                this.y.addAll(i12Var.A);
            }
        }
        if (!i12Var.B.isEmpty()) {
            if (this.z.isEmpty()) {
                this.z = i12Var.B;
                this.k &= -16385;
            } else {
                if ((this.k & 16384) != 16384) {
                    this.z = new ArrayList(this.z);
                    this.k |= 16384;
                }
                this.z.addAll(i12Var.B);
            }
        }
        int i5 = i12Var.j;
        if ((i5 & 8) == 8) {
            int i6 = i12Var.D;
            this.k |= 32768;
            this.A = i6;
        }
        if ((i5 & 16) == 16) {
            q22 q22Var2 = i12Var.E;
            if ((this.k & WorkletsWebSocket.MAX_HANDSHAKE_BYTES) != 65536 || (q22Var = this.B) == q22.A) {
                this.B = q22Var2;
            } else {
                p22 r = q22.r(q22Var);
                r.i(q22Var2);
                this.B = r.g();
            }
            this.k |= WorkletsWebSocket.MAX_HANDSHAKE_BYTES;
        }
        if ((i12Var.j & 32) == 32) {
            int i7 = i12Var.F;
            this.k |= 131072;
            this.C = i7;
        }
        if (!i12Var.G.isEmpty()) {
            if (this.D.isEmpty()) {
                this.D = i12Var.G;
                this.k &= -262145;
            } else {
                if ((this.k & 262144) != 262144) {
                    this.D = new ArrayList(this.D);
                    this.k |= 262144;
                }
                this.D.addAll(i12Var.G);
            }
        }
        if (!i12Var.I.isEmpty()) {
            if (this.E.isEmpty()) {
                this.E = i12Var.I;
                this.k &= -524289;
            } else {
                if ((this.k & 524288) != 524288) {
                    this.E = new ArrayList(this.E);
                    this.k |= 524288;
                }
                this.E.addAll(i12Var.I);
            }
        }
        if (!i12Var.J.isEmpty()) {
            if (this.F.isEmpty()) {
                this.F = i12Var.J;
                this.k &= -1048577;
            } else {
                if ((this.k & 1048576) != 1048576) {
                    this.F = new ArrayList(this.F);
                    this.k |= 1048576;
                }
                this.F.addAll(i12Var.J);
            }
        }
        if (!i12Var.L.isEmpty()) {
            if (this.G.isEmpty()) {
                this.G = i12Var.L;
                this.k &= -2097153;
            } else {
                if ((this.k & 2097152) != 2097152) {
                    this.G = new ArrayList(this.G);
                    this.k |= 2097152;
                }
                this.G.addAll(i12Var.L);
            }
        }
        if ((i12Var.j & 64) == 64) {
            w22 w22Var2 = i12Var.M;
            if ((this.k & 4194304) != 4194304 || (w22Var = this.H) == w22.n) {
                this.H = w22Var2;
            } else {
                e12 i8 = w22.i(w22Var);
                i8.j(w22Var2);
                this.H = i8.g();
            }
            this.k |= 4194304;
        }
        if (!i12Var.N.isEmpty()) {
            if (this.I.isEmpty()) {
                this.I = i12Var.N;
                this.k &= -8388609;
            } else {
                if ((this.k & 8388608) != 8388608) {
                    this.I = new ArrayList(this.I);
                    this.k |= 8388608;
                }
                this.I.addAll(i12Var.N);
            }
        }
        if ((i12Var.j & 128) == 128) {
            d32 d32Var2 = i12Var.O;
            if ((this.k & WorkletsWebSocket.MAX_MESSAGE_BYTES) != 16777216 || (d32Var = this.J) == d32.l) {
                this.J = d32Var2;
            } else {
                m12 m12Var = new m12(2);
                m12Var.k = Collections.EMPTY_LIST;
                m12Var.m(d32Var);
                m12Var.m(d32Var2);
                this.J = m12Var.i();
            }
            this.k |= WorkletsWebSocket.MAX_MESSAGE_BYTES;
        }
        if (!i12Var.P.isEmpty()) {
            if (this.K.isEmpty()) {
                this.K = i12Var.P;
                this.k &= -33554433;
            } else {
                if ((this.k & 33554432) != 33554432) {
                    this.K = new ArrayList(this.K);
                    this.k |= 33554432;
                }
                this.K.addAll(i12Var.P);
            }
        }
        f(i12Var);
        this.h = this.h.h(i12Var.i);
    }
}
