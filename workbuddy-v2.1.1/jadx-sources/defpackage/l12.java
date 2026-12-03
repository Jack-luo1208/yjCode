package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l12 extends gt0 {
    public static final l12 r;
    public static final q61 s = new q61(10);
    public final ol i;
    public int j;
    public int k;
    public List l;
    public List m;
    public List n;
    public List o;
    public byte p;
    public int q;

    static {
        l12 l12Var = new l12();
        r = l12Var;
        l12Var.k = 6;
        List list = Collections.EMPTY_LIST;
        l12Var.l = list;
        l12Var.m = list;
        l12Var.n = list;
        l12Var.o = list;
    }

    public l12() {
        this.p = (byte) -1;
        this.q = -1;
        this.i = ol.h;
    }

    public l12(k12 k12Var) {
        super(k12Var);
        this.p = (byte) -1;
        this.q = -1;
        this.i = k12Var.h;
    }

    public l12(ls lsVar, pg0 pg0Var) {
        this.p = (byte) -1;
        this.q = -1;
        this.k = 6;
        List list = Collections.EMPTY_LIST;
        this.l = list;
        this.m = list;
        this.n = list;
        this.o = list;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        boolean z = false;
        int i = 0;
        while (!z) {
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.j |= 1;
                            this.k = lsVar.k();
                        } else if (n == 18) {
                            if ((i & 2) != 2) {
                                this.l = new ArrayList();
                                i |= 2;
                            }
                            this.l.add(lsVar.g(y22.v, pg0Var));
                        } else if (n == 26) {
                            if ((i & 16) != 16) {
                                this.o = new ArrayList();
                                i |= 16;
                            }
                            this.o.add(lsVar.g(f12.o, pg0Var));
                        } else if (n == 248) {
                            if ((i & 4) != 4) {
                                this.m = new ArrayList();
                                i |= 4;
                            }
                            this.m.add(Integer.valueOf(lsVar.k()));
                        } else if (n == 250) {
                            int d = lsVar.d(lsVar.k());
                            if ((i & 4) != 4 && lsVar.b() > 0) {
                                this.m = new ArrayList();
                                i |= 4;
                            }
                            while (lsVar.b() > 0) {
                                this.m.add(Integer.valueOf(lsVar.k()));
                            }
                            lsVar.c(d);
                        } else if (n == 258) {
                            if ((i & 8) != 8) {
                                this.n = new ArrayList();
                                i |= 8;
                            }
                            this.n.add(lsVar.g(j12.o, pg0Var));
                        } else if (!n(lsVar, j, pg0Var, n)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 2) == 2) {
                        this.l = Collections.unmodifiableList(this.l);
                    }
                    if ((i & 16) == 16) {
                        this.o = Collections.unmodifiableList(this.o);
                    }
                    if ((i & 4) == 4) {
                        this.m = Collections.unmodifiableList(this.m);
                    }
                    if ((i & 8) == 8) {
                        this.n = Collections.unmodifiableList(this.n);
                    }
                    try {
                        j.k();
                    } catch (IOException unused) {
                    } catch (Throwable th2) {
                        this.i = mlVar.m();
                        throw th2;
                    }
                    this.i = mlVar.m();
                    m();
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
        if ((i & 2) == 2) {
            this.l = Collections.unmodifiableList(this.l);
        }
        if ((i & 16) == 16) {
            this.o = Collections.unmodifiableList(this.o);
        }
        if ((i & 4) == 4) {
            this.m = Collections.unmodifiableList(this.m);
        }
        if ((i & 8) == 8) {
            this.n = Collections.unmodifiableList(this.n);
        }
        try {
            j.k();
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.i = mlVar.m();
            throw th3;
        }
        this.i = mlVar.m();
        m();
    }

    @Override // defpackage.en1
    public final j0 a() {
        return r;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.p;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        for (int i = 0; i < this.l.size(); i++) {
            if (!((y22) this.l.get(i)).b()) {
                this.p = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            if (!((j12) this.n.get(i2)).b()) {
                this.p = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.o.size(); i3++) {
            if (!((f12) this.o.get(i3)).b()) {
                this.p = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.p = (byte) 1;
            return true;
        }
        this.p = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        List list;
        int i = this.q;
        if (i != -1) {
            return i;
        }
        int b = (this.j & 1) == 1 ? ms.b(1, this.k) : 0;
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            b += ms.d(2, (j0) this.l.get(i2));
        }
        for (int i3 = 0; i3 < this.o.size(); i3++) {
            b += ms.d(3, (j0) this.o.get(i3));
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int size = this.m.size();
            list = this.m;
            if (i4 >= size) {
                break;
            }
            i5 += ms.c(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int size2 = (list.size() * 2) + b + i5;
        for (int i6 = 0; i6 < this.n.size(); i6++) {
            size2 += ms.d(32, (j0) this.n.get(i6));
        }
        int size3 = this.i.size() + j() + size2;
        this.q = size3;
        return size3;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return k12.h();
    }

    @Override // defpackage.j0
    public final et0 e() {
        k12 h = k12.h();
        h.i(this);
        return h;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        jp0 jp0Var = new jp0(this);
        if ((this.j & 1) == 1) {
            msVar.m(1, this.k);
        }
        for (int i = 0; i < this.l.size(); i++) {
            msVar.o(2, (j0) this.l.get(i));
        }
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            msVar.o(3, (j0) this.o.get(i2));
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            msVar.m(31, ((Integer) this.m.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.n.size(); i4++) {
            msVar.o(32, (j0) this.n.get(i4));
        }
        jp0Var.a1(19000, msVar);
        msVar.r(this.i);
    }
}
