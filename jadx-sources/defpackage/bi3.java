package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bi3 {
    public final nj a;
    public final float b;

    public bi3(nj njVar, float f) {
        this.a = njVar;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!bi3.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        bi3 bi3Var = (bi3) obj;
        return this.a.equals(bi3Var.a) && this.b == bi3Var.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.a + ", density=" + this.b + ')';
    }
}
