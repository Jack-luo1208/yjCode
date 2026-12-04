package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iz1 extends ic {
    public tt2[] f;
    public tt2[] g;
    public int h;
    public jp0 i;

    @Override // defpackage.ic
    public final tt2 d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            tt2[] tt2VarArr = this.f;
            tt2 tt2Var = tt2VarArr[i2];
            if (!zArr[tt2Var.i]) {
                jp0 jp0Var = this.i;
                jp0Var.i = tt2Var;
                int i3 = 8;
                if (i == -1) {
                    while (i3 >= 0) {
                        float f = ((tt2) jp0Var.i).o[i3];
                        if (f <= 0.0f) {
                            if (f < 0.0f) {
                                i = i2;
                                break;
                            }
                            i3--;
                        }
                    }
                } else {
                    tt2 tt2Var2 = tt2VarArr[i];
                    while (true) {
                        if (i3 >= 0) {
                            float f2 = tt2Var2.o[i3];
                            float f3 = ((tt2) jp0Var.i).o[i3];
                            if (f3 == f2) {
                                i3--;
                            } else if (f3 >= f2) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // defpackage.ic
    public final boolean e() {
        return this.h == 0;
    }

    @Override // defpackage.ic
    public final void i(cg1 cg1Var, ic icVar, boolean z) {
        tt2 tt2Var = icVar.a;
        if (tt2Var == null) {
            return;
        }
        float[] fArr = tt2Var.o;
        yb ybVar = icVar.d;
        int d = ybVar.d();
        for (int i = 0; i < d; i++) {
            tt2 e = ybVar.e(i);
            float f = ybVar.f(i);
            jp0 jp0Var = this.i;
            jp0Var.i = e;
            if (e.h) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((tt2) jp0Var.i).o;
                    float f2 = (fArr[i2] * f) + fArr2[i2];
                    fArr2[i2] = f2;
                    if (Math.abs(f2) < 1.0E-4f) {
                        ((tt2) jp0Var.i).o[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((iz1) jp0Var.j).k((tt2) jp0Var.i);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f3 = fArr[i3];
                    if (f3 != 0.0f) {
                        float f4 = f3 * f;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        ((tt2) jp0Var.i).o[i3] = f4;
                    } else {
                        ((tt2) jp0Var.i).o[i3] = 0.0f;
                    }
                }
                j(e);
            }
            this.b = (icVar.b * f) + this.b;
        }
        k(tt2Var);
    }

    public final void j(tt2 tt2Var) {
        int i;
        tt2[] tt2VarArr;
        int i2 = this.h + 1;
        tt2[] tt2VarArr2 = this.f;
        if (i2 > tt2VarArr2.length) {
            tt2[] tt2VarArr3 = (tt2[]) Arrays.copyOf(tt2VarArr2, tt2VarArr2.length * 2);
            this.f = tt2VarArr3;
            this.g = (tt2[]) Arrays.copyOf(tt2VarArr3, tt2VarArr3.length * 2);
        }
        tt2[] tt2VarArr4 = this.f;
        int i3 = this.h;
        tt2VarArr4[i3] = tt2Var;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && tt2VarArr4[i3].i > tt2Var.i) {
            int i5 = 0;
            while (true) {
                i = this.h;
                tt2VarArr = this.g;
                if (i5 >= i) {
                    break;
                }
                tt2VarArr[i5] = this.f[i5];
                i5++;
            }
            Arrays.sort(tt2VarArr, 0, i, new hl1(10));
            for (int i6 = 0; i6 < this.h; i6++) {
                this.f[i6] = this.g[i6];
            }
        }
        tt2Var.h = true;
        tt2Var.a(this);
    }

    public final void k(tt2 tt2Var) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == tt2Var) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        tt2Var.h = false;
                        return;
                    } else {
                        tt2[] tt2VarArr = this.f;
                        int i3 = i + 1;
                        tt2VarArr[i] = tt2VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.ic
    public final String toString() {
        jp0 jp0Var = this.i;
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.h; i++) {
            jp0Var.i = this.f[i];
            str = str + jp0Var + " ";
        }
        return str;
    }
}
