package defpackage;

import io.github.expo.kolibri.binary.StringScratchKt;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qv0 {
    public boolean b;
    public int f;
    public int g;
    public final ik h;
    public int a = Integer.MAX_VALUE;
    public int c = StringScratchKt.MAX_RETAINED_STRING_UNITS;
    public tu0[] d = new tu0[8];
    public int e = 7;

    public qv0(ik ikVar) {
        this.h = ikVar;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.d.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.e;
                if (length < i2 || i <= 0) {
                    break;
                }
                tu0 tu0Var = this.d[length];
                tu0Var.getClass();
                i -= tu0Var.a;
                int i4 = this.g;
                tu0 tu0Var2 = this.d[length];
                tu0Var2.getClass();
                this.g = i4 - tu0Var2.a;
                this.f--;
                i3++;
                length--;
            }
            tu0[] tu0VarArr = this.d;
            int i5 = i2 + 1;
            System.arraycopy(tu0VarArr, i5, tu0VarArr, i5 + i3, this.f);
            tu0[] tu0VarArr2 = this.d;
            int i6 = this.e + 1;
            Arrays.fill(tu0VarArr2, i6, i6 + i3, (Object) null);
            this.e += i3;
        }
    }

    public final void b(tu0 tu0Var) {
        int i = tu0Var.a;
        int i2 = this.c;
        if (i > i2) {
            tu0[] tu0VarArr = this.d;
            mc.k0(tu0VarArr, 0, tu0VarArr.length);
            this.e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
            return;
        }
        a((this.g + i) - i2);
        int i3 = this.f + 1;
        tu0[] tu0VarArr2 = this.d;
        if (i3 > tu0VarArr2.length) {
            tu0[] tu0VarArr3 = new tu0[tu0VarArr2.length * 2];
            System.arraycopy(tu0VarArr2, 0, tu0VarArr3, tu0VarArr2.length, tu0VarArr2.length);
            this.e = this.d.length - 1;
            this.d = tu0VarArr3;
        }
        int i4 = this.e;
        this.e = i4 - 1;
        this.d[i4] = tu0Var;
        this.f++;
        this.g += i;
    }

    public final void c(nl nlVar) {
        nlVar.getClass();
        int[] iArr = ww0.a;
        int c = nlVar.c();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < c; i++) {
            byte f = nlVar.f(i);
            byte[] bArr = ka3.a;
            j2 += ww0.b[f & 255];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int c2 = nlVar.c();
        ik ikVar = this.h;
        if (i2 >= c2) {
            e(nlVar.c(), 127, 0);
            ikVar.N(nlVar);
            return;
        }
        ik ikVar2 = new ik();
        int[] iArr2 = ww0.a;
        int c3 = nlVar.c();
        int i3 = 0;
        for (int i4 = 0; i4 < c3; i4++) {
            byte f2 = nlVar.f(i4);
            byte[] bArr2 = ka3.a;
            int i5 = f2 & 255;
            int i6 = ww0.a[i5];
            byte b = ww0.b[i5];
            j = (j << b) | i6;
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                ikVar2.O((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            ikVar2.O((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        nl i7 = ikVar2.i(ikVar2.i);
        e(i7.c(), 127, 128);
        ikVar.N(i7);
    }

    public final void d(ArrayList arrayList) {
        int i;
        int i2;
        if (this.b) {
            int i3 = this.a;
            if (i3 < this.c) {
                e(i3, 31, 32);
            }
            this.b = false;
            this.a = Integer.MAX_VALUE;
            e(this.c, 31, 32);
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            tu0 tu0Var = (tu0) arrayList.get(i4);
            nl i5 = tu0Var.b.i();
            nl nlVar = tu0Var.c;
            Integer num = (Integer) rv0.b.get(i5);
            if (num != null) {
                int intValue = num.intValue();
                i2 = intValue + 1;
                if (2 <= i2 && 7 >= i2) {
                    tu0[] tu0VarArr = rv0.a;
                    if (a21.h(tu0VarArr[intValue].c, nlVar)) {
                        i = i2;
                    } else if (a21.h(tu0VarArr[i2].c, nlVar)) {
                        i2 = intValue + 2;
                        i = i2;
                    }
                }
                i = i2;
                i2 = -1;
            } else {
                i = -1;
                i2 = -1;
            }
            if (i2 == -1) {
                int i6 = this.e + 1;
                int length = this.d.length;
                while (true) {
                    if (i6 >= length) {
                        break;
                    }
                    tu0 tu0Var2 = this.d[i6];
                    tu0Var2.getClass();
                    if (a21.h(tu0Var2.b, i5)) {
                        tu0 tu0Var3 = this.d[i6];
                        tu0Var3.getClass();
                        if (a21.h(tu0Var3.c, nlVar)) {
                            i2 = rv0.a.length + (i6 - this.e);
                            break;
                        } else if (i == -1) {
                            i = (i6 - this.e) + rv0.a.length;
                        }
                    }
                    i6++;
                }
            }
            if (i2 != -1) {
                e(i2, 127, 128);
            } else if (i == -1) {
                this.h.O(64);
                c(i5);
                c(nlVar);
                b(tu0Var);
            } else {
                nl nlVar2 = tu0.d;
                i5.getClass();
                nlVar2.getClass();
                if (!i5.h(nlVar2, nlVar2.c()) || a21.h(tu0.i, i5)) {
                    e(i, 63, 64);
                    c(nlVar);
                    b(tu0Var);
                } else {
                    e(i, 15, 0);
                    c(nlVar);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        ik ikVar = this.h;
        if (i < i2) {
            ikVar.O(i | i3);
            return;
        }
        ikVar.O(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            ikVar.O(128 | (i4 & 127));
            i4 >>>= 7;
        }
        ikVar.O(i4);
    }
}
