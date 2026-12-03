package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e12 extends et0 implements en1 {
    public final /* synthetic */ int i;
    public int j;
    public List k;
    public int l;

    public /* synthetic */ e12(int i) {
        this.i = i;
    }

    public static e12 h() {
        e12 e12Var = new e12(1);
        e12Var.k = Collections.EMPTY_LIST;
        e12Var.l = -1;
        return e12Var;
    }

    @Override // defpackage.et0
    public final j0 c() {
        switch (this.i) {
            case 0:
                f12 f = f();
                if (f.b()) {
                    return f;
                }
                throw new qf();
            default:
                w22 g = g();
                if (g.b()) {
                    return g;
                }
                throw new qf();
        }
    }

    public final Object clone() {
        switch (this.i) {
            case 0:
                e12 e12Var = new e12(0);
                e12Var.k = Collections.EMPTY_LIST;
                e12Var.i(f());
                return e12Var;
            default:
                e12 h = h();
                h.j(g());
                return h;
        }
    }

    @Override // defpackage.et0
    public final et0 d(ls lsVar, pg0 pg0Var) {
        w22 w22Var = null;
        f12 f12Var = null;
        try {
            try {
                switch (this.i) {
                    case 0:
                        try {
                            i((f12) f12.o.b(lsVar, pg0Var));
                            return this;
                        } catch (j21 e) {
                            f12 f12Var2 = (f12) e.h;
                            try {
                                throw e;
                            } catch (Throwable th) {
                                th = th;
                                f12Var = f12Var2;
                                if (f12Var != null) {
                                    i(f12Var);
                                }
                                throw th;
                            }
                        }
                    default:
                        try {
                            w22.o.getClass();
                            j(new w22(lsVar, pg0Var));
                            return this;
                        } catch (j21 e2) {
                            w22 w22Var2 = (w22) e2.h;
                            try {
                                throw e2;
                            } catch (Throwable th2) {
                                th = th2;
                                w22Var = w22Var2;
                                if (w22Var != null) {
                                    j(w22Var);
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
                i((f12) jt0Var);
                break;
            default:
                j((w22) jt0Var);
                break;
        }
        return this;
    }

    public f12 f() {
        f12 f12Var = new f12(this);
        int i = this.j;
        int i2 = (i & 1) != 1 ? 0 : 1;
        f12Var.j = this.l;
        if ((i & 2) == 2) {
            this.k = Collections.unmodifiableList(this.k);
            this.j &= -3;
        }
        f12Var.k = this.k;
        f12Var.i = i2;
        return f12Var;
    }

    public w22 g() {
        w22 w22Var = new w22(this);
        int i = this.j;
        if ((i & 1) == 1) {
            this.k = Collections.unmodifiableList(this.k);
            this.j &= -2;
        }
        w22Var.j = this.k;
        int i2 = (i & 2) != 2 ? 0 : 1;
        w22Var.k = this.l;
        w22Var.i = i2;
        return w22Var;
    }

    public void i(f12 f12Var) {
        if (f12Var == f12.n) {
            return;
        }
        if ((f12Var.i & 1) == 1) {
            int i = f12Var.j;
            this.j = 1 | this.j;
            this.l = i;
        }
        if (!f12Var.k.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = f12Var.k;
                this.j &= -3;
            } else {
                if ((this.j & 2) != 2) {
                    this.k = new ArrayList(this.k);
                    this.j |= 2;
                }
                this.k.addAll(f12Var.k);
            }
        }
        this.h = this.h.h(f12Var.h);
    }

    public void j(w22 w22Var) {
        if (w22Var == w22.n) {
            return;
        }
        if (!w22Var.j.isEmpty()) {
            if (this.k.isEmpty()) {
                this.k = w22Var.j;
                this.j &= -2;
            } else {
                if ((this.j & 1) != 1) {
                    this.k = new ArrayList(this.k);
                    this.j |= 1;
                }
                this.k.addAll(w22Var.j);
            }
        }
        if ((w22Var.i & 1) == 1) {
            int i = w22Var.k;
            this.j |= 2;
            this.l = i;
        }
        this.h = this.h.h(w22Var.h);
    }
}
