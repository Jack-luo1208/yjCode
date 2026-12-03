package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a60 {
    public final n93 a;
    public final boolean b;
    public final boolean c;

    public a60(n93 n93Var, boolean z, boolean z2) {
        n93Var.getClass();
        this.a = n93Var;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a60)) {
            return false;
        }
        a60 a60Var = (a60) obj;
        return a21.h(this.a, a60Var.a) && this.b == a60Var.b && this.c == a60Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jv1.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "DestinationSpec(path=" + this.a + ", overwrite=" + this.b + ", isDirectory=" + this.c + ")";
    }
}
