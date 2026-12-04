package defpackage;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x12 extends ft0 {
    public List A;
    public List B;
    public List C;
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
    public List w;
    public w22 x;
    public List y;
    public n12 z;

    public static x12 h() {
        x12 x12Var = new x12();
        x12Var.l = 6;
        x12Var.m = 6;
        q22 q22Var = q22.A;
        x12Var.o = q22Var;
        List list = Collections.EMPTY_LIST;
        x12Var.q = list;
        x12Var.r = q22Var;
        x12Var.t = list;
        x12Var.u = list;
        x12Var.v = list;
        x12Var.w = list;
        x12Var.x = w22.n;
        x12Var.y = list;
        x12Var.z = n12.l;
        x12Var.A = list;
        x12Var.B = list;
        x12Var.C = list;
        return x12Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        y12 g = g();
        if (g.b()) {
            return g;
        }
        throw new qf();
    }

    public final Object clone() {
        x12 h = h();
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
            q61 r1 = defpackage.y12.G     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            y12 r1 = new y12     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf defpackage.j21 -> L11
            r2.i(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            j0 r4 = r3.h     // Catch: java.lang.Throwable -> Lf
            y12 r4 = (defpackage.y12) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x12.d(ls, pg0):et0");
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        i((y12) jt0Var);
        return this;
    }

    public final y12 g() {
        y12 y12Var = new y12(this);
        int i = this.k;
        int i2 = (i & 1) != 1 ? 0 : 1;
        y12Var.k = this.l;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        y12Var.l = this.m;
        if ((i & 4) == 4) {
            i2 |= 4;
        }
        y12Var.m = this.n;
        if ((i & 8) == 8) {
            i2 |= 8;
        }
        y12Var.n = this.o;
        if ((i & 16) == 16) {
            i2 |= 16;
        }
        y12Var.o = this.p;
        if ((i & 32) == 32) {
            this.q = Collections.unmodifiableList(this.q);
            this.k &= -33;
        }
        y12Var.p = this.q;
        if ((i & 64) == 64) {
            i2 |= 32;
        }
        y12Var.q = this.r;
        if ((i & 128) == 128) {
            i2 |= 64;
        }
        y12Var.r = this.s;
        if ((this.k & 256) == 256) {
            this.t = Collections.unmodifiableList(this.t);
            this.k &= -257;
        }
        y12Var.s = this.t;
        if ((this.k & 512) == 512) {
            this.u = Collections.unmodifiableList(this.u);
            this.k &= -513;
        }
        y12Var.t = this.u;
        if ((this.k & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) == 1024) {
            this.v = Collections.unmodifiableList(this.v);
            this.k &= -1025;
        }
        y12Var.v = this.v;
        if ((this.k & 2048) == 2048) {
            this.w = Collections.unmodifiableList(this.w);
            this.k &= -2049;
        }
        y12Var.w = this.w;
        if ((i & StringScratchKt.MAX_RETAINED_STRING_UNITS) == 4096) {
            i2 |= 128;
        }
        y12Var.x = this.x;
        if ((this.k & 8192) == 8192) {
            this.y = Collections.unmodifiableList(this.y);
            this.k &= -8193;
        }
        y12Var.y = this.y;
        if ((i & 16384) == 16384) {
            i2 |= 256;
        }
        y12Var.z = this.z;
        if ((this.k & 32768) == 32768) {
            this.A = Collections.unmodifiableList(this.A);
            this.k &= -32769;
        }
        y12Var.A = this.A;
        if ((this.k & WorkletsWebSocket.MAX_HANDSHAKE_BYTES) == 65536) {
            this.B = Collections.unmodifiableList(this.B);
            this.k &= -65537;
        }
        y12Var.B = this.B;
        if ((this.k & 131072) == 131072) {
            this.C = Collections.unmodifiableList(this.C);
            this.k &= -131073;
        }
        y12Var.C = this.C;
        y12Var.j = i2;
        return y12Var;
    }

    public final void i(y12 y12Var) {
        n12 n12Var;
        w22 w22Var;
        q22 q22Var;
        q22 q22Var2;
        if (y12Var == y12.F) {
            return;
        }
        int i = y12Var.j;
        if ((i & 1) == 1) {
            int i2 = y12Var.k;
            this.k = 1 | this.k;
            this.l = i2;
        }
        if ((i & 2) == 2) {
            int i3 = y12Var.l;
            this.k = 2 | this.k;
            this.m = i3;
        }
        if ((i & 4) == 4) {
            int i4 = y12Var.m;
            this.k = 4 | this.k;
            this.n = i4;
        }
        if ((i & 8) == 8) {
            q22 q22Var3 = y12Var.n;
            if ((this.k & 8) != 8 || (q22Var2 = this.o) == q22.A) {
                this.o = q22Var3;
            } else {
                p22 r = q22.r(q22Var2);
                r.i(q22Var3);
                this.o = r.g();
            }
            this.k |= 8;
        }
        if ((y12Var.j & 16) == 16) {
            int i5 = y12Var.o;
            this.k = 16 | this.k;
            this.p = i5;
        }
        if (!y12Var.p.isEmpty()) {
            if (this.q.isEmpty()) {
                this.q = y12Var.p;
                this.k &= -33;
            } else {
                if ((this.k & 32) != 32) {
                    this.q = new ArrayList(this.q);
                    this.k |= 32;
                }
                this.q.addAll(y12Var.p);
            }
        }
        if ((y12Var.j & 32) == 32) {
            q22 q22Var4 = y12Var.q;
            if ((this.k & 64) != 64 || (q22Var = this.r) == q22.A) {
                this.r = q22Var4;
            } else {
                p22 r2 = q22.r(q22Var);
                r2.i(q22Var4);
                this.r = r2.g();
            }
            this.k |= 64;
        }
        if ((y12Var.j & 64) == 64) {
            int i6 = y12Var.r;
            this.k |= 128;
            this.s = i6;
        }
        if (!y12Var.s.isEmpty()) {
            if (this.t.isEmpty()) {
                this.t = y12Var.s;
                this.k &= -257;
            } else {
                if ((this.k & 256) != 256) {
                    this.t = new ArrayList(this.t);
                    this.k |= 256;
                }
                this.t.addAll(y12Var.s);
            }
        }
        if (!y12Var.t.isEmpty()) {
            if (this.u.isEmpty()) {
                this.u = y12Var.t;
                this.k &= -513;
            } else {
                if ((this.k & 512) != 512) {
                    this.u = new ArrayList(this.u);
                    this.k |= 512;
                }
                this.u.addAll(y12Var.t);
            }
        }
        if (!y12Var.v.isEmpty()) {
            if (this.v.isEmpty()) {
                this.v = y12Var.v;
                this.k &= -1025;
            } else {
                if ((this.k & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 1024) {
                    this.v = new ArrayList(this.v);
                    this.k |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
                }
                this.v.addAll(y12Var.v);
            }
        }
        if (!y12Var.w.isEmpty()) {
            if (this.w.isEmpty()) {
                this.w = y12Var.w;
                this.k &= -2049;
            } else {
                if ((this.k & 2048) != 2048) {
                    this.w = new ArrayList(this.w);
                    this.k |= 2048;
                }
                this.w.addAll(y12Var.w);
            }
        }
        if ((y12Var.j & 128) == 128) {
            w22 w22Var2 = y12Var.x;
            if ((this.k & StringScratchKt.MAX_RETAINED_STRING_UNITS) != 4096 || (w22Var = this.x) == w22.n) {
                this.x = w22Var2;
            } else {
                e12 i7 = w22.i(w22Var);
                i7.j(w22Var2);
                this.x = i7.g();
            }
            this.k |= StringScratchKt.MAX_RETAINED_STRING_UNITS;
        }
        if (!y12Var.y.isEmpty()) {
            if (this.y.isEmpty()) {
                this.y = y12Var.y;
                this.k &= -8193;
            } else {
                if ((this.k & 8192) != 8192) {
                    this.y = new ArrayList(this.y);
                    this.k |= 8192;
                }
                this.y.addAll(y12Var.y);
            }
        }
        if ((y12Var.j & 256) == 256) {
            n12 n12Var2 = y12Var.z;
            if ((this.k & 16384) != 16384 || (n12Var = this.z) == n12.l) {
                this.z = n12Var2;
            } else {
                m12 m12Var = new m12(0);
                m12Var.k = Collections.EMPTY_LIST;
                m12Var.j(n12Var);
                m12Var.j(n12Var2);
                this.z = m12Var.f();
            }
            this.k |= 16384;
        }
        if (!y12Var.A.isEmpty()) {
            if (this.A.isEmpty()) {
                this.A = y12Var.A;
                this.k &= -32769;
            } else {
                if ((this.k & 32768) != 32768) {
                    this.A = new ArrayList(this.A);
                    this.k |= 32768;
                }
                this.A.addAll(y12Var.A);
            }
        }
        if (!y12Var.B.isEmpty()) {
            if (this.B.isEmpty()) {
                this.B = y12Var.B;
                this.k &= -65537;
            } else {
                if ((this.k & WorkletsWebSocket.MAX_HANDSHAKE_BYTES) != 65536) {
                    this.B = new ArrayList(this.B);
                    this.k |= WorkletsWebSocket.MAX_HANDSHAKE_BYTES;
                }
                this.B.addAll(y12Var.B);
            }
        }
        if (!y12Var.C.isEmpty()) {
            if (this.C.isEmpty()) {
                this.C = y12Var.C;
                this.k &= -131073;
            } else {
                if ((this.k & 131072) != 131072) {
                    this.C = new ArrayList(this.C);
                    this.k |= 131072;
                }
                this.C.addAll(y12Var.C);
            }
        }
        f(y12Var);
        this.h = this.h.h(y12Var.i);
    }
}
