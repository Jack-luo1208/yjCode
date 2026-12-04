package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s22 extends gt0 {
    public static final s22 w;
    public static final q61 x = new q61(24);
    public final ol i;
    public int j;
    public int k;
    public int l;
    public List m;
    public q22 n;
    public int o;
    public q22 p;
    public int q;
    public List r;
    public List s;
    public List t;
    public byte u;
    public int v;

    static {
        s22 s22Var = new s22();
        w = s22Var;
        s22Var.k = 6;
        s22Var.l = 0;
        List list = Collections.EMPTY_LIST;
        s22Var.m = list;
        q22 q22Var = q22.A;
        s22Var.n = q22Var;
        s22Var.o = 0;
        s22Var.p = q22Var;
        s22Var.q = 0;
        s22Var.r = list;
        s22Var.s = list;
        s22Var.t = list;
    }

    public s22() {
        this.u = (byte) -1;
        this.v = -1;
        this.i = ol.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public s22(ls lsVar, pg0 pg0Var) {
        this.u = (byte) -1;
        this.v = -1;
        this.k = 6;
        boolean z = false;
        this.l = 0;
        List list = Collections.EMPTY_LIST;
        this.m = list;
        q22 q22Var = q22.A;
        this.n = q22Var;
        this.o = 0;
        this.p = q22Var;
        this.q = 0;
        this.r = list;
        this.s = list;
        this.t = list;
        ml mlVar = new ml();
        ms j = ms.j(mlVar, 1);
        int i = 0;
        while (true) {
            ?? r5 = 128;
            if (z) {
                if ((i & 4) == 4) {
                    this.m = Collections.unmodifiableList(this.m);
                }
                if ((i & 128) == 128) {
                    this.r = Collections.unmodifiableList(this.r);
                }
                if ((i & 256) == 256) {
                    this.s = Collections.unmodifiableList(this.s);
                }
                if ((i & 512) == 512) {
                    this.t = Collections.unmodifiableList(this.t);
                }
                try {
                    j.k();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.i = mlVar.m();
                    throw th;
                }
                this.i = mlVar.m();
                m();
                return;
            }
            try {
                try {
                    int n = lsVar.n();
                    p22 p22Var = null;
                    switch (n) {
                        case 0:
                            z = true;
                        case 8:
                            this.j |= 1;
                            this.k = lsVar.k();
                        case 16:
                            this.j |= 2;
                            this.l = lsVar.k();
                        case 26:
                            if ((i & 4) != 4) {
                                this.m = new ArrayList();
                                i |= 4;
                            }
                            this.m.add(lsVar.g(v22.u, pg0Var));
                        case 34:
                            if ((this.j & 4) == 4) {
                                q22 q22Var2 = this.n;
                                q22Var2.getClass();
                                p22Var = q22.r(q22Var2);
                            }
                            q22 q22Var3 = (q22) lsVar.g(q22.B, pg0Var);
                            this.n = q22Var3;
                            if (p22Var != null) {
                                p22Var.i(q22Var3);
                                this.n = p22Var.g();
                            }
                            this.j |= 4;
                        case 40:
                            this.j |= 8;
                            this.o = lsVar.k();
                        case 50:
                            if ((this.j & 16) == 16) {
                                q22 q22Var4 = this.p;
                                q22Var4.getClass();
                                p22Var = q22.r(q22Var4);
                            }
                            q22 q22Var5 = (q22) lsVar.g(q22.B, pg0Var);
                            this.p = q22Var5;
                            if (p22Var != null) {
                                p22Var.i(q22Var5);
                                this.p = p22Var.g();
                            }
                            this.j |= 16;
                        case 56:
                            this.j |= 32;
                            this.q = lsVar.k();
                        case 66:
                            if ((i & 128) != 128) {
                                this.r = new ArrayList();
                                i |= 128;
                            }
                            this.r.add(lsVar.g(f12.o, pg0Var));
                        case 248:
                            if ((i & 256) != 256) {
                                this.s = new ArrayList();
                                i |= 256;
                            }
                            this.s.add(Integer.valueOf(lsVar.k()));
                        case 250:
                            int d = lsVar.d(lsVar.k());
                            if ((i & 256) != 256 && lsVar.b() > 0) {
                                this.s = new ArrayList();
                                i |= 256;
                            }
                            while (lsVar.b() > 0) {
                                this.s.add(Integer.valueOf(lsVar.k()));
                            }
                            lsVar.c(d);
                            break;
                        case 258:
                            if ((i & 512) != 512) {
                                this.t = new ArrayList();
                                i |= 512;
                            }
                            this.t.add(lsVar.g(j12.o, pg0Var));
                        default:
                            r5 = n(lsVar, j, pg0Var, n);
                            if (r5 == 0) {
                                z = true;
                            }
                    }
                } catch (j21 e) {
                    e.h = this;
                    throw e;
                } catch (IOException e2) {
                    j21 j21Var = new j21(e2.getMessage());
                    j21Var.h = this;
                    throw j21Var;
                }
            } catch (Throwable th2) {
                if ((i & 4) == 4) {
                    this.m = Collections.unmodifiableList(this.m);
                }
                if ((i & 128) == r5) {
                    this.r = Collections.unmodifiableList(this.r);
                }
                if ((i & 256) == 256) {
                    this.s = Collections.unmodifiableList(this.s);
                }
                if ((i & 512) == 512) {
                    this.t = Collections.unmodifiableList(this.t);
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
                throw th2;
            }
        }
    }

    public s22(r22 r22Var) {
        super(r22Var);
        this.u = (byte) -1;
        this.v = -1;
        this.i = r22Var.h;
    }

    @Override // defpackage.en1
    public final j0 a() {
        return w;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.u;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.j & 2) != 2) {
            this.u = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.m.size(); i++) {
            if (!((v22) this.m.get(i)).b()) {
                this.u = (byte) 0;
                return false;
            }
        }
        if ((this.j & 4) == 4 && !this.n.b()) {
            this.u = (byte) 0;
            return false;
        }
        if ((this.j & 16) == 16 && !this.p.b()) {
            this.u = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            if (!((f12) this.r.get(i2)).b()) {
                this.u = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.t.size(); i3++) {
            if (!((j12) this.t.get(i3)).b()) {
                this.u = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.u = (byte) 1;
            return true;
        }
        this.u = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        List list;
        int i = this.v;
        if (i != -1) {
            return i;
        }
        int b = (this.j & 1) == 1 ? ms.b(1, this.k) : 0;
        if ((this.j & 2) == 2) {
            b += ms.b(2, this.l);
        }
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            b += ms.d(3, (j0) this.m.get(i2));
        }
        if ((this.j & 4) == 4) {
            b += ms.d(4, this.n);
        }
        if ((this.j & 8) == 8) {
            b += ms.b(5, this.o);
        }
        if ((this.j & 16) == 16) {
            b += ms.d(6, this.p);
        }
        if ((this.j & 32) == 32) {
            b += ms.b(7, this.q);
        }
        for (int i3 = 0; i3 < this.r.size(); i3++) {
            b += ms.d(8, (j0) this.r.get(i3));
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int size = this.s.size();
            list = this.s;
            if (i4 >= size) {
                break;
            }
            i5 += ms.c(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int size2 = (list.size() * 2) + b + i5;
        for (int i6 = 0; i6 < this.t.size(); i6++) {
            size2 += ms.d(32, (j0) this.t.get(i6));
        }
        int size3 = this.i.size() + j() + size2;
        this.v = size3;
        return size3;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return r22.h();
    }

    @Override // defpackage.j0
    public final et0 e() {
        r22 h = r22.h();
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
        for (int i = 0; i < this.m.size(); i++) {
            msVar.o(3, (j0) this.m.get(i));
        }
        if ((this.j & 4) == 4) {
            msVar.o(4, this.n);
        }
        if ((this.j & 8) == 8) {
            msVar.m(5, this.o);
        }
        if ((this.j & 16) == 16) {
            msVar.o(6, this.p);
        }
        if ((this.j & 32) == 32) {
            msVar.m(7, this.q);
        }
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            msVar.o(8, (j0) this.r.get(i2));
        }
        for (int i3 = 0; i3 < this.s.size(); i3++) {
            msVar.m(31, ((Integer) this.s.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.t.size(); i4++) {
            msVar.o(32, (j0) this.t.get(i4));
        }
        jp0Var.a1(WorkletsWebSocket.HTTP_OK, msVar);
        msVar.r(this.i);
    }
}
