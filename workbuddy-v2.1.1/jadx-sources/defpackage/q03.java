package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q03 {
    public final String a;
    public final int b;
    public final b03 c;

    public q03(String str, int i, b03 b03Var) {
        this.a = str;
        this.b = i;
        this.c = b03Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q03)) {
            return false;
        }
        q03 q03Var = (q03) obj;
        return this.a.equals(q03Var.a) && this.b == q03Var.b && this.c == q03Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + st2.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "TabsNavigationStateUpdateRequest(selectedScreenKey=" + this.a + ", baseProvenance=" + this.b + ", actionOrigin=" + this.c + ")";
    }
}
