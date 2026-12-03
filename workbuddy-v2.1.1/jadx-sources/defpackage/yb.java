package defpackage;

import android.widget.FrameLayout;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yb implements rn0 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public final Object g;
    public final Object h;
    public Object i;
    public Object j;
    public Object k;

    public yb(ic icVar, rz rzVar) {
        this.a = 0;
        this.b = 0;
        this.c = 8;
        this.i = new int[8];
        this.j = new int[8];
        this.k = new float[8];
        this.d = -1;
        this.f = -1;
        this.e = false;
        this.g = icVar;
        this.h = rzVar;
    }

    public yb(wn0 wn0Var, qn0 qn0Var, FrameLayout frameLayout, j80 j80Var) {
        this.a = 1;
        this.g = wn0Var;
        this.h = qn0Var;
        this.i = frameLayout;
        this.j = j80Var;
    }

    public void a(tt2 tt2Var, float f, boolean z) {
        ic icVar = (ic) this.g;
        if (f <= -0.001f || f >= 0.001f) {
            int i = this.d;
            if (i == -1) {
                this.d = 0;
                ((float[]) this.k)[0] = f;
                ((int[]) this.i)[0] = tt2Var.i;
                ((int[]) this.j)[0] = -1;
                tt2Var.r++;
                tt2Var.a(icVar);
                this.b++;
                if (this.e) {
                    return;
                }
                int i2 = this.f + 1;
                this.f = i2;
                int[] iArr = (int[]) this.i;
                if (i2 >= iArr.length) {
                    this.e = true;
                    this.f = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.b; i4++) {
                int i5 = ((int[]) this.i)[i];
                int i6 = tt2Var.i;
                if (i5 == i6) {
                    float[] fArr = (float[]) this.k;
                    float f2 = fArr[i] + f;
                    if (f2 > -0.001f && f2 < 0.001f) {
                        f2 = 0.0f;
                    }
                    fArr[i] = f2;
                    if (f2 == 0.0f) {
                        int i7 = this.d;
                        int[] iArr2 = (int[]) this.j;
                        if (i == i7) {
                            this.d = iArr2[i];
                        } else {
                            iArr2[i3] = iArr2[i];
                        }
                        if (z) {
                            tt2Var.b(icVar);
                        }
                        if (this.e) {
                            this.f = i;
                        }
                        tt2Var.r--;
                        this.b--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = ((int[]) this.j)[i];
            }
            int i8 = this.f;
            int i9 = i8 + 1;
            if (this.e) {
                int[] iArr3 = (int[]) this.i;
                if (iArr3[i8] != -1) {
                    i8 = iArr3.length;
                }
            } else {
                i8 = i9;
            }
            int[] iArr4 = (int[]) this.i;
            if (i8 >= iArr4.length && this.b < iArr4.length) {
                int i10 = 0;
                while (true) {
                    int[] iArr5 = (int[]) this.i;
                    if (i10 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i10] == -1) {
                        i8 = i10;
                        break;
                    }
                    i10++;
                }
            }
            int[] iArr6 = (int[]) this.i;
            if (i8 >= iArr6.length) {
                i8 = iArr6.length;
                int i11 = this.c * 2;
                this.c = i11;
                this.e = false;
                this.f = i8 - 1;
                this.k = Arrays.copyOf((float[]) this.k, i11);
                this.i = Arrays.copyOf((int[]) this.i, this.c);
                this.j = Arrays.copyOf((int[]) this.j, this.c);
            }
            ((int[]) this.i)[i8] = tt2Var.i;
            ((float[]) this.k)[i8] = f;
            int[] iArr7 = (int[]) this.j;
            if (i3 != -1) {
                iArr7[i8] = iArr7[i3];
                iArr7[i3] = i8;
            } else {
                iArr7[i8] = this.d;
                this.d = i8;
            }
            tt2Var.r++;
            tt2Var.a(icVar);
            this.b++;
            if (!this.e) {
                this.f++;
            }
            int i12 = this.f;
            int[] iArr8 = (int[]) this.i;
            if (i12 >= iArr8.length) {
                this.e = true;
                this.f = iArr8.length - 1;
            }
        }
    }

    public void b() {
        int i = this.d;
        for (int i2 = 0; i != -1 && i2 < this.b; i2++) {
            tt2 tt2Var = ((tt2[]) ((rz) this.h).k)[((int[]) this.i)[i]];
            if (tt2Var != null) {
                tt2Var.b((ic) this.g);
            }
            i = ((int[]) this.j)[i];
        }
        this.d = -1;
        this.f = -1;
        this.e = false;
        this.b = 0;
    }

    public float c(tt2 tt2Var) {
        int i = this.d;
        for (int i2 = 0; i != -1 && i2 < this.b; i2++) {
            if (((int[]) this.i)[i] == tt2Var.i) {
                return ((float[]) this.k)[i];
            }
            i = ((int[]) this.j)[i];
        }
        return 0.0f;
    }

    public int d() {
        return this.b;
    }

    public tt2 e(int i) {
        int i2 = this.d;
        for (int i3 = 0; i2 != -1 && i3 < this.b; i3++) {
            if (i3 == i) {
                return ((tt2[]) ((rz) this.h).k)[((int[]) this.i)[i2]];
            }
            i2 = ((int[]) this.j)[i2];
        }
        return null;
    }

    public float f(int i) {
        int i2 = this.d;
        for (int i3 = 0; i2 != -1 && i3 < this.b; i3++) {
            if (i3 == i) {
                return ((float[]) this.k)[i2];
            }
            i2 = ((int[]) this.j)[i2];
        }
        return 0.0f;
    }

    public void g(tt2 tt2Var, float f) {
        ic icVar = (ic) this.g;
        if (f == 0.0f) {
            h(tt2Var, true);
            return;
        }
        int i = this.d;
        if (i == -1) {
            this.d = 0;
            ((float[]) this.k)[0] = f;
            ((int[]) this.i)[0] = tt2Var.i;
            ((int[]) this.j)[0] = -1;
            tt2Var.r++;
            tt2Var.a(icVar);
            this.b++;
            if (this.e) {
                return;
            }
            int i2 = this.f + 1;
            this.f = i2;
            int[] iArr = (int[]) this.i;
            if (i2 >= iArr.length) {
                this.e = true;
                this.f = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.b; i4++) {
            int i5 = ((int[]) this.i)[i];
            int i6 = tt2Var.i;
            if (i5 == i6) {
                ((float[]) this.k)[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = ((int[]) this.j)[i];
        }
        int i7 = this.f;
        int i8 = i7 + 1;
        if (this.e) {
            int[] iArr2 = (int[]) this.i;
            if (iArr2[i7] != -1) {
                i7 = iArr2.length;
            }
        } else {
            i7 = i8;
        }
        int[] iArr3 = (int[]) this.i;
        if (i7 >= iArr3.length && this.b < iArr3.length) {
            int i9 = 0;
            while (true) {
                int[] iArr4 = (int[]) this.i;
                if (i9 >= iArr4.length) {
                    break;
                }
                if (iArr4[i9] == -1) {
                    i7 = i9;
                    break;
                }
                i9++;
            }
        }
        int[] iArr5 = (int[]) this.i;
        if (i7 >= iArr5.length) {
            i7 = iArr5.length;
            int i10 = this.c * 2;
            this.c = i10;
            this.e = false;
            this.f = i7 - 1;
            this.k = Arrays.copyOf((float[]) this.k, i10);
            this.i = Arrays.copyOf((int[]) this.i, this.c);
            this.j = Arrays.copyOf((int[]) this.j, this.c);
        }
        ((int[]) this.i)[i7] = tt2Var.i;
        ((float[]) this.k)[i7] = f;
        int[] iArr6 = (int[]) this.j;
        if (i3 != -1) {
            iArr6[i7] = iArr6[i3];
            iArr6[i3] = i7;
        } else {
            iArr6[i7] = this.d;
            this.d = i7;
        }
        tt2Var.r++;
        tt2Var.a(icVar);
        int i11 = this.b + 1;
        this.b = i11;
        if (!this.e) {
            this.f++;
        }
        int[] iArr7 = (int[]) this.i;
        if (i11 >= iArr7.length) {
            this.e = true;
        }
        if (this.f >= iArr7.length) {
            this.e = true;
            this.f = iArr7.length - 1;
        }
    }

    public float h(tt2 tt2Var, boolean z) {
        int i = this.d;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.b) {
            if (((int[]) this.i)[i] == tt2Var.i) {
                int i4 = this.d;
                int[] iArr = (int[]) this.j;
                if (i == i4) {
                    this.d = iArr[i];
                } else {
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    tt2Var.b((ic) this.g);
                }
                tt2Var.r--;
                this.b--;
                ((int[]) this.i)[i] = -1;
                if (this.e) {
                    this.f = i;
                }
                return ((float[]) this.k)[i];
            }
            i2++;
            i3 = i;
            i = ((int[]) this.j)[i];
        }
        return 0.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0148, code lost:
    
        if (r2 < 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014a, code lost:
    
        r3 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014e, code lost:
    
        if (r0 > r2) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0151, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0166, code lost:
    
        if (r0 < 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016b, code lost:
    
        if (r2 < 0) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb.i():void");
    }

    public String toString() {
        switch (this.a) {
            case 0:
                int i = this.d;
                String str = "";
                for (int i2 = 0; i != -1 && i2 < this.b; i2++) {
                    str = (str.concat(" -> ") + ((float[]) this.k)[i] + " : ") + ((tt2[]) ((rz) this.h).k)[((int[]) this.i)[i]];
                    i = ((int[]) this.j)[i];
                }
                return str;
            default:
                return super.toString();
        }
    }
}
