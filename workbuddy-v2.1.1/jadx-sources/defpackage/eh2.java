package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class eh2 {
    public final n63 a;
    public final String b;
    public final boolean c;

    public eh2(n63 n63Var, String str, boolean z) {
        n63Var.getClass();
        str.getClass();
        this.a = n63Var;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eh2)) {
            return false;
        }
        eh2 eh2Var = (eh2) obj;
        return a21.h(this.a, eh2Var.a) && a21.h(this.b, eh2Var.b) && this.c == eh2Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PropertyDescriptor(typeConverter=" + this.a + ", key=" + this.b + ", isRequired=" + this.c + ")";
    }
}
