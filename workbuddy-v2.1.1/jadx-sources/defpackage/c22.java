package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c22 extends gt0 {
    public static final c22 r;
    public static final q61 s = new q61(16);
    public final ol i;
    public int j;
    public List k;
    public List l;
    public List m;
    public w22 n;
    public d32 o;
    public byte p;
    public int q;

    static {
        c22 c22Var = new c22();
        r = c22Var;
        List list = Collections.EMPTY_LIST;
        c22Var.k = list;
        c22Var.l = list;
        c22Var.m = list;
        c22Var.n = w22.n;
        c22Var.o = d32.l;
    }

    public c22() {
        this.p = (byte) -1;
        this.q = -1;
        this.i = ol.h;
    }

    public c22(b22 b22Var) {
        super(b22Var);
        this.p = (byte) -1;
        this.q = -1;
        this.i = b22Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public c22(ls lsVar, pg0 pg0Var) {
        this.p = (byte) -1;
        this.q = -1;
        List list = Collections.EMPTY_LIST;
        this.k = list;
        this.l = list;
        this.m = list;
        this.n = w22.n;
        this.o = d32.l;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        boolean z = false;
        char c = 0;
        while (true) {
            int i = 2;
            if (z) {
                break;
            }
            try {
                try {
                    int n = lsVar.n();
                    if (n != 0) {
                        if (n == 26) {
                            int i2 = (c == true ? 1 : 0) & 1;
                            c = c;
                            if (i2 != 1) {
                                this.k = new ArrayList();
                                c = (c == true ? 1 : 0) | 1;
                            }
                            this.k.add(lsVar.g(y12.G, pg0Var));
                        } else if (n == 34) {
                            int i3 = (c == true ? 1 : 0) & 2;
                            c = c;
                            if (i3 != 2) {
                                this.l = new ArrayList();
                                c = (c == true ? 1 : 0) | 2;
                            }
                            this.l.add(lsVar.g(g22.K, pg0Var));
                        } else if (n != 42) {
                            m12 m12Var = null;
                            e12 e12Var = null;
                            if (n == 242) {
                                if ((this.j & 1) == 1) {
                                    w22 w22Var = this.n;
                                    w22Var.getClass();
                                    e12Var = w22.i(w22Var);
                                }
                                w22 w22Var2 = (w22) lsVar.g(w22.o, pg0Var);
                                this.n = w22Var2;
                                if (e12Var != null) {
                                    e12Var.j(w22Var2);
                                    this.n = e12Var.g();
                                }
                                this.j |= 1;
                            } else if (n == 258) {
                                if ((this.j & 2) == 2) {
                                    d32 d32Var = this.o;
                                    d32Var.getClass();
                                    m12Var = new m12(i);
                                    m12Var.k = Collections.EMPTY_LIST;
                                    m12Var.m(d32Var);
                                }
                                d32 d32Var2 = (d32) lsVar.g(d32.m, pg0Var);
                                this.o = d32Var2;
                                if (m12Var != null) {
                                    m12Var.m(d32Var2);
                                    this.o = m12Var.i();
                                }
                                this.j |= 2;
                            } else if (!n(lsVar, j, pg0Var, n)) {
                            }
                        } else {
                            int i4 = (c == true ? 1 : 0) & 4;
                            c = c;
                            if (i4 != 4) {
                                this.m = new ArrayList();
                                c = (c == true ? 1 : 0) | 4;
                            }
                            this.m.add(lsVar.g(s22.x, pg0Var));
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if (((c == true ? 1 : 0) & 1) == 1) {
                        this.k = Collections.unmodifiableList(this.k);
                    }
                    if (((c == true ? 1 : 0) & 2) == 2) {
                        this.l = Collections.unmodifiableList(this.l);
                    }
                    if (((c == true ? 1 : 0) & 4) == 4) {
                        this.m = Collections.unmodifiableList(this.m);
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
        if (((c == true ? 1 : 0) & 1) == 1) {
            this.k = Collections.unmodifiableList(this.k);
        }
        if (((c == true ? 1 : 0) & 2) == 2) {
            this.l = Collections.unmodifiableList(this.l);
        }
        if (((c == true ? 1 : 0) & 4) == 4) {
            this.m = Collections.unmodifiableList(this.m);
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
        for (int i = 0; i < this.k.size(); i++) {
            if (!((y12) this.k.get(i)).b()) {
                this.p = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            if (!((g22) this.l.get(i2)).b()) {
                this.p = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            if (!((s22) this.m.get(i3)).b()) {
                this.p = (byte) 0;
                return false;
            }
        }
        if ((this.j & 1) == 1 && !this.n.b()) {
            this.p = (byte) 0;
            return false;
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
        int i = this.q;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.k.size(); i3++) {
            i2 += ms.d(3, (j0) this.k.get(i3));
        }
        for (int i4 = 0; i4 < this.l.size(); i4++) {
            i2 += ms.d(4, (j0) this.l.get(i4));
        }
        for (int i5 = 0; i5 < this.m.size(); i5++) {
            i2 += ms.d(5, (j0) this.m.get(i5));
        }
        if ((this.j & 1) == 1) {
            i2 += ms.d(30, this.n);
        }
        if ((this.j & 2) == 2) {
            i2 += ms.d(32, this.o);
        }
        int size = this.i.size() + j() + i2;
        this.q = size;
        return size;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return b22.h();
    }

    @Override // defpackage.j0
    public final et0 e() {
        b22 h = b22.h();
        h.i(this);
        return h;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        jp0 jp0Var = new jp0(this);
        for (int i = 0; i < this.k.size(); i++) {
            msVar.o(3, (j0) this.k.get(i));
        }
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            msVar.o(4, (j0) this.l.get(i2));
        }
        for (int i3 = 0; i3 < this.m.size(); i3++) {
            msVar.o(5, (j0) this.m.get(i3));
        }
        if ((this.j & 1) == 1) {
            msVar.o(30, this.n);
        }
        if ((this.j & 2) == 2) {
            msVar.o(32, this.o);
        }
        jp0Var.a1(WorkletsWebSocket.HTTP_OK, msVar);
        msVar.r(this.i);
    }
}
