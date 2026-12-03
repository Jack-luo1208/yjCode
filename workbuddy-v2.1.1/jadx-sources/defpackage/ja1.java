package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ja1 {
    public static final ja1 c = new ja1(null, null);
    public final la1 a;
    public final da1 b;

    public ja1(la1 la1Var, da1 da1Var) {
        String str;
        this.a = la1Var;
        this.b = da1Var;
        if ((la1Var == null) == (da1Var == null)) {
            return;
        }
        if (la1Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + la1Var + " requires type to be specified.";
        }
        ya.f(str);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ja1)) {
            return false;
        }
        ja1 ja1Var = (ja1) obj;
        return this.a == ja1Var.a && a21.h(this.b, ja1Var.b);
    }

    public final int hashCode() {
        la1 la1Var = this.a;
        int hashCode = (la1Var == null ? 0 : la1Var.hashCode()) * 31;
        da1 da1Var = this.b;
        return hashCode + (da1Var != null ? da1Var.hashCode() : 0);
    }

    public final String toString() {
        la1 la1Var = this.a;
        int i = la1Var == null ? -1 : ia1.a[la1Var.ordinal()];
        if (i == -1) {
            return "*";
        }
        da1 da1Var = this.b;
        if (i == 1) {
            return String.valueOf(da1Var);
        }
        if (i == 2) {
            return "in " + da1Var;
        }
        if (i != 3) {
            ka1.a();
            return null;
        }
        return "out " + da1Var;
    }
}
