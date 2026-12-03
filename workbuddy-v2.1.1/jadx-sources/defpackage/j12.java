package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j12 extends jt0 {
    public static final j12 n;
    public static final q61 o = new q61(9);
    public final ol h;
    public int i;
    public int j;
    public ug1 k;
    public byte l;
    public int m;

    static {
        j12 j12Var = new j12();
        n = j12Var;
        j12Var.j = 0;
        j12Var.k = ol.h;
    }

    public j12() {
        this.l = (byte) -1;
        this.m = -1;
        this.h = ol.h;
    }

    public j12(ls lsVar) {
        this.l = (byte) -1;
        this.m = -1;
        boolean z = false;
        this.j = 0;
        this.k = ol.h;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        while (!z) {
            try {
                try {
                    try {
                        int n2 = lsVar.n();
                        if (n2 != 0) {
                            if (n2 == 8) {
                                this.i |= 1;
                                this.j = lsVar.k();
                            } else if (n2 == 18) {
                                this.i |= 2;
                                this.k = lsVar.e();
                            } else if (!lsVar.q(n2, j)) {
                            }
                        }
                        z = true;
                    } catch (IOException e) {
                        j21 j21Var = new j21(e.getMessage());
                        j21Var.h = this;
                        throw j21Var;
                    }
                } catch (j21 e2) {
                    e2.h = this;
                    throw e2;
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

    public j12(z02 z02Var) {
        this.l = (byte) -1;
        this.m = -1;
        this.h = z02Var.h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.l;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.i;
        if ((i & 1) != 1) {
            this.l = (byte) 0;
            return false;
        }
        if ((i & 2) == 2) {
            this.l = (byte) 1;
            return true;
        }
        this.l = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.m;
        if (i != -1) {
            return i;
        }
        int b = (this.i & 1) == 1 ? ms.b(1, this.j) : 0;
        if ((this.i & 2) == 2) {
            ug1 ug1Var = this.k;
            b += ug1Var.size() + ms.f(ug1Var.size()) + ms.h(2);
        }
        int size = this.h.size() + b;
        this.m = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        z02 z02Var = new z02(1);
        z02Var.l = ol.h;
        return z02Var;
    }

    @Override // defpackage.j0
    public final et0 e() {
        z02 z02Var = new z02(1);
        z02Var.l = ol.h;
        z02Var.i(this);
        return z02Var;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        if ((this.i & 1) == 1) {
            msVar.m(1, this.j);
        }
        if ((this.i & 2) == 2) {
            ug1 ug1Var = this.k;
            msVar.x(2, 2);
            msVar.v(ug1Var.size());
            msVar.r(ug1Var);
        }
        msVar.r(this.h);
    }
}
