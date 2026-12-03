package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class df1 {
    public final float a;
    public final ef1 b;

    public df1(float f, ef1 ef1Var) {
        this.a = f;
        this.b = ef1Var;
    }

    public final float a(float f) {
        ef1 ef1Var = this.b;
        ef1 ef1Var2 = ef1.i;
        float f2 = this.a;
        return ef1Var == ef1Var2 ? (f2 / 100.0f) * f : f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof df1)) {
            return false;
        }
        df1 df1Var = (df1) obj;
        return Float.compare(this.a, df1Var.a) == 0 && this.b == df1Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "LengthPercentage(value=" + this.a + ", type=" + this.b + ")";
    }
}
