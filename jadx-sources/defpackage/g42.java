package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g42 {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final int e;
    public final int f;
    public final boolean g;

    public g42(double d, double d2, double d3, double d4, int i, int i2, boolean z) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = i;
        this.f = i2;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g42)) {
            return false;
        }
        g42 g42Var = (g42) obj;
        return Double.compare(this.a, g42Var.a) == 0 && Double.compare(this.b, g42Var.b) == 0 && Double.compare(this.c, g42Var.c) == 0 && Double.compare(this.d, g42Var.d) == 0 && this.e == g42Var.e && this.f == g42Var.f && this.g == g42Var.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + st2.b(this.f, st2.b(this.e, (Double.hashCode(this.d) + ((Double.hashCode(this.c) + ((Double.hashCode(this.b) + (Double.hashCode(this.a) * 31)) * 31)) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "ButtonEventData(x=" + this.a + ", y=" + this.b + ", absoluteX=" + this.c + ", absoluteY=" + this.d + ", numberOfPointers=" + this.e + ", pointerType=" + this.f + ", pointerInside=" + this.g + ")";
    }
}
