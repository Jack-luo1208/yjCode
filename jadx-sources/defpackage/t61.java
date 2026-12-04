package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t61 extends jt0 {
    public static final t61 n;
    public static final q61 o = new q61(1);
    public final ol h;
    public int i;
    public int j;
    public int k;
    public byte l;
    public int m;

    static {
        t61 t61Var = new t61();
        n = t61Var;
        t61Var.j = 0;
        t61Var.k = 0;
    }

    public t61() {
        this.l = (byte) -1;
        this.m = -1;
        this.h = ol.h;
    }

    public t61(ls lsVar) {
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

    public t61(r61 r61Var) {
        this.l = (byte) -1;
        this.m = -1;
        this.h = r61Var.h;
    }

    public static r61 i(t61 t61Var) {
        r61 r61Var = new r61(1);
        r61Var.i(t61Var);
        return r61Var;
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
        return new r61(1);
    }

    @Override // defpackage.j0
    public final et0 e() {
        return i(this);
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
