package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w12 extends jt0 {
    public static final w12 s;
    public static final q61 t = new q61(14);
    public final ol h;
    public int i;
    public int j;
    public int k;
    public v12 l;
    public q22 m;
    public int n;
    public List o;
    public List p;
    public byte q;
    public int r;

    static {
        w12 w12Var = new w12();
        s = w12Var;
        w12Var.j = 0;
        w12Var.k = 0;
        w12Var.l = v12.TRUE;
        w12Var.m = q22.A;
        w12Var.n = 0;
        List list = Collections.EMPTY_LIST;
        w12Var.o = list;
        w12Var.p = list;
    }

    public w12() {
        this.q = (byte) -1;
        this.r = -1;
        this.h = ol.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public w12(ls lsVar, pg0 pg0Var) {
        v12 v12Var;
        this.q = (byte) -1;
        this.r = -1;
        boolean z = false;
        this.j = 0;
        this.k = 0;
        v12 v12Var2 = v12.TRUE;
        this.l = v12Var2;
        this.m = q22.A;
        this.n = 0;
        List list = Collections.EMPTY_LIST;
        this.o = list;
        this.p = list;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        char c = 0;
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.i |= 1;
                            this.j = lsVar.k();
                        } else if (n != 16) {
                            p22 p22Var = null;
                            v12 v12Var3 = null;
                            if (n == 24) {
                                int k = lsVar.k();
                                if (k != 0) {
                                    if (k == 1) {
                                        v12Var3 = v12.FALSE;
                                    } else if (k == 2) {
                                        v12Var3 = v12.NULL;
                                    }
                                    v12Var = v12Var3;
                                } else {
                                    v12Var = v12Var2;
                                }
                                if (v12Var == null) {
                                    j.v(n);
                                    j.v(k);
                                } else {
                                    this.i |= 4;
                                    this.l = v12Var;
                                }
                            } else if (n == 34) {
                                if ((this.i & 8) == 8) {
                                    q22 q22Var = this.m;
                                    q22Var.getClass();
                                    p22Var = q22.r(q22Var);
                                }
                                p22 p22Var2 = p22Var;
                                q22 q22Var2 = (q22) lsVar.g(q22.B, pg0Var);
                                this.m = q22Var2;
                                if (p22Var2 != null) {
                                    p22Var2.i(q22Var2);
                                    this.m = p22Var2.g();
                                }
                                this.i |= 8;
                            } else if (n != 40) {
                                q61 q61Var = t;
                                if (n == 50) {
                                    int i = (c == true ? 1 : 0) & 32;
                                    c = c;
                                    if (i != 32) {
                                        this.o = new ArrayList();
                                        c = (c == true ? 1 : 0) | ' ';
                                    }
                                    this.o.add(lsVar.g(q61Var, pg0Var));
                                } else if (n == 58) {
                                    int i2 = (c == true ? 1 : 0) & 64;
                                    c = c;
                                    if (i2 != 64) {
                                        this.p = new ArrayList();
                                        c = (c == true ? 1 : 0) | '@';
                                    }
                                    this.p.add(lsVar.g(q61Var, pg0Var));
                                } else if (!lsVar.q(n, j)) {
                                }
                            } else {
                                this.i |= 16;
                                this.n = lsVar.k();
                            }
                        } else {
                            this.i |= 2;
                            this.k = lsVar.k();
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (((c == true ? 1 : 0) & 32) == 32) {
                        this.o = Collections.unmodifiableList(this.o);
                    }
                    if (((c == true ? 1 : 0) & 64) == 64) {
                        this.p = Collections.unmodifiableList(this.p);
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
            } catch (j21 e) {
                e.h = this;
                throw e;
            } catch (IOException e2) {
                j21 j21Var = new j21(e2.getMessage());
                j21Var.h = this;
                throw j21Var;
            }
        }
        if (((c == true ? 1 : 0) & 32) == 32) {
            this.o = Collections.unmodifiableList(this.o);
        }
        if (((c == true ? 1 : 0) & 64) == 64) {
            this.p = Collections.unmodifiableList(this.p);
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

    public w12(u12 u12Var) {
        this.q = (byte) -1;
        this.r = -1;
        this.h = u12Var.h;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.q;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.i & 8) == 8 && !this.m.b()) {
            this.q = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.o.size(); i++) {
            if (!((w12) this.o.get(i)).b()) {
                this.q = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.p.size(); i2++) {
            if (!((w12) this.p.get(i2)).b()) {
                this.q = (byte) 0;
                return false;
            }
        }
        this.q = (byte) 1;
        return true;
    }

    @Override // defpackage.j0
    public final int c() {
        int i = this.r;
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
            b += ms.d(4, this.m);
        }
        if ((this.i & 16) == 16) {
            b += ms.b(5, this.n);
        }
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            b += ms.d(6, (j0) this.o.get(i2));
        }
        for (int i3 = 0; i3 < this.p.size(); i3++) {
            b += ms.d(7, (j0) this.p.get(i3));
        }
        int size = this.h.size() + b;
        this.r = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return u12.g();
    }

    @Override // defpackage.j0
    public final et0 e() {
        u12 g = u12.g();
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
            msVar.o(4, this.m);
        }
        if ((this.i & 16) == 16) {
            msVar.m(5, this.n);
        }
        for (int i = 0; i < this.o.size(); i++) {
            msVar.o(6, (j0) this.o.get(i));
        }
        for (int i2 = 0; i2 < this.p.size(); i2++) {
            msVar.o(7, (j0) this.p.get(i2));
        }
        msVar.r(this.h);
    }
}
