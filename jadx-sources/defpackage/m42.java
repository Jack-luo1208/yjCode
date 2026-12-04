package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m42 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final int e;
    public final boolean f;

    public m42(float f, float f2, float f3, float f4, int i, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = i;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m42)) {
            return false;
        }
        m42 m42Var = (m42) obj;
        return Float.compare(this.a, m42Var.a) == 0 && Float.compare(this.b, m42Var.b) == 0 && Float.compare(this.c, m42Var.c) == 0 && Float.compare(this.d, m42Var.d) == 0 && this.e == m42Var.e && this.f == m42Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + st2.b(this.e, (Float.hashCode(this.d) + ((Float.hashCode(this.c) + ((Float.hashCode(this.b) + (Float.hashCode(this.a) * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "HoverSample(x=" + this.a + ", y=" + this.b + ", absoluteX=" + this.c + ", absoluteY=" + this.d + ", pointerType=" + this.e + ", pointerInside=" + this.f + ")";
    }
}
