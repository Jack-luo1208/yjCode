package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class pb3 extends ob3 {
    public uw1[] a;
    public String b;
    public int c;

    public pb3() {
        this.a = null;
        this.c = 0;
    }

    public pb3(pb3 pb3Var) {
        this.a = null;
        this.c = 0;
        this.b = pb3Var.b;
        uw1[] uw1VarArr = pb3Var.a;
        uw1[] uw1VarArr2 = new uw1[uw1VarArr.length];
        for (int i = 0; i < uw1VarArr.length; i++) {
            uw1VarArr2[i] = new uw1(uw1VarArr[i]);
        }
        this.a = uw1VarArr2;
    }

    public uw1[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(uw1[] uw1VarArr) {
        int i;
        uw1[] uw1VarArr2 = this.a;
        if (uw1VarArr2 != null && uw1VarArr != null && uw1VarArr2.length == uw1VarArr.length) {
            for (0; i < uw1VarArr2.length; i + 1) {
                uw1 uw1Var = uw1VarArr2[i];
                char c = uw1Var.a;
                uw1 uw1Var2 = uw1VarArr[i];
                i = (c == uw1Var2.a && uw1Var.b.length == uw1Var2.b.length) ? i + 1 : 0;
            }
            uw1[] uw1VarArr3 = this.a;
            for (int i2 = 0; i2 < uw1VarArr.length; i2++) {
                uw1VarArr3[i2].a = uw1VarArr[i2].a;
                int i3 = 0;
                while (true) {
                    float[] fArr = uw1VarArr[i2].b;
                    if (i3 < fArr.length) {
                        uw1VarArr3[i2].b[i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            return;
        }
        uw1[] uw1VarArr4 = new uw1[uw1VarArr.length];
        for (int i4 = 0; i4 < uw1VarArr.length; i4++) {
            uw1VarArr4[i4] = new uw1(uw1VarArr[i4]);
        }
        this.a = uw1VarArr4;
    }
}
