package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r12 extends jt0 {
    public static final r12 p;
    public static final q61 q = new q61(12);
    public final ol h;
    public int i;
    public p12 j;
    public List k;
    public w12 l;
    public q12 m;
    public byte n;
    public int o;

    static {
        r12 r12Var = new r12();
        p = r12Var;
        r12Var.j = p12.RETURNS_CONSTANT;
        r12Var.k = Collections.EMPTY_LIST;
        r12Var.l = w12.s;
        r12Var.m = q12.AT_MOST_ONCE;
    }

    public r12() {
        this.n = (byte) -1;
        this.o = -1;
        this.h = ol.h;
    }

    public r12(ls lsVar, pg0 pg0Var) {
        this.n = (byte) -1;
        this.o = -1;
        p12 p12Var = p12.RETURNS_CONSTANT;
        this.j = p12Var;
        this.k = Collections.EMPTY_LIST;
        this.l = w12.s;
        q12 q12Var = q12.AT_MOST_ONCE;
        this.m = q12Var;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        boolean z = false;
        char c = 0;
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        q12 q12Var2 = null;
                        p12 p12Var2 = null;
                        u12 u12Var = null;
                        if (n == 8) {
                            int k = lsVar.k();
                            if (k == 0) {
                                p12Var2 = p12Var;
                            } else if (k == 1) {
                                p12Var2 = p12.CALLS;
                            } else if (k == 2) {
                                p12Var2 = p12.RETURNS_NOT_NULL;
                            }
                            if (p12Var2 == null) {
                                j.v(n);
                                j.v(k);
                            } else {
                                this.i |= 1;
                                this.j = p12Var2;
                            }
                        } else if (n == 18) {
                            int i = (c == true ? 1 : 0) & 2;
                            c = c;
                            if (i != 2) {
                                this.k = new ArrayList();
                                c = 2;
                            }
                            this.k.add(lsVar.g(w12.t, pg0Var));
                        } else if (n == 26) {
                            if ((this.i & 2) == 2) {
                                w12 w12Var = this.l;
                                w12Var.getClass();
                                u12Var = u12.g();
                                u12Var.h(w12Var);
                            }
                            w12 w12Var2 = (w12) lsVar.g(w12.t, pg0Var);
                            this.l = w12Var2;
                            if (u12Var != null) {
                                u12Var.h(w12Var2);
                                this.l = u12Var.f();
                            }
                            this.i |= 2;
                        } else if (n == 32) {
                            int k2 = lsVar.k();
                            if (k2 == 0) {
                                q12Var2 = q12Var;
                            } else if (k2 == 1) {
                                q12Var2 = q12.EXACTLY_ONCE;
                            } else if (k2 == 2) {
                                q12Var2 = q12.AT_LEAST_ONCE;
                            }
                            if (q12Var2 == null) {
                                j.v(n);
                                j.v(k2);
                            } else {
                                this.i |= 4;
                                this.m = q12Var2;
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
                if (((c == true ? 1 : 0) & 2) == 2) {
                    this.k = Collections.unmodifiableList(this.k);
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
        }
        if (((c == true ? 1 : 0) & 2) == 2) {
            this.k = Collections.unmodifiableList(this.k);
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

    public r12(o12 o12Var) {
        this.n = (byte) -1;
        this.o = -1;
        this.h = o12Var.h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.n;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.k.size(); i++) {
            if (!((w12) this.k.get(i)).b()) {
                this.n = (byte) 0;
                return false;
            }
        }
        if ((this.i & 2) != 2 || this.l.b()) {
            this.n = (byte) 1;
            return true;
        }
        this.n = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.o;
        if (i != -1) {
            return i;
        }
        int a = (this.i & 1) == 1 ? ms.a(1, this.j.h) : 0;
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            a += ms.d(2, (j0) this.k.get(i2));
        }
        if ((this.i & 2) == 2) {
            a += ms.d(3, this.l);
        }
        if ((this.i & 4) == 4) {
            a += ms.a(4, this.m.h);
        }
        int size = this.h.size() + a;
        this.o = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return o12.g();
    }

    @Override // defpackage.j0
    public final et0 e() {
        o12 g = o12.g();
        g.h(this);
        return g;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        if ((this.i & 1) == 1) {
            msVar.l(1, this.j.h);
        }
        for (int i = 0; i < this.k.size(); i++) {
            msVar.o(2, (j0) this.k.get(i));
        }
        if ((this.i & 2) == 2) {
            msVar.o(3, this.l);
        }
        if ((this.i & 4) == 4) {
            msVar.l(4, this.m.h);
        }
        msVar.r(this.h);
    }
}
