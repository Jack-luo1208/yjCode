package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c12 extends jt0 {
    public static final c12 w;
    public static final q61 x = new q61(7);
    public final ol h;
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
    public byte u;
    public int v;

    static {
        c12 c12Var = new c12();
        w = c12Var;
        c12Var.i();
    }

    public c12() {
        this.u = (byte) -1;
        this.v = -1;
        this.h = ol.h;
    }

    public c12(a12 a12Var) {
        this.u = (byte) -1;
        this.v = -1;
        this.h = a12Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean] */
    public c12(ls lsVar, pg0 pg0Var) {
        e12 e12Var;
        this.u = (byte) -1;
        this.v = -1;
        i();
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        int i = 0;
        boolean z = false;
        char c = 0;
        while (true) {
            ?? r6 = 256;
            if (z) {
                if ((c & 256) == 256) {
                    this.r = Collections.unmodifiableList(this.r);
                }
                try {
                    j.k();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.h = mlVar.m();
                    throw th;
                }
                this.h = mlVar.m();
                return;
            }
            try {
                try {
                    int n = lsVar.n();
                    switch (n) {
                        case 0:
                            z = true;
                        case 8:
                            int k = lsVar.k();
                            b12 b = b12.b(k);
                            if (b == null) {
                                j.v(n);
                                j.v(k);
                            } else {
                                this.i |= 1;
                                this.j = b;
                            }
                        case 16:
                            this.i |= 2;
                            long l = lsVar.l();
                            this.k = (-(l & 1)) ^ (l >>> 1);
                        case 29:
                            this.i |= 4;
                            this.l = Float.intBitsToFloat(lsVar.i());
                        case 33:
                            this.i |= 8;
                            this.m = Double.longBitsToDouble(lsVar.j());
                        case 40:
                            this.i |= 16;
                            this.n = lsVar.k();
                        case 48:
                            this.i |= 32;
                            this.o = lsVar.k();
                        case 56:
                            this.i |= 64;
                            this.p = lsVar.k();
                        case 66:
                            if ((this.i & 128) == 128) {
                                f12 f12Var = this.q;
                                f12Var.getClass();
                                e12Var = new e12(i);
                                e12Var.k = Collections.EMPTY_LIST;
                                e12Var.i(f12Var);
                            } else {
                                e12Var = null;
                            }
                            f12 f12Var2 = (f12) lsVar.g(f12.o, pg0Var);
                            this.q = f12Var2;
                            if (e12Var != null) {
                                e12Var.i(f12Var2);
                                this.q = e12Var.f();
                            }
                            this.i |= 128;
                        case 74:
                            if ((c & 256) != 256) {
                                this.r = new ArrayList();
                                c = 256;
                            }
                            this.r.add(lsVar.g(x, pg0Var));
                        case WorkletsWebSocket.DEFAULT_PORT /* 80 */:
                            this.i |= 512;
                            this.t = lsVar.k();
                        case 88:
                            this.i |= 256;
                            this.s = lsVar.k();
                        default:
                            r6 = lsVar.q(n, j);
                            if (r6 == 0) {
                                z = true;
                            }
                    }
                } catch (Throwable th2) {
                    if ((c & 256) == r6) {
                        this.r = Collections.unmodifiableList(this.r);
                    }
                    try {
                        j.k();
                    } catch (IOException unused2) {
                    } catch (Throwable th3) {
                        this.h = mlVar.m();
                        throw th3;
                    }
                    this.h = mlVar.m();
                    throw th2;
                }
            } catch (j21 e) {
                e.h = this;
                throw e;
            } catch (IOException e2) {
                j21 j21Var = new j21(e2.getMessage());
                j21Var.h = this;
                throw j21Var;
            }
        }
    }

    public static a12 j(c12 c12Var) {
        a12 g = a12.g();
        g.h(c12Var);
        return g;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.u;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.i & 128) == 128 && !this.q.b()) {
            this.u = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.r.size(); i++) {
            if (!((c12) this.r.get(i)).b()) {
                this.u = (byte) 0;
                return false;
            }
        }
        this.u = (byte) 1;
        return true;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.v;
        if (i != -1) {
            return i;
        }
        int a = (this.i & 1) == 1 ? ms.a(1, this.j.h) : 0;
        if ((this.i & 2) == 2) {
            long j = this.k;
            a += ms.g((j >> 63) ^ (j << 1)) + ms.h(2);
        }
        if ((this.i & 4) == 4) {
            a += ms.h(3) + 4;
        }
        if ((this.i & 8) == 8) {
            a += ms.h(4) + 8;
        }
        if ((this.i & 16) == 16) {
            a += ms.b(5, this.n);
        }
        if ((this.i & 32) == 32) {
            a += ms.b(6, this.o);
        }
        if ((this.i & 64) == 64) {
            a += ms.b(7, this.p);
        }
        if ((this.i & 128) == 128) {
            a += ms.d(8, this.q);
        }
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            a += ms.d(9, (j0) this.r.get(i2));
        }
        if ((this.i & 512) == 512) {
            a += ms.b(10, this.t);
        }
        if ((this.i & 256) == 256) {
            a += ms.b(11, this.s);
        }
        int size = this.h.size() + a;
        this.v = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return a12.g();
    }

    @Override // defpackage.j0
    public final et0 e() {
        return j(this);
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        if ((this.i & 1) == 1) {
            msVar.l(1, this.j.h);
        }
        if ((this.i & 2) == 2) {
            long j = this.k;
            msVar.x(2, 0);
            msVar.w((j >> 63) ^ (j << 1));
        }
        if ((this.i & 4) == 4) {
            float f = this.l;
            msVar.x(3, 5);
            msVar.t(Float.floatToRawIntBits(f));
        }
        if ((this.i & 8) == 8) {
            double d = this.m;
            msVar.x(4, 1);
            msVar.u(Double.doubleToRawLongBits(d));
        }
        if ((this.i & 16) == 16) {
            msVar.m(5, this.n);
        }
        if ((this.i & 32) == 32) {
            msVar.m(6, this.o);
        }
        if ((this.i & 64) == 64) {
            msVar.m(7, this.p);
        }
        if ((this.i & 128) == 128) {
            msVar.o(8, this.q);
        }
        for (int i = 0; i < this.r.size(); i++) {
            msVar.o(9, (j0) this.r.get(i));
        }
        if ((this.i & 512) == 512) {
            msVar.m(10, this.t);
        }
        if ((this.i & 256) == 256) {
            msVar.m(11, this.s);
        }
        msVar.r(this.h);
    }

    public final void i() {
        this.j = b12.BYTE;
        this.k = 0L;
        this.l = 0.0f;
        this.m = 0.0d;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = f12.n;
        this.r = Collections.EMPTY_LIST;
        this.s = 0;
        this.t = 0;
    }
}
