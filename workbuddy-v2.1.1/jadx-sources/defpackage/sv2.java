package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sv2 {
    public final String a;
    public final rv2 b;
    public final yv2 c;

    public sv2(String str, rv2 rv2Var, yv2 yv2Var) {
        this.a = str;
        this.b = rv2Var;
        this.c = yv2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sv2)) {
            return false;
        }
        sv2 sv2Var = (sv2) obj;
        return this.a.equals(sv2Var.a) && this.b.equals(sv2Var.b) && a21.h(this.c, sv2Var.c);
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        yv2 yv2Var = this.c;
        return hashCode + (yv2Var == null ? 0 : yv2Var.hashCode());
    }

    public final String toString() {
        return "StackHeaderToolbarMenuElementRawUpdate(id=" + this.a + ", options=" + this.b + ", iconSource=" + this.c + ")";
    }
}
