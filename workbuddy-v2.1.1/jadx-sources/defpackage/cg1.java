package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cg1 {
    public static boolean p = false;
    public static int q = 1000;
    public final iz1 c;
    public ic[] f;
    public final rz l;
    public ic o;
    public boolean a = false;
    public int b = 0;
    public int d = 32;
    public int e = 32;
    public boolean g = false;
    public boolean[] h = new boolean[32];
    public int i = 1;
    public int j = 0;
    public int k = 32;
    public tt2[] m = new tt2[q];
    public int n = 0;

    public cg1() {
        this.f = null;
        this.f = new ic[32];
        s();
        rz rzVar = new rz(8);
        rzVar.i = new f4(8);
        rzVar.j = new f4(8);
        rzVar.k = new tt2[32];
        this.l = rzVar;
        iz1 iz1Var = new iz1(rzVar);
        iz1Var.f = new tt2[128];
        iz1Var.g = new tt2[128];
        iz1Var.h = 0;
        iz1Var.i = new jp0(iz1Var);
        this.c = iz1Var;
        this.o = new ic(rzVar);
    }

    public static int n(Object obj) {
        tt2 tt2Var = ((ev) obj).i;
        if (tt2Var != null) {
            return (int) (tt2Var.l + 0.5f);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    public final tt2 a(int i) {
        f4 f4Var = (f4) this.l.j;
        int i2 = f4Var.i;
        tt2 tt2Var = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            ?? r3 = (Object[]) f4Var.j;
            ?? r4 = r3[i3];
            r3[i3] = 0;
            f4Var.i = i3;
            tt2Var = r4;
        }
        tt2 tt2Var2 = tt2Var;
        if (tt2Var2 == null) {
            tt2Var2 = new tt2(i);
            tt2Var2.s = i;
        } else {
            tt2Var2.c();
            tt2Var2.s = i;
        }
        int i4 = this.n;
        int i5 = q;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            q = i6;
            this.m = (tt2[]) Arrays.copyOf(this.m, i6);
        }
        tt2[] tt2VarArr = this.m;
        int i7 = this.n;
        this.n = i7 + 1;
        tt2VarArr[i7] = tt2Var2;
        return tt2Var2;
    }

    public final void b(tt2 tt2Var, tt2 tt2Var2, int i, float f, tt2 tt2Var3, tt2 tt2Var4, int i2, int i3) {
        ic l = l();
        if (tt2Var2 == tt2Var3) {
            l.d.g(tt2Var, 1.0f);
            l.d.g(tt2Var4, 1.0f);
            l.d.g(tt2Var2, -2.0f);
        } else {
            yb ybVar = l.d;
            if (f == 0.5f) {
                ybVar.g(tt2Var, 1.0f);
                l.d.g(tt2Var2, -1.0f);
                l.d.g(tt2Var3, -1.0f);
                l.d.g(tt2Var4, 1.0f);
                if (i > 0 || i2 > 0) {
                    l.b = (-i) + i2;
                }
            } else if (f <= 0.0f) {
                ybVar.g(tt2Var, -1.0f);
                l.d.g(tt2Var2, 1.0f);
                l.b = i;
            } else if (f >= 1.0f) {
                ybVar.g(tt2Var4, -1.0f);
                l.d.g(tt2Var3, 1.0f);
                l.b = -i2;
            } else {
                float f2 = 1.0f - f;
                ybVar.g(tt2Var, f2 * 1.0f);
                l.d.g(tt2Var2, f2 * (-1.0f));
                l.d.g(tt2Var3, (-1.0f) * f);
                l.d.g(tt2Var4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    l.b = (i2 * f) + ((-i) * f2);
                }
            }
        }
        if (i3 != 8) {
            l.a(this, i3);
        }
        c(l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d4, code lost:
    
        if (r4.r <= 1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d7, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00e1, code lost:
    
        if (r4.r <= 1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00f6, code lost:
    
        if (r4.r <= 1) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00f9, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0103, code lost:
    
        if (r4.r <= 1) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(defpackage.ic r18) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg1.c(ic):void");
    }

    public final void d(tt2 tt2Var, int i) {
        int i2 = tt2Var.j;
        if (i2 == -1) {
            tt2Var.d(this, i);
            for (int i3 = 0; i3 < this.b + 1; i3++) {
                tt2 tt2Var2 = ((tt2[]) this.l.k)[i3];
            }
            return;
        }
        if (i2 == -1) {
            ic l = l();
            l.a = tt2Var;
            float f = i;
            tt2Var.l = f;
            l.b = f;
            l.e = true;
            c(l);
            return;
        }
        ic icVar = this.f[i2];
        if (icVar.e) {
            icVar.b = i;
            return;
        }
        if (icVar.d.d() == 0) {
            icVar.e = true;
            icVar.b = i;
            return;
        }
        ic l2 = l();
        if (i < 0) {
            l2.b = i * (-1);
            l2.d.g(tt2Var, 1.0f);
        } else {
            l2.b = i;
            l2.d.g(tt2Var, -1.0f);
        }
        c(l2);
    }

    public final void e(tt2 tt2Var, tt2 tt2Var2, int i, int i2) {
        if (i2 == 8 && tt2Var2.m && tt2Var.j == -1) {
            tt2Var.d(this, tt2Var2.l + i);
            return;
        }
        ic l = l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            l.b = i;
        }
        yb ybVar = l.d;
        if (z) {
            ybVar.g(tt2Var, 1.0f);
            l.d.g(tt2Var2, -1.0f);
        } else {
            ybVar.g(tt2Var, -1.0f);
            l.d.g(tt2Var2, 1.0f);
        }
        if (i2 != 8) {
            l.a(this, i2);
        }
        c(l);
    }

    public final void f(tt2 tt2Var, tt2 tt2Var2, int i, int i2) {
        ic l = l();
        tt2 m = m();
        m.k = 0;
        l.b(tt2Var, tt2Var2, m, i);
        if (i2 != 8) {
            l.d.g(j(i2), (int) (l.d.c(m) * (-1.0f)));
        }
        c(l);
    }

    public final void g(tt2 tt2Var, tt2 tt2Var2, int i, int i2) {
        ic l = l();
        tt2 m = m();
        m.k = 0;
        l.c(tt2Var, tt2Var2, m, i);
        if (i2 != 8) {
            l.d.g(j(i2), (int) (l.d.c(m) * (-1.0f)));
        }
        c(l);
    }

    public final void h(ic icVar) {
        int i;
        if (icVar.e) {
            icVar.a.d(this, icVar.b);
        } else {
            ic[] icVarArr = this.f;
            int i2 = this.j;
            icVarArr[i2] = icVar;
            tt2 tt2Var = icVar.a;
            tt2Var.j = i2;
            this.j = i2 + 1;
            tt2Var.e(this, icVar);
        }
        if (this.a) {
            int i3 = 0;
            while (i3 < this.j) {
                if (this.f[i3] == null) {
                    System.out.println("WTF");
                }
                ic icVar2 = this.f[i3];
                if (icVar2 != null && icVar2.e) {
                    icVar2.a.d(this, icVar2.b);
                    ((f4) this.l.i).n(icVar2);
                    this.f[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.j;
                        if (i4 >= i) {
                            break;
                        }
                        ic[] icVarArr2 = this.f;
                        int i6 = i4 - 1;
                        ic icVar3 = icVarArr2[i4];
                        icVarArr2[i6] = icVar3;
                        tt2 tt2Var2 = icVar3.a;
                        if (tt2Var2.j == i4) {
                            tt2Var2.j = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.f[i5] = null;
                    }
                    this.j = i - 1;
                    i3--;
                }
                i3++;
            }
            this.a = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.j; i++) {
            ic icVar = this.f[i];
            icVar.a.l = icVar.b;
        }
    }

    public final tt2 j(int i) {
        if (this.i + 1 >= this.e) {
            o();
        }
        tt2 a = a(4);
        float[] fArr = a.o;
        int i2 = this.b + 1;
        this.b = i2;
        this.i++;
        a.i = i2;
        a.k = i;
        ((tt2[]) this.l.k)[i2] = a;
        iz1 iz1Var = this.c;
        iz1Var.i.i = a;
        Arrays.fill(fArr, 0.0f);
        fArr[a.k] = 1.0f;
        iz1Var.j(a);
        return a;
    }

    public final tt2 k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.i + 1 >= this.e) {
            o();
        }
        if (!(obj instanceof ev)) {
            return null;
        }
        ev evVar = (ev) obj;
        tt2 tt2Var = evVar.i;
        if (tt2Var == null) {
            evVar.k();
            tt2Var = evVar.i;
        }
        int i = tt2Var.i;
        rz rzVar = this.l;
        if (i != -1 && i <= this.b && ((tt2[]) rzVar.k)[i] != null) {
            return tt2Var;
        }
        if (i != -1) {
            tt2Var.c();
        }
        int i2 = this.b + 1;
        this.b = i2;
        this.i++;
        tt2Var.i = i2;
        tt2Var.s = 1;
        ((tt2[]) rzVar.k)[i2] = tt2Var;
        return tt2Var;
    }

    public final ic l() {
        Object obj;
        rz rzVar = this.l;
        f4 f4Var = (f4) rzVar.i;
        int i = f4Var.i;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = (Object[]) f4Var.j;
            obj = objArr[i2];
            objArr[i2] = null;
            f4Var.i = i2;
        } else {
            obj = null;
        }
        ic icVar = (ic) obj;
        if (icVar == null) {
            return new ic(rzVar);
        }
        icVar.a = null;
        icVar.d.b();
        icVar.b = 0.0f;
        icVar.e = false;
        return icVar;
    }

    public final tt2 m() {
        if (this.i + 1 >= this.e) {
            o();
        }
        tt2 a = a(3);
        int i = this.b + 1;
        this.b = i;
        this.i++;
        a.i = i;
        ((tt2[]) this.l.k)[i] = a;
        return a;
    }

    public final void o() {
        int i = this.d * 2;
        this.d = i;
        this.f = (ic[]) Arrays.copyOf(this.f, i);
        rz rzVar = this.l;
        rzVar.k = (tt2[]) Arrays.copyOf((tt2[]) rzVar.k, this.d);
        int i2 = this.d;
        this.h = new boolean[i2];
        this.e = i2;
        this.k = i2;
    }

    public final void p() {
        iz1 iz1Var = this.c;
        if (iz1Var.e()) {
            i();
            return;
        }
        if (!this.g) {
            q(iz1Var);
            return;
        }
        for (int i = 0; i < this.j; i++) {
            if (!this.f[i].e) {
                q(iz1Var);
                return;
            }
        }
        i();
    }

    public final void q(iz1 iz1Var) {
        int i = 0;
        while (true) {
            if (i >= this.j) {
                break;
            }
            ic icVar = this.f[i];
            int i2 = 1;
            if (icVar.a.s != 1) {
                float f = 0.0f;
                if (icVar.b < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f2 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.j) {
                            ic icVar2 = this.f[i6];
                            if (icVar2.a.s != i2 && !icVar2.e && icVar2.b < f) {
                                int d = icVar2.d.d();
                                int i8 = 0;
                                while (i8 < d) {
                                    tt2 e = icVar2.d.e(i8);
                                    float c = icVar2.d.c(e);
                                    if (c > f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f3 = e.n[i9] / c;
                                            if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = e.i;
                                                i4 = i6;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i8++;
                                    f = 0.0f;
                                }
                            }
                            i6++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            ic icVar3 = this.f[i4];
                            icVar3.a.j = -1;
                            icVar3.g(((tt2[]) this.l.k)[i5]);
                            tt2 tt2Var = icVar3.a;
                            tt2Var.j = i4;
                            tt2Var.e(this, icVar3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.i / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i2 = 1;
                    }
                }
            }
            i++;
        }
        r(iz1Var);
        i();
    }

    public final void r(ic icVar) {
        boolean z;
        int i = 0;
        for (int i2 = 0; i2 < this.i; i2++) {
            this.h[i2] = false;
        }
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            i3++;
            if (i3 >= this.i * 2) {
                return;
            }
            tt2 tt2Var = icVar.a;
            if (tt2Var != null) {
                this.h[tt2Var.i] = true;
            }
            tt2 d = icVar.d(this.h);
            if (d != null) {
                boolean[] zArr = this.h;
                int i4 = d.i;
                if (zArr[i4]) {
                    return;
                } else {
                    zArr[i4] = true;
                }
            }
            if (d != null) {
                float f = Float.MAX_VALUE;
                int i5 = i;
                int i6 = -1;
                while (i5 < this.j) {
                    ic icVar2 = this.f[i5];
                    if (icVar2.a.s != 1 && !icVar2.e) {
                        yb ybVar = icVar2.d;
                        int i7 = ybVar.d;
                        if (i7 != -1) {
                            for (int i8 = i; i7 != -1 && i8 < ybVar.b; i8++) {
                                if (((int[]) ybVar.i)[i7] == d.i) {
                                    z = true;
                                    break;
                                }
                                i7 = ((int[]) ybVar.j)[i7];
                            }
                        }
                        z = false;
                        if (z) {
                            float c = icVar2.d.c(d);
                            if (c < 0.0f) {
                                float f2 = (-icVar2.b) / c;
                                if (f2 < f) {
                                    i6 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    i5++;
                    i = 0;
                }
                if (i6 > -1) {
                    ic icVar3 = this.f[i6];
                    icVar3.a.j = -1;
                    icVar3.g(d);
                    tt2 tt2Var2 = icVar3.a;
                    tt2Var2.j = i6;
                    tt2Var2.e(this, icVar3);
                }
            } else {
                z2 = true;
            }
            i = 0;
        }
    }

    public final void s() {
        for (int i = 0; i < this.j; i++) {
            ic icVar = this.f[i];
            if (icVar != null) {
                ((f4) this.l.i).n(icVar);
            }
            this.f[i] = null;
        }
    }

    public final void t() {
        rz rzVar;
        int i = 0;
        while (true) {
            rzVar = this.l;
            tt2[] tt2VarArr = (tt2[]) rzVar.k;
            if (i >= tt2VarArr.length) {
                break;
            }
            tt2 tt2Var = tt2VarArr[i];
            if (tt2Var != null) {
                tt2Var.c();
            }
            i++;
        }
        f4 f4Var = (f4) rzVar.j;
        tt2[] tt2VarArr2 = this.m;
        int i2 = this.n;
        f4Var.getClass();
        if (i2 > tt2VarArr2.length) {
            i2 = tt2VarArr2.length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            tt2 tt2Var2 = tt2VarArr2[i3];
            int i4 = f4Var.i;
            Object[] objArr = (Object[]) f4Var.j;
            if (i4 < objArr.length) {
                objArr[i4] = tt2Var2;
                f4Var.i = i4 + 1;
            }
        }
        this.n = 0;
        Arrays.fill((tt2[]) rzVar.k, (Object) null);
        this.b = 0;
        iz1 iz1Var = this.c;
        iz1Var.h = 0;
        iz1Var.b = 0.0f;
        this.i = 1;
        for (int i5 = 0; i5 < this.j; i5++) {
            ic icVar = this.f[i5];
        }
        s();
        this.j = 0;
        this.o = new ic(rzVar);
    }
}
