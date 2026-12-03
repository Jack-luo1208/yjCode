package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r61 extends et0 implements en1 {
    public final /* synthetic */ int i;
    public int j;
    public int k;
    public int l;

    public /* synthetic */ r61(int i) {
        this.i = i;
    }

    @Override // defpackage.et0
    public final j0 c() {
        switch (this.i) {
            case 0:
                s61 f = f();
                f.b();
                return f;
            default:
                t61 g = g();
                g.b();
                return g;
        }
    }

    public final Object clone() {
        switch (this.i) {
            case 0:
                r61 r61Var = new r61(0);
                r61Var.h(f());
                return r61Var;
            default:
                r61 r61Var2 = new r61(1);
                r61Var2.i(g());
                return r61Var2;
        }
    }

    @Override // defpackage.et0
    public final et0 d(ls lsVar, pg0 pg0Var) {
        t61 t61Var = null;
        s61 s61Var = null;
        try {
            try {
                switch (this.i) {
                    case 0:
                        try {
                            s61.o.getClass();
                            h(new s61(lsVar));
                            return this;
                        } catch (j21 e) {
                            s61 s61Var2 = (s61) e.h;
                            try {
                                throw e;
                            } catch (Throwable th) {
                                th = th;
                                s61Var = s61Var2;
                                if (s61Var != null) {
                                    h(s61Var);
                                }
                                throw th;
                            }
                        }
                    default:
                        try {
                            t61.o.getClass();
                            i(new t61(lsVar));
                            return this;
                        } catch (j21 e2) {
                            t61 t61Var2 = (t61) e2.h;
                            try {
                                throw e2;
                            } catch (Throwable th2) {
                                th = th2;
                                t61Var = t61Var2;
                                if (t61Var != null) {
                                    i(t61Var);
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
                h((s61) jt0Var);
                break;
            default:
                i((t61) jt0Var);
                break;
        }
        return this;
    }

    public s61 f() {
        s61 s61Var = new s61(this);
        int i = this.j;
        int i2 = (i & 1) != 1 ? 0 : 1;
        s61Var.j = this.k;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        s61Var.k = this.l;
        s61Var.i = i2;
        return s61Var;
    }

    public t61 g() {
        t61 t61Var = new t61(this);
        int i = this.j;
        int i2 = (i & 1) != 1 ? 0 : 1;
        t61Var.j = this.k;
        if ((i & 2) == 2) {
            i2 |= 2;
        }
        t61Var.k = this.l;
        t61Var.i = i2;
        return t61Var;
    }

    public void h(s61 s61Var) {
        if (s61Var == s61.n) {
            return;
        }
        int i = s61Var.i;
        if ((i & 1) == 1) {
            int i2 = s61Var.j;
            this.j = 1 | this.j;
            this.k = i2;
        }
        if ((i & 2) == 2) {
            int i3 = s61Var.k;
            this.j = 2 | this.j;
            this.l = i3;
        }
        this.h = this.h.h(s61Var.h);
    }

    public void i(t61 t61Var) {
        if (t61Var == t61.n) {
            return;
        }
        int i = t61Var.i;
        if ((i & 1) == 1) {
            int i2 = t61Var.j;
            this.j = 1 | this.j;
            this.k = i2;
        }
        if ((i & 2) == 2) {
            int i3 = t61Var.k;
            this.j = 2 | this.j;
            this.l = i3;
        }
        this.h = this.h.h(t61Var.h);
    }
}
