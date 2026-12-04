package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c32 extends jt0 {
    public static final c32 r;
    public static final q61 s = new q61(28);
    public final ol h;
    public int i;
    public int j;
    public int k;
    public a32 l;
    public int m;
    public int n;
    public b32 o;
    public byte p;
    public int q;

    static {
        c32 c32Var = new c32();
        r = c32Var;
        c32Var.j = 0;
        c32Var.k = 0;
        c32Var.l = a32.ERROR;
        c32Var.m = 0;
        c32Var.n = 0;
        c32Var.o = b32.LANGUAGE_VERSION;
    }

    public c32() {
        this.p = (byte) -1;
        this.q = -1;
        this.h = ol.h;
    }

    public c32(ls lsVar) {
        this.p = (byte) -1;
        this.q = -1;
        boolean z = false;
        this.j = 0;
        this.k = 0;
        a32 a32Var = a32.ERROR;
        this.l = a32Var;
        this.m = 0;
        this.n = 0;
        b32 b32Var = b32.LANGUAGE_VERSION;
        this.o = b32Var;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.i |= 1;
                            this.j = lsVar.k();
                        } else if (n != 16) {
                            b32 b32Var2 = null;
                            a32 a32Var2 = null;
                            if (n == 24) {
                                int k = lsVar.k();
                                if (k == 0) {
                                    a32Var2 = a32.WARNING;
                                } else if (k == 1) {
                                    a32Var2 = a32Var;
                                } else if (k == 2) {
                                    a32Var2 = a32.HIDDEN;
                                }
                                if (a32Var2 == null) {
                                    j.v(n);
                                    j.v(k);
                                } else {
                                    this.i |= 4;
                                    this.l = a32Var2;
                                }
                            } else if (n == 32) {
                                this.i |= 8;
                                this.m = lsVar.k();
                            } else if (n == 40) {
                                this.i |= 16;
                                this.n = lsVar.k();
                            } else if (n == 48) {
                                int k2 = lsVar.k();
                                if (k2 == 0) {
                                    b32Var2 = b32Var;
                                } else if (k2 == 1) {
                                    b32Var2 = b32.COMPILER_VERSION;
                                } else if (k2 == 2) {
                                    b32Var2 = b32.API_VERSION;
                                }
                                if (b32Var2 == null) {
                                    j.v(n);
                                    j.v(k2);
                                } else {
                                    this.i |= 32;
                                    this.o = b32Var2;
                                }
                            } else if (!lsVar.q(n, j)) {
                            }
                        } else {
                            this.i |= 2;
                            this.k = lsVar.k();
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

    public c32(z22 z22Var) {
        this.p = (byte) -1;
        this.q = -1;
        this.h = z22Var.h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        if (this.p == 1) {
            return true;
        }
        this.p = (byte) 1;
        return true;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.q;
        if (i != -1) {
            return i;
        }
        int b = (this.i & 1) == 1 ? ms.b(1, this.j) : 0;
        if ((this.i & 2) == 2) {
            b += ms.b(2, this.k);
        }
        if ((this.i & 4) == 4) {
            b += ms.a(3, this.l.h);
        }
        if ((this.i & 8) == 8) {
            b += ms.b(4, this.m);
        }
        if ((this.i & 16) == 16) {
            b += ms.b(5, this.n);
        }
        if ((this.i & 32) == 32) {
            b += ms.a(6, this.o.h);
        }
        int size = this.h.size() + b;
        this.q = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return z22.g();
    }

    @Override // defpackage.j0
    public final et0 e() {
        z22 g = z22.g();
        g.h(this);
        return g;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        if ((this.i & 1) == 1) {
            msVar.m(1, this.j);
        }
        if ((this.i & 2) == 2) {
            msVar.m(2, this.k);
        }
        if ((this.i & 4) == 4) {
            msVar.l(3, this.l.h);
        }
        if ((this.i & 8) == 8) {
            msVar.m(4, this.m);
        }
        if ((this.i & 16) == 16) {
            msVar.m(5, this.n);
        }
        if ((this.i & 32) == 32) {
            msVar.l(6, this.o.h);
        }
        msVar.r(this.h);
    }
}
