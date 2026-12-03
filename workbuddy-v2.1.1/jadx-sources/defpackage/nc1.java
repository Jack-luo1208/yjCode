package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nc1 {
    public static final nc1 c = new nc1(null, null);
    public final pc1 a;
    public final lc1 b;

    public nc1(pc1 pc1Var, lc1 lc1Var) {
        this.a = pc1Var;
        this.b = lc1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nc1)) {
            return false;
        }
        nc1 nc1Var = (nc1) obj;
        return this.a == nc1Var.a && a21.h(this.b, nc1Var.b);
    }

    public final int hashCode() {
        pc1 pc1Var = this.a;
        int hashCode = (pc1Var == null ? 0 : pc1Var.hashCode()) * 31;
        lc1 lc1Var = this.b;
        return hashCode + (lc1Var != null ? lc1Var.hashCode() : 0);
    }

    public final String toString() {
        return "KmTypeProjection(variance=" + this.a + ", type=" + this.b + ')';
    }
}
