package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uv1 {
    public final boolean a;
    public final mv1 b;

    public uv1(boolean z, mv1 mv1Var) {
        this.a = z;
        this.b = mv1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uv1)) {
            return false;
        }
        uv1 uv1Var = (uv1) obj;
        return this.a == uv1Var.a && a21.h(this.b, uv1Var.b);
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.a) * 31;
        mv1 mv1Var = this.b;
        return hashCode + (mv1Var == null ? 0 : mv1Var.hashCode());
    }

    public final String toString() {
        return "ConcreteKey(isNullable=" + this.a + ", introspection=" + this.b + ")";
    }
}
