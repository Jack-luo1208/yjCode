package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e22 extends gt0 {
    public static final e22 q;
    public static final q61 r = new q61(17);
    public final ol i;
    public int j;
    public l22 k;
    public k22 l;
    public c22 m;
    public List n;
    public byte o;
    public int p;

    static {
        e22 e22Var = new e22();
        q = e22Var;
        e22Var.k = l22.l;
        e22Var.l = k22.l;
        e22Var.m = c22.r;
        e22Var.n = Collections.EMPTY_LIST;
    }

    public e22() {
        this.o = (byte) -1;
        this.p = -1;
        this.i = ol.h;
    }

    public e22(d22 d22Var) {
        super(d22Var);
        this.o = (byte) -1;
        this.p = -1;
        this.i = d22Var.h;
    }

    public e22(ls lsVar, pg0 pg0Var) {
        this.o = (byte) -1;
        this.p = -1;
        this.k = l22.l;
        this.l = k22.l;
        this.m = c22.r;
        this.n = Collections.EMPTY_LIST;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        b22 b22Var = null;
                        m12 m12Var = null;
                        m12 m12Var2 = null;
                        if (n == 10) {
                            if ((this.j & 1) == 1) {
                                l22 l22Var = this.k;
                                l22Var.getClass();
                                m12Var = new m12(3);
                                m12Var.k = ue1.i;
                                m12Var.l(l22Var);
                            }
                            l22 l22Var2 = (l22) lsVar.g(l22.m, pg0Var);
                            this.k = l22Var2;
                            if (m12Var != null) {
                                m12Var.l(l22Var2);
                                this.k = m12Var.h();
                            }
                            this.j |= 1;
                        } else if (n == 18) {
                            if ((this.j & 2) == 2) {
                                k22 k22Var = this.l;
                                k22Var.getClass();
                                m12Var2 = new m12(1);
                                m12Var2.k = Collections.EMPTY_LIST;
                                m12Var2.k(k22Var);
                            }
                            k22 k22Var2 = (k22) lsVar.g(k22.m, pg0Var);
                            this.l = k22Var2;
                            if (m12Var2 != null) {
                                m12Var2.k(k22Var2);
                                this.l = m12Var2.g();
                            }
                            this.j |= 2;
                        } else if (n == 26) {
                            if ((this.j & 4) == 4) {
                                c22 c22Var = this.m;
                                c22Var.getClass();
                                b22Var = b22.h();
                                b22Var.i(c22Var);
                            }
                            c22 c22Var2 = (c22) lsVar.g(c22.s, pg0Var);
                            this.m = c22Var2;
                            if (b22Var != null) {
                                b22Var.i(c22Var2);
                                this.m = b22Var.g();
                            }
                            this.j |= 4;
                        } else if (n == 34) {
                            int i = (c == true ? 1 : 0) & '\b';
                            c = c;
                            if (i != 8) {
                                this.n = new ArrayList();
                                c = '\b';
                            }
                            this.n.add(lsVar.g(i12.T, pg0Var));
                        } else if (!n(lsVar, j, pg0Var, n)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (((c == true ? 1 : 0) & '\b') == 8) {
                        this.n = Collections.unmodifiableList(this.n);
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
        if (((c == true ? 1 : 0) & '\b') == 8) {
            this.n = Collections.unmodifiableList(this.n);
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

    @Override // defpackage.en1
    public final j0 a() {
        return q;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.o;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.j & 2) == 2 && !this.l.b()) {
            this.o = (byte) 0;
            return false;
        }
        if ((this.j & 4) == 4 && !this.m.b()) {
            this.o = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.n.size(); i++) {
            if (!((i12) this.n.get(i)).b()) {
                this.o = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.o = (byte) 1;
            return true;
        }
        this.o = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.p;
        if (i != -1) {
            return i;
        }
        int d = (this.j & 1) == 1 ? ms.d(1, this.k) : 0;
        if ((this.j & 2) == 2) {
            d += ms.d(2, this.l);
        }
        if ((this.j & 4) == 4) {
            d += ms.d(3, this.m);
        }
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            d += ms.d(4, (j0) this.n.get(i2));
        }
        int size = this.i.size() + j() + d;
        this.p = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return d22.h();
    }

    @Override // defpackage.j0
    public final et0 e() {
        d22 h = d22.h();
        h.i(this);
        return h;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        jp0 jp0Var = new jp0(this);
        if ((this.j & 1) == 1) {
            msVar.o(1, this.k);
        }
        if ((this.j & 2) == 2) {
            msVar.o(2, this.l);
        }
        if ((this.j & 4) == 4) {
            msVar.o(3, this.m);
        }
        for (int i = 0; i < this.n.size(); i++) {
            msVar.o(4, (j0) this.n.get(i));
        }
        jp0Var.a1(WorkletsWebSocket.HTTP_OK, msVar);
        msVar.r(this.i);
    }
}
