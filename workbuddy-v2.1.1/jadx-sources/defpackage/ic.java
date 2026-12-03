package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ic {
    public final yb d;
    public tt2 a = null;
    public float b = 0.0f;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    public ic(rz rzVar) {
        this.d = new yb(this, rzVar);
    }

    public final void a(cg1 cg1Var, int i) {
        tt2 j = cg1Var.j(i);
        yb ybVar = this.d;
        ybVar.g(j, 1.0f);
        ybVar.g(cg1Var.j(i), -1.0f);
    }

    public final void b(tt2 tt2Var, tt2 tt2Var2, tt2 tt2Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        yb ybVar = this.d;
        if (z) {
            ybVar.g(tt2Var, 1.0f);
            ybVar.g(tt2Var2, -1.0f);
            ybVar.g(tt2Var3, -1.0f);
        } else {
            ybVar.g(tt2Var, -1.0f);
            ybVar.g(tt2Var2, 1.0f);
            ybVar.g(tt2Var3, 1.0f);
        }
    }

    public final void c(tt2 tt2Var, tt2 tt2Var2, tt2 tt2Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        yb ybVar = this.d;
        if (z) {
            ybVar.g(tt2Var, 1.0f);
            ybVar.g(tt2Var2, -1.0f);
            ybVar.g(tt2Var3, 1.0f);
        } else {
            ybVar.g(tt2Var, -1.0f);
            ybVar.g(tt2Var2, 1.0f);
            ybVar.g(tt2Var3, -1.0f);
        }
    }

    public tt2 d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.a == null && this.b == 0.0f && this.d.d() == 0;
    }

    public final tt2 f(boolean[] zArr, tt2 tt2Var) {
        int i;
        yb ybVar = this.d;
        int d = ybVar.d();
        tt2 tt2Var2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < d; i2++) {
            float f2 = ybVar.f(i2);
            if (f2 < 0.0f) {
                tt2 e = ybVar.e(i2);
                if ((zArr == null || !zArr[e.i]) && e != tt2Var && (((i = e.s) == 3 || i == 4) && f2 < f)) {
                    f = f2;
                    tt2Var2 = e;
                }
            }
        }
        return tt2Var2;
    }

    public final void g(tt2 tt2Var) {
        tt2 tt2Var2 = this.a;
        yb ybVar = this.d;
        if (tt2Var2 != null) {
            ybVar.g(tt2Var2, -1.0f);
            this.a.j = -1;
            this.a = null;
        }
        float h = ybVar.h(tt2Var, true) * (-1.0f);
        this.a = tt2Var;
        if (h == 1.0f) {
            return;
        }
        this.b /= h;
        int i = ybVar.d;
        for (int i2 = 0; i != -1 && i2 < ybVar.b; i2++) {
            float[] fArr = (float[]) ybVar.k;
            fArr[i] = fArr[i] / h;
            i = ((int[]) ybVar.j)[i];
        }
    }

    public final void h(cg1 cg1Var, tt2 tt2Var, boolean z) {
        if (tt2Var.m) {
            yb ybVar = this.d;
            float c = ybVar.c(tt2Var);
            this.b = (tt2Var.l * c) + this.b;
            ybVar.h(tt2Var, z);
            if (z) {
                tt2Var.b(this);
            }
            if (ybVar.d() == 0) {
                this.e = true;
                cg1Var.a = true;
            }
        }
    }

    public void i(cg1 cg1Var, ic icVar, boolean z) {
        yb ybVar = this.d;
        ybVar.getClass();
        float c = ybVar.c(icVar.a);
        ybVar.h(icVar.a, z);
        yb ybVar2 = icVar.d;
        int d = ybVar2.d();
        for (int i = 0; i < d; i++) {
            tt2 e = ybVar2.e(i);
            ybVar.a(e, ybVar2.c(e) * c, z);
        }
        this.b = (icVar.b * c) + this.b;
        if (z) {
            icVar.a.b(this);
        }
        if (this.a == null || ybVar.d() != 0) {
            return;
        }
        this.e = true;
        cg1Var.a = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            tt2 r0 = r10.a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            tt2 r1 = r10.a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = r0.concat(r1)
            float r1 = r10.b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L39
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            float r0 = r10.b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = r4
            goto L3a
        L39:
            r1 = r3
        L3a:
            yb r10 = r10.d
            int r5 = r10.d()
        L40:
            if (r3 >= r5) goto L9c
            tt2 r6 = r10.e(r3)
            if (r6 != 0) goto L49
            goto L99
        L49:
            float r7 = r10.f(r3)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L52
            goto L99
        L52:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L66
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L76
            java.lang.String r1 = "- "
            java.lang.String r0 = r0.concat(r1)
        L64:
            float r7 = r7 * r9
            goto L76
        L66:
            if (r8 <= 0) goto L6f
            java.lang.String r1 = " + "
            java.lang.String r0 = r0.concat(r1)
            goto L76
        L6f:
            java.lang.String r1 = " - "
            java.lang.String r0 = r0.concat(r1)
            goto L64
        L76:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L81
            java.lang.String r0 = r0.concat(r6)
            goto L98
        L81:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L98:
            r1 = r4
        L99:
            int r3 = r3 + 1
            goto L40
        L9c:
            if (r1 != 0) goto La5
            java.lang.String r10 = "0.0"
            java.lang.String r10 = r0.concat(r10)
            return r10
        La5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic.toString():java.lang.String");
    }
}
