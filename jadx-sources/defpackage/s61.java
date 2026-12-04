package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s61 extends jt0 {
    public static final s61 n;
    public static final q61 o = new q61(0);
    public final ol h;
    public int i;
    public int j;
    public int k;
    public byte l;
    public int m;

    static {
        s61 s61Var = new s61();
        n = s61Var;
        s61Var.j = 0;
        s61Var.k = 0;
    }

    public s61() {
        this.l = (byte) -1;
        this.m = -1;
        this.h = ol.h;
    }

    public s61(ls lsVar) {
        this.l = (byte) -1;
        this.m = -1;
        boolean z = false;
        this.j = 0;
        this.k = 0;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        while (!z) {
            try {
                try {
                    int n2 = lsVar.n();
                    if (n2 != 0) {
                        if (n2 == 8) {
                            this.i |= 1;
                            this.j = lsVar.k();
                        } else if (n2 == 16) {
                            this.i |= 2;
                            this.k = lsVar.k();
                        } else if (!lsVar.q(n2, j)) {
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

    public s61(r61 r61Var) {
        this.l = (byte) -1;
        this.m = -1;
        this.h = r61Var.h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        if (this.l == 1) {
            return true;
        }
        this.l = (byte) 1;
        return true;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.m;
        if (i != -1) {
            return i;
        }
        int b = (this.i & 1) == 1 ? ms.b(1, this.j) : 0;
        if ((this.i & 2) == 2) {
            b += ms.b(2, this.k);
        }
        int size = this.h.size() + b;
        this.m = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return new r61(0);
    }

    @Override // defpackage.j0
    public final et0 e() {
        r61 r61Var = new r61(0);
        r61Var.h(this);
        return r61Var;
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
        msVar.r(this.h);
    }
}
