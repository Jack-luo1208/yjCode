package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tv2 {
    public final String a;
    public final rv2 b;

    public tv2(String str, rv2 rv2Var) {
        this.a = str;
        this.b = rv2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tv2)) {
            return false;
        }
        tv2 tv2Var = (tv2) obj;
        return this.a.equals(tv2Var.a) && this.b.equals(tv2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StackHeaderToolbarMenuElementUpdate(id=" + this.a + ", options=" + this.b + ")";
    }
}
