package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l22 extends jt0 {
    public static final l22 l;
    public static final q61 m = new q61(21);
    public final ol h;
    public ve1 i;
    public byte j;
    public int k;

    static {
        l22 l22Var = new l22();
        l = l22Var;
        l22Var.i = ue1.i;
    }

    public l22() {
        this.j = (byte) -1;
        this.k = -1;
        this.h = ol.h;
    }

    public l22(ls lsVar) {
        this.j = (byte) -1;
        this.k = -1;
        this.i = ue1.i;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        if (n == 10) {
                            ug1 e = lsVar.e();
                            if (!z2) {
                                this.i = new ue1();
                                z2 = true;
                            }
                            this.i.g(e);
                        } else if (!lsVar.q(n, j)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (z2) {
                        this.i = this.i.f();
                    }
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
            } catch (j21 e2) {
                e2.h = this;
                throw e2;
            } catch (IOException e3) {
                j21 j21Var = new j21(e3.getMessage());
                j21Var.h = this;
                throw j21Var;
            }
        }
        if (z2) {
            this.i = this.i.f();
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

    public l22(m12 m12Var) {
        this.j = (byte) -1;
        this.k = -1;
        this.h = m12Var.h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        if (this.j == 1) {
            return true;
        }
        this.j = (byte) 1;
        return true;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.k;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.i.size();
            ve1 ve1Var = this.i;
            if (i2 >= size) {
                int size2 = this.h.size() + ve1Var.size() + i3;
                this.k = size2;
                return size2;
            }
            ol d = ve1Var.d(i2);
            i3 += d.size() + ms.f(d.size());
            i2++;
        }
    }

    @Override // defpackage.j0
    public final et0 d() {
        m12 m12Var = new m12(3);
        m12Var.k = ue1.i;
        return m12Var;
    }

    @Override // defpackage.j0
    public final et0 e() {
        m12 m12Var = new m12(3);
        m12Var.k = ue1.i;
        m12Var.l(this);
        return m12Var;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        for (int i = 0; i < this.i.size(); i++) {
            ol d = this.i.d(i);
            msVar.x(1, 2);
            msVar.v(d.size());
            msVar.r(d);
        }
        msVar.r(this.h);
    }
}
