package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v61 extends jt0 {
    public static final v61 q;
    public static final q61 r = new q61(2);
    public final ol h;
    public int i;
    public s61 j;
    public t61 k;
    public t61 l;
    public t61 m;
    public t61 n;
    public byte o;
    public int p;

    static {
        v61 v61Var = new v61();
        q = v61Var;
        v61Var.j = s61.n;
        t61 t61Var = t61.n;
        v61Var.k = t61Var;
        v61Var.l = t61Var;
        v61Var.m = t61Var;
        v61Var.n = t61Var;
    }

    public v61() {
        this.o = (byte) -1;
        this.p = -1;
        this.h = ol.h;
    }

    public v61(ls lsVar, pg0 pg0Var) {
        this.o = (byte) -1;
        this.p = -1;
        this.j = s61.n;
        t61 t61Var = t61.n;
        this.k = t61Var;
        this.l = t61Var;
        this.m = t61Var;
        this.n = t61Var;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        int i = 0;
        boolean z = false;
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        r61 r61Var = null;
                        if (n == 10) {
                            if ((this.i & 1) == 1) {
                                s61 s61Var = this.j;
                                s61Var.getClass();
                                r61Var = new r61(i);
                                r61Var.h(s61Var);
                            }
                            s61 s61Var2 = (s61) lsVar.g(s61.o, pg0Var);
                            this.j = s61Var2;
                            if (r61Var != null) {
                                r61Var.h(s61Var2);
                                this.j = r61Var.f();
                            }
                            this.i |= 1;
                        } else if (n == 18) {
                            if ((this.i & 2) == 2) {
                                t61 t61Var2 = this.k;
                                t61Var2.getClass();
                                r61Var = t61.i(t61Var2);
                            }
                            t61 t61Var3 = (t61) lsVar.g(t61.o, pg0Var);
                            this.k = t61Var3;
                            if (r61Var != null) {
                                r61Var.i(t61Var3);
                                this.k = r61Var.g();
                            }
                            this.i |= 2;
                        } else if (n == 26) {
                            if ((this.i & 4) == 4) {
                                t61 t61Var4 = this.l;
                                t61Var4.getClass();
                                r61Var = t61.i(t61Var4);
                            }
                            t61 t61Var5 = (t61) lsVar.g(t61.o, pg0Var);
                            this.l = t61Var5;
                            if (r61Var != null) {
                                r61Var.i(t61Var5);
                                this.l = r61Var.g();
                            }
                            this.i |= 4;
                        } else if (n == 34) {
                            if ((this.i & 8) == 8) {
                                t61 t61Var6 = this.m;
                                t61Var6.getClass();
                                r61Var = t61.i(t61Var6);
                            }
                            t61 t61Var7 = (t61) lsVar.g(t61.o, pg0Var);
                            this.m = t61Var7;
                            if (r61Var != null) {
                                r61Var.i(t61Var7);
                                this.m = r61Var.g();
                            }
                            this.i |= 8;
                        } else if (n == 42) {
                            if ((this.i & 16) == 16) {
                                t61 t61Var8 = this.n;
                                t61Var8.getClass();
                                r61Var = t61.i(t61Var8);
                            }
                            t61 t61Var9 = (t61) lsVar.g(t61.o, pg0Var);
                            this.n = t61Var9;
                            if (r61Var != null) {
                                r61Var.i(t61Var9);
                                this.n = r61Var.g();
                            }
                            this.i |= 16;
                        } else if (!lsVar.q(n, j)) {
                        }
                    }
                    z = true;
                } catch (j21 e) {
                    e.h = this;
                    throw e;
                } catch (IOException e2) {
                    j21 j21Var = new j21(e2.getMessage());
                    j21Var.h = this;
                    throw j21Var;
                }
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

    public v61(u61 u61Var) {
        this.o = (byte) -1;
        this.p = -1;
        this.h = u61Var.h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        if (this.o == 1) {
            return true;
        }
        this.o = (byte) 1;
        return true;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.p;
        if (i != -1) {
            return i;
        }
        int d = (this.i & 1) == 1 ? ms.d(1, this.j) : 0;
        if ((this.i & 2) == 2) {
            d += ms.d(2, this.k);
        }
        if ((this.i & 4) == 4) {
            d += ms.d(3, this.l);
        }
        if ((this.i & 8) == 8) {
            d += ms.d(4, this.m);
        }
        if ((this.i & 16) == 16) {
            d += ms.d(5, this.n);
        }
        int size = this.h.size() + d;
        this.p = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return u61.g();
    }

    @Override // defpackage.j0
    public final et0 e() {
        u61 g = u61.g();
        g.h(this);
        return g;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        if ((this.i & 1) == 1) {
            msVar.o(1, this.j);
        }
        if ((this.i & 2) == 2) {
            msVar.o(2, this.k);
        }
        if ((this.i & 4) == 4) {
            msVar.o(3, this.l);
        }
        if ((this.i & 8) == 8) {
            msVar.o(4, this.m);
        }
        if ((this.i & 16) == 16) {
            msVar.o(5, this.n);
        }
        msVar.r(this.h);
    }

    public final boolean i() {
        return (this.i & 4) == 4;
    }
}
