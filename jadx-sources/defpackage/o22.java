package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o22 extends jt0 {
    public static final o22 o;
    public static final q61 p = new q61(23);
    public final ol h;
    public int i;
    public n22 j;
    public q22 k;
    public int l;
    public byte m;
    public int n;

    static {
        o22 o22Var = new o22();
        o = o22Var;
        o22Var.j = n22.INV;
        o22Var.k = q22.A;
        o22Var.l = 0;
    }

    public o22() {
        this.m = (byte) -1;
        this.n = -1;
        this.h = ol.h;
    }

    public o22(ls lsVar, pg0 pg0Var) {
        this.m = (byte) -1;
        this.n = -1;
        n22 n22Var = n22.INV;
        this.j = n22Var;
        this.k = q22.A;
        boolean z = false;
        this.l = 0;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        p22 p22Var = null;
                        n22 n22Var2 = null;
                        if (n == 8) {
                            int k = lsVar.k();
                            if (k == 0) {
                                n22Var2 = n22.IN;
                            } else if (k == 1) {
                                n22Var2 = n22.OUT;
                            } else if (k == 2) {
                                n22Var2 = n22Var;
                            } else if (k == 3) {
                                n22Var2 = n22.STAR;
                            }
                            if (n22Var2 == null) {
                                j.v(n);
                                j.v(k);
                            } else {
                                this.i |= 1;
                                this.j = n22Var2;
                            }
                        } else if (n == 18) {
                            if ((this.i & 2) == 2) {
                                q22 q22Var = this.k;
                                q22Var.getClass();
                                p22Var = q22.r(q22Var);
                            }
                            q22 q22Var2 = (q22) lsVar.g(q22.B, pg0Var);
                            this.k = q22Var2;
                            if (p22Var != null) {
                                p22Var.i(q22Var2);
                                this.k = p22Var.g();
                            }
                            this.i |= 2;
                        } else if (n == 24) {
                            this.i |= 4;
                            this.l = lsVar.k();
                        } else if (!lsVar.q(n, j)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    try {
                        j.k();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.h = mlVar.m();
                        throw th2;
                    }
                    this.h = mlVar.m();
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
        try {
            j.k();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.h = mlVar.m();
            throw th3;
        }
        this.h = mlVar.m();
    }

    public o22(m22 m22Var) {
        this.m = (byte) -1;
        this.n = -1;
        this.h = m22Var.h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.m;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.i & 2) != 2 || this.k.b()) {
            this.m = (byte) 1;
            return true;
        }
        this.m = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.n;
        if (i != -1) {
            return i;
        }
        int a = (this.i & 1) == 1 ? ms.a(1, this.j.h) : 0;
        if ((this.i & 2) == 2) {
            a += ms.d(2, this.k);
        }
        if ((this.i & 4) == 4) {
            a += ms.b(3, this.l);
        }
        int size = this.h.size() + a;
        this.n = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return m22.g();
    }

    @Override // defpackage.j0
    public final et0 e() {
        m22 g = m22.g();
        g.h(this);
        return g;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        if ((this.i & 1) == 1) {
            msVar.l(1, this.j.h);
        }
        if ((this.i & 2) == 2) {
            msVar.o(2, this.k);
        }
        if ((this.i & 4) == 4) {
            msVar.m(3, this.l);
        }
        msVar.r(this.h);
    }
}
