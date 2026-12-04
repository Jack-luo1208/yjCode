package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k41 {
    public static final k41 e = new k41(null, false);
    public final ft1 a;
    public final yo1 b;
    public final boolean c;
    public final boolean d;

    public k41(ft1 ft1Var, yo1 yo1Var, boolean z, boolean z2) {
        this.a = ft1Var;
        this.b = yo1Var;
        this.c = z;
        this.d = z2;
    }

    public /* synthetic */ k41(ft1 ft1Var, boolean z) {
        this(ft1Var, null, z, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k41)) {
            return false;
        }
        k41 k41Var = (k41) obj;
        return this.a == k41Var.a && this.b == k41Var.b && this.c == k41Var.c && this.d == k41Var.d;
    }

    public final int hashCode() {
        ft1 ft1Var = this.a;
        int hashCode = (ft1Var == null ? 0 : ft1Var.hashCode()) * 31;
        yo1 yo1Var = this.b;
        return Boolean.hashCode(this.d) + jv1.b((hashCode + (yo1Var != null ? yo1Var.hashCode() : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        return "JavaTypeQualifiers(nullability=" + this.a + ", mutability=" + this.b + ", definitelyNotNull=" + this.c + ", isNullabilityQualifierForWarning=" + this.d + ')';
    }
}
