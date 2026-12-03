package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n03 {
    public static final n03 c = new n03("", Integer.MIN_VALUE);
    public final String a;
    public final int b;

    public n03(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean a() {
        return this == c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n03)) {
            return false;
        }
        n03 n03Var = (n03) obj;
        return a21.h(this.a, n03Var.a) && this.b == n03Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TabsNavigationState(selectedScreenKey=" + this.a + ", provenance=" + this.b + ")";
    }
}
