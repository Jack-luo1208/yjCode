package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gt1 {
    public final ft1 a;
    public final boolean b;

    public gt1(ft1 ft1Var) {
        this.a = ft1Var;
        this.b = false;
    }

    public gt1(ft1 ft1Var, boolean z) {
        this.a = ft1Var;
        this.b = z;
    }

    public static gt1 a(gt1 gt1Var, ft1 ft1Var, boolean z, int i) {
        if ((i & 1) != 0) {
            ft1Var = gt1Var.a;
        }
        if ((i & 2) != 0) {
            z = gt1Var.b;
        }
        gt1Var.getClass();
        ft1Var.getClass();
        return new gt1(ft1Var, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gt1)) {
            return false;
        }
        gt1 gt1Var = (gt1) obj;
        return this.a == gt1Var.a && this.b == gt1Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.a + ", isForWarningOnly=" + this.b + ')';
    }
}
