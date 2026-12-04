package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rx {
    public final float a;
    public final float b;

    public rx(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public rx(df1 df1Var, float f, float f2) {
        this(df1Var.a(f), df1Var.a(f2));
    }

    public final rx a() {
        return new rx(jo0.c0(this.a), jo0.c0(this.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rx)) {
            return false;
        }
        rx rxVar = (rx) obj;
        return Float.compare(this.a, rxVar.a) == 0 && Float.compare(this.b, rxVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "CornerRadii(horizontal=" + this.a + ", vertical=" + this.b + ")";
    }
}
