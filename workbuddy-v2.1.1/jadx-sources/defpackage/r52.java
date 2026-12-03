package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r52 implements t52 {
    public final Class a;
    public final boolean b;
    public final mv1 c;

    public r52(Class cls, boolean z, mv1 mv1Var) {
        cls.getClass();
        this.a = cls;
        this.b = z;
        this.c = mv1Var;
    }

    @Override // defpackage.t52
    public final Class a() {
        return this.a;
    }

    @Override // defpackage.t52
    public final mv1 b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r52)) {
            return false;
        }
        r52 r52Var = (r52) obj;
        return a21.h(this.a, r52Var.a) && this.b == r52Var.b && a21.h(this.c, r52Var.c);
    }

    public final int hashCode() {
        int b = jv1.b(this.a.hashCode() * 31, 31, this.b);
        mv1 mv1Var = this.c;
        return b + (mv1Var == null ? 0 : mv1Var.hashCode());
    }

    @Override // defpackage.t52
    public final boolean isNullable() {
        return this.b;
    }

    public final String toString() {
        return "Simple(jClass=" + this.a + ", isNullable=" + this.b + ", introspection=" + this.c + ")";
    }
}
