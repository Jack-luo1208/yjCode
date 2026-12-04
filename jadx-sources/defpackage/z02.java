package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z02 extends et0 implements en1 {
    public final /* synthetic */ int i;
    public int j;
    public int k;
    public Object l;

    public /* synthetic */ z02(int i) {
        this.i = i;
    }

    @Override // defpackage.et0
    public final j0 c() {
        switch (this.i) {
            case 0:
                d12 f = f();
                if (f.b()) {
                    return f;
                }
                throw new qf();
            default:
                j12 g = g();
                if (g.b()) {
                    return g;
                }
                throw new qf();
        }
    }

    public final Object clone() {
        switch (this.i) {
            case 0:
                z02 z02Var = new z02(0);
                z02Var.l = c12.w;
                z02Var.h(f());
                return z02Var;
            default:
                z02 z02Var2 = new z02(1);
                z02Var2.l = ol.h;
                z02Var2.i(g());
                return z02Var2;
        }
    }

    @Override // defpackage.et0
    public final et0 d(ls lsVar, pg0 pg0Var) {
        j12 j12Var = null;
        d12 d12Var = null;
        try {
            try {
                switch (this.i) {
                    case 0:
                        try {
                            d12.o.getClass();
                            h(new d12(lsVar, pg0Var));
                            return this;
                        } catch (j21 e) {
                            d12 d12Var2 = (d12) e.h;
                            try {
                                throw e;
                            } catch (Throwable th) {
                                th = th;
                                d12Var = d12Var2;
                                if (d12Var != null) {
                                    h(d12Var);
                                }
                                throw th;
                            }
                        }
                    default:
                        try {
                            j12.o.getClass();
                            i(new j12(lsVar));
                            return this;
                        } catch (j21 e2) {
                            j12 j12Var2 = (j12) e2.h;
                            try {
                                throw e2;
                            } catch (Throwable th2) {
                                th = th2;
                                j12Var = j12Var2;
                                if (j12Var != null) {
                                    i(j12Var);
                                }
                                throw th;
                            }
                        }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // defpackage.et0
    public final /* bridge */ /* synthetic */ et0 e(jt0 jt0Var) {
        switch (this.i) {
            case 0:
                h((d12) jt0Var);
                break;
            default:
                i((j12) jt0Var);
                break;
        }
        return this;
    }

    public d12 f() {
        d12 d12Var = new d12(this);
        int i = this.j;
        int i2 = (i & 1) != 1 ? 0 : 1;
        d12Var.j = this.k;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        d12Var.k = (c12) this.l;
        d12Var.i = i2;
        return d12Var;
    }

    public j12 g() {
        j12 j12Var = new j12(this);
        int i = this.j;
        int i2 = (i & 1) != 1 ? 0 : 1;
        j12Var.j = this.k;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        j12Var.k = (ug1) this.l;
        j12Var.i = i2;
        return j12Var;
    }

    public void h(d12 d12Var) {
        c12 c12Var;
        if (d12Var == d12.n) {
            return;
        }
        int i = d12Var.i;
        if ((i & 1) == 1) {
            int i2 = d12Var.j;
            this.j = 1 | this.j;
            this.k = i2;
        }
        if ((i & 2) == 2) {
            c12 c12Var2 = d12Var.k;
            if ((this.j & 2) != 2 || (c12Var = (c12) this.l) == c12.w) {
                this.l = c12Var2;
            } else {
                a12 j = c12.j(c12Var);
                j.h(c12Var2);
                this.l = j.f();
            }
            this.j |= 2;
        }
        this.h = this.h.h(d12Var.h);
    }

    public void i(j12 j12Var) {
        if (j12Var == j12.n) {
            return;
        }
        int i = j12Var.i;
        if ((i & 1) == 1) {
            int i2 = j12Var.j;
            this.j = 1 | this.j;
            this.k = i2;
        }
        if ((i & 2) == 2) {
            ug1 ug1Var = j12Var.k;
            ug1Var.getClass();
            this.j = 2 | this.j;
            this.l = ug1Var;
        }
        this.h = this.h.h(j12Var.h);
    }
}
