package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j22 extends jt0 {
    public static final j22 o;
    public static final q61 p = new q61(20);
    public final ol h;
    public int i;
    public int j;
    public int k;
    public i22 l;
    public byte m;
    public int n;

    static {
        j22 j22Var = new j22();
        o = j22Var;
        j22Var.j = -1;
        j22Var.k = 0;
        j22Var.l = i22.PACKAGE;
    }

    public j22() {
        this.m = (byte) -1;
        this.n = -1;
        this.h = ol.h;
    }

    public j22(h22 h22Var) {
        this.m = (byte) -1;
        this.n = -1;
        this.h = h22Var.h;
    }

    public j22(ls lsVar) {
        this.m = (byte) -1;
        this.n = -1;
        this.j = -1;
        boolean z = false;
        this.k = 0;
        i22 i22Var = i22.PACKAGE;
        this.l = i22Var;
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
                        } else if (n == 16) {
                            this.i |= 2;
                            this.k = lsVar.k();
                        } else if (n == 24) {
                            int k = lsVar.k();
                            i22 i22Var2 = k != 0 ? k != 1 ? k != 2 ? null : i22.LOCAL : i22Var : i22.CLASS;
                            if (i22Var2 == null) {
                                j.v(n);
                                j.v(k);
                            } else {
                                this.i |= 4;
                                this.l = i22Var2;
                            }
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

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.m;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.i & 2) == 2) {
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
        int b = (this.i & 1) == 1 ? ms.b(1, this.j) : 0;
        if ((this.i & 2) == 2) {
            b += ms.b(2, this.k);
        }
        if ((this.i & 4) == 4) {
            b += ms.a(3, this.l.h);
        }
        int size = this.h.size() + b;
        this.n = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return h22.g();
    }

    @Override // defpackage.j0
    public final et0 e() {
        h22 g = h22.g();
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
        msVar.r(this.h);
    }
}
