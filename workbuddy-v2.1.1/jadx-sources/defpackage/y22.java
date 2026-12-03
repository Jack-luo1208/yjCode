package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y22 extends gt0 {
    public static final y22 u;
    public static final q61 v = new q61(27);
    public final ol i;
    public int j;
    public int k;
    public int l;
    public q22 m;
    public int n;
    public q22 o;
    public int p;
    public List q;
    public c12 r;
    public byte s;
    public int t;

    static {
        y22 y22Var = new y22();
        u = y22Var;
        y22Var.k = 0;
        y22Var.l = 0;
        q22 q22Var = q22.A;
        y22Var.m = q22Var;
        y22Var.n = 0;
        y22Var.o = q22Var;
        y22Var.p = 0;
        y22Var.q = Collections.EMPTY_LIST;
        y22Var.r = c12.w;
    }

    public y22() {
        this.s = (byte) -1;
        this.t = -1;
        this.i = ol.h;
    }

    public y22(ls lsVar, pg0 pg0Var) {
        this.s = (byte) -1;
        this.t = -1;
        boolean z = false;
        this.k = 0;
        this.l = 0;
        q22 q22Var = q22.A;
        this.m = q22Var;
        this.n = 0;
        this.o = q22Var;
        this.p = 0;
        this.q = Collections.EMPTY_LIST;
        this.r = c12.w;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.j |= 1;
                            this.k = lsVar.k();
                        } else if (n != 16) {
                            a12 a12Var = null;
                            p22 p22Var = null;
                            p22 p22Var2 = null;
                            if (n == 26) {
                                if ((this.j & 4) == 4) {
                                    q22 q22Var2 = this.m;
                                    q22Var2.getClass();
                                    p22Var = q22.r(q22Var2);
                                }
                                q22 q22Var3 = (q22) lsVar.g(q22.B, pg0Var);
                                this.m = q22Var3;
                                if (p22Var != null) {
                                    p22Var.i(q22Var3);
                                    this.m = p22Var.g();
                                }
                                this.j |= 4;
                            } else if (n == 34) {
                                if ((this.j & 16) == 16) {
                                    q22 q22Var4 = this.o;
                                    q22Var4.getClass();
                                    p22Var2 = q22.r(q22Var4);
                                }
                                q22 q22Var5 = (q22) lsVar.g(q22.B, pg0Var);
                                this.o = q22Var5;
                                if (p22Var2 != null) {
                                    p22Var2.i(q22Var5);
                                    this.o = p22Var2.g();
                                }
                                this.j |= 16;
                            } else if (n == 40) {
                                this.j |= 8;
                                this.n = lsVar.k();
                            } else if (n == 48) {
                                this.j |= 32;
                                this.p = lsVar.k();
                            } else if (n == 58) {
                                int i = (c == true ? 1 : 0) & '@';
                                c = c;
                                if (i != 64) {
                                    this.q = new ArrayList();
                                    c = '@';
                                }
                                this.q.add(lsVar.g(f12.o, pg0Var));
                            } else if (n == 66) {
                                if ((this.j & 64) == 64) {
                                    c12 c12Var = this.r;
                                    c12Var.getClass();
                                    a12Var = c12.j(c12Var);
                                }
                                c12 c12Var2 = (c12) lsVar.g(c12.x, pg0Var);
                                this.r = c12Var2;
                                if (a12Var != null) {
                                    a12Var.h(c12Var2);
                                    this.r = a12Var.f();
                                }
                                this.j |= 64;
                            } else if (!n(lsVar, j, pg0Var, n)) {
                            }
                        } else {
                            this.j |= 2;
                            this.l = lsVar.k();
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (((c == true ? 1 : 0) & '@') == 64) {
                        this.q = Collections.unmodifiableList(this.q);
                    }
                    try {
                        j.k();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.i = mlVar.m();
                        throw th2;
                    }
                    this.i = mlVar.m();
                    m();
                    throw th;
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
        if (((c == true ? 1 : 0) & '@') == 64) {
            this.q = Collections.unmodifiableList(this.q);
        }
        try {
            j.k();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.i = mlVar.m();
            throw th3;
        }
        this.i = mlVar.m();
        m();
    }

    public y22(x22 x22Var) {
        super(x22Var);
        this.s = (byte) -1;
        this.t = -1;
        this.i = x22Var.h;
    }

    @Override // defpackage.en1
    public final j0 a() {
        return u;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.s;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.j;
        if ((i & 2) != 2) {
            this.s = (byte) 0;
            return false;
        }
        if ((i & 4) == 4 && !this.m.b()) {
            this.s = (byte) 0;
            return false;
        }
        if ((this.j & 16) == 16 && !this.o.b()) {
            this.s = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            if (!((f12) this.q.get(i2)).b()) {
                this.s = (byte) 0;
                return false;
            }
        }
        if ((this.j & 64) == 64 && !this.r.b()) {
            this.s = (byte) 0;
            return false;
        }
        if (i()) {
            this.s = (byte) 1;
            return true;
        }
        this.s = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.t;
        if (i != -1) {
            return i;
        }
        int b = (this.j & 1) == 1 ? ms.b(1, this.k) : 0;
        if ((this.j & 2) == 2) {
            b += ms.b(2, this.l);
        }
        if ((this.j & 4) == 4) {
            b += ms.d(3, this.m);
        }
        if ((this.j & 16) == 16) {
            b += ms.d(4, this.o);
        }
        if ((this.j & 8) == 8) {
            b += ms.b(5, this.n);
        }
        if ((this.j & 32) == 32) {
            b += ms.b(6, this.p);
        }
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            b += ms.d(7, (j0) this.q.get(i2));
        }
        if ((this.j & 64) == 64) {
            b += ms.d(8, this.r);
        }
        int size = this.i.size() + j() + b;
        this.t = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return x22.h();
    }

    @Override // defpackage.j0
    public final et0 e() {
        x22 h = x22.h();
        h.i(this);
        return h;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        jp0 jp0Var = new jp0(this);
        if ((this.j & 1) == 1) {
            msVar.m(1, this.k);
        }
        if ((this.j & 2) == 2) {
            msVar.m(2, this.l);
        }
        if ((this.j & 4) == 4) {
            msVar.o(3, this.m);
        }
        if ((this.j & 16) == 16) {
            msVar.o(4, this.o);
        }
        if ((this.j & 8) == 8) {
            msVar.m(5, this.n);
        }
        if ((this.j & 32) == 32) {
            msVar.m(6, this.p);
        }
        for (int i = 0; i < this.q.size(); i++) {
            msVar.o(7, (j0) this.q.get(i));
        }
        if ((this.j & 64) == 64) {
            msVar.o(8, this.r);
        }
        jp0Var.a1(WorkletsWebSocket.HTTP_OK, msVar);
        msVar.r(this.i);
    }

    public final x22 p() {
        x22 h = x22.h();
        h.i(this);
        return h;
    }
}
