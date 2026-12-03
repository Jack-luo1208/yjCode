package defpackage;

import android.view.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j53 extends m53 {
    public boolean b;
    public boolean c;
    public ou2 e;
    public final i9 f;
    public Runnable g;
    public final /* synthetic */ r53 h;
    public long a = -1;
    public int d = 0;

    public j53(r53 r53Var) {
        this.h = r53Var;
        i9 i9Var = new i9(6);
        long[] jArr = new long[20];
        i9Var.c = jArr;
        i9Var.d = new float[20];
        i9Var.b = 0;
        Arrays.fill(jArr, Long.MIN_VALUE);
        this.f = i9Var;
    }

    @Override // defpackage.m53, defpackage.k53
    public final void g(l53 l53Var) {
        this.c = true;
    }

    public final void h() {
        if (this.b) {
            i();
            this.e.a(this.h.F + 1);
        } else {
            this.d = 1;
            this.g = null;
        }
    }

    public final void i() {
        char c;
        float f;
        if (this.e != null) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f2 = this.a;
        i9 i9Var = this.f;
        int i = i9Var.b;
        float[] fArr = (float[]) i9Var.d;
        long[] jArr = (long[]) i9Var.c;
        char c2 = 20;
        int i2 = (i + 1) % 20;
        i9Var.b = i2;
        jArr[i2] = currentAnimationTimeMillis;
        fArr[i2] = f2;
        hm0 hm0Var = new hm0();
        float f3 = 0.0f;
        hm0Var.a = 0.0f;
        this.e = new ou2(hm0Var);
        pu2 pu2Var = new pu2();
        pu2Var.a(1.0f);
        pu2Var.b(200.0f);
        ou2 ou2Var = this.e;
        ou2Var.m = pu2Var;
        ou2Var.b = this.a;
        ou2Var.c = true;
        ArrayList arrayList = ou2Var.l;
        if (ou2Var.f) {
            w82.t("Error: Update listeners must be added beforethe animation.");
            return;
        }
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        ou2 ou2Var2 = this.e;
        int i3 = i9Var.b;
        long j = Long.MIN_VALUE;
        if (i3 != 0 || jArr[i3] != Long.MIN_VALUE) {
            long j2 = jArr[i3];
            int i4 = 0;
            long j3 = j2;
            while (true) {
                long j4 = jArr[i3];
                if (j4 != j) {
                    float f4 = j2 - j4;
                    float abs = Math.abs(j4 - j3);
                    if (f4 > 100.0f || abs > 40.0f) {
                        break;
                    }
                    if (i3 == 0) {
                        i3 = 20;
                    }
                    i3--;
                    i4++;
                    if (i4 >= 20) {
                        break;
                    }
                    j3 = j4;
                    j = Long.MIN_VALUE;
                } else {
                    break;
                }
            }
            if (i4 >= 2) {
                int i5 = i9Var.b;
                float f5 = 1000.0f;
                if (i4 == 2) {
                    int i6 = i5 == 0 ? 19 : i5 - 1;
                    float f6 = jArr[i5] - jArr[i6];
                    if (f6 != 0.0f) {
                        f3 = ((fArr[i5] - fArr[i6]) / f6) * 1000.0f;
                    }
                } else {
                    int i7 = ((i5 - i4) + 21) % 20;
                    int i8 = (i5 + 21) % 20;
                    long j5 = jArr[i7];
                    float f7 = fArr[i7];
                    int i9 = i7 + 1;
                    int i10 = i9 % 20;
                    float f8 = 0.0f;
                    while (i10 != i8) {
                        long j6 = jArr[i10];
                        float f9 = f3;
                        int i11 = i8;
                        float f10 = j6 - j5;
                        if (f10 == f9) {
                            c = c2;
                            f = f5;
                        } else {
                            float f11 = fArr[i10];
                            c = c2;
                            f = f5;
                            float f12 = (f11 - f7) / f10;
                            float abs2 = (Math.abs(f12) * (f12 - ((float) (Math.sqrt(2.0f * Math.abs(f8)) * Math.signum(f8))))) + f8;
                            if (i10 == i9) {
                                abs2 *= 0.5f;
                            }
                            f8 = abs2;
                            f7 = f11;
                            j5 = j6;
                        }
                        i10 = (i10 + 1) % 20;
                        f3 = f9;
                        i8 = i11;
                        c2 = c;
                        f5 = f;
                    }
                    f3 = ((float) (Math.sqrt(Math.abs(f8) * 2.0f) * Math.signum(f8))) * f5;
                }
            }
        }
        ou2Var2.a = f3;
        ou2 ou2Var3 = this.e;
        ou2Var3.g = this.h.F + 1;
        ou2Var3.h = -1.0f;
        ou2Var3.j = 4.0f;
        i53 i53Var = new i53(this);
        ArrayList arrayList2 = ou2Var3.k;
        if (arrayList2.contains(i53Var)) {
            return;
        }
        arrayList2.add(i53Var);
    }
}
