package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v22 extends gt0 {
    public static final v22 t;
    public static final q61 u = new q61(25);
    public final ol i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public u22 n;
    public List o;
    public List p;
    public int q;
    public byte r;
    public int s;

    static {
        v22 v22Var = new v22();
        t = v22Var;
        v22Var.k = 0;
        v22Var.l = 0;
        v22Var.m = false;
        v22Var.n = u22.INV;
        List list = Collections.EMPTY_LIST;
        v22Var.o = list;
        v22Var.p = list;
    }

    public v22() {
        this.q = -1;
        this.r = (byte) -1;
        this.s = -1;
        this.i = ol.h;
    }

    public v22(ls lsVar, pg0 pg0Var) {
        this.q = -1;
        this.r = (byte) -1;
        this.s = -1;
        this.k = 0;
        this.l = 0;
        this.m = false;
        u22 u22Var = u22.INV;
        this.n = u22Var;
        List list = Collections.EMPTY_LIST;
        this.o = list;
        this.p = list;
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
                        } else if (n == 16) {
                            this.j |= 2;
                            this.l = lsVar.k();
                        } else if (n == 24) {
                            this.j |= 4;
                            this.m = lsVar.l() != 0;
                        } else if (n == 32) {
                            int k = lsVar.k();
                            u22 u22Var2 = k != 0 ? k != 1 ? k != 2 ? null : u22Var : u22.OUT : u22.IN;
                            if (u22Var2 == null) {
                                j.v(n);
                                j.v(k);
                            } else {
                                this.j |= 8;
                                this.n = u22Var2;
                            }
                        } else if (n == 42) {
                            if ((i & 16) != 16) {
                                this.o = new ArrayList();
                                i |= 16;
                            }
                            this.o.add(lsVar.g(q22.B, pg0Var));
                        } else if (n == 48) {
                            if ((i & 32) != 32) {
                                this.p = new ArrayList();
                                i |= 32;
                            }
                            this.p.add(Integer.valueOf(lsVar.k()));
                        } else if (n == 50) {
                            int d = lsVar.d(lsVar.k());
                            if ((i & 32) != 32 && lsVar.b() > 0) {
                                this.p = new ArrayList();
                                i |= 32;
                            }
                            while (lsVar.b() > 0) {
                                this.p.add(Integer.valueOf(lsVar.k()));
                            }
                            lsVar.c(d);
                        } else if (!n(lsVar, j, pg0Var, n)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 16) == 16) {
                        this.o = Collections.unmodifiableList(this.o);
                    }
                    if ((i & 32) == 32) {
                        this.p = Collections.unmodifiableList(this.p);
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
        if ((i & 16) == 16) {
            this.o = Collections.unmodifiableList(this.o);
        }
        if ((i & 32) == 32) {
            this.p = Collections.unmodifiableList(this.p);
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

    public v22(t22 t22Var) {
        super(t22Var);
        this.q = -1;
        this.r = (byte) -1;
        this.s = -1;
        this.i = t22Var.h;
    }

    @Override // defpackage.en1
    public final j0 a() {
        return t;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.r;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.j;
        if ((i & 1) != 1) {
            this.r = (byte) 0;
            return false;
        }
        if ((i & 2) != 2) {
            this.r = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            if (!((q22) this.o.get(i2)).b()) {
                this.r = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.r = (byte) 1;
            return true;
        }
        this.r = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        List list;
        int i = this.s;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        int b = (this.j & 1) == 1 ? ms.b(1, this.k) : 0;
        if ((this.j & 2) == 2) {
            b += ms.b(2, this.l);
        }
        if ((this.j & 4) == 4) {
            b += ms.h(3) + 1;
        }
        if ((this.j & 8) == 8) {
            b += ms.a(4, this.n.h);
        }
        for (int i3 = 0; i3 < this.o.size(); i3++) {
            b += ms.d(5, (j0) this.o.get(i3));
        }
        int i4 = 0;
        while (true) {
            int size = this.p.size();
            list = this.p;
            if (i2 >= size) {
                break;
            }
            i4 += ms.c(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int i5 = b + i4;
        if (!list.isEmpty()) {
            i5 = i5 + 1 + ms.c(i4);
        }
        this.q = i4;
        int size2 = this.i.size() + j() + i5;
        this.s = size2;
        return size2;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return t22.h();
    }

    @Override // defpackage.j0
    public final et0 e() {
        t22 h = t22.h();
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
        if ((this.j & 2) == 2) {
            msVar.m(2, this.l);
        }
        if ((this.j & 4) == 4) {
            boolean z = this.m;
            msVar.x(3, 0);
            msVar.q(z ? 1 : 0);
        }
        if ((this.j & 8) == 8) {
            msVar.l(4, this.n.h);
        }
        for (int i = 0; i < this.o.size(); i++) {
            msVar.o(5, (j0) this.o.get(i));
        }
        if (this.p.size() > 0) {
            msVar.v(50);
            msVar.v(this.q);
        }
        for (int i2 = 0; i2 < this.p.size(); i2++) {
            msVar.n(((Integer) this.p.get(i2)).intValue());
        }
        jp0Var.a1(WorkletsWebSocket.CLOSE_NORMAL, msVar);
        msVar.r(this.i);
    }
}
