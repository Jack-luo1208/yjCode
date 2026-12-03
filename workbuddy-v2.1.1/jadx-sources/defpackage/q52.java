package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q52 implements t52 {
    public final Class a;
    public final boolean b;
    public final mv1 c;
    public final ArrayList d;

    public q52(Class cls, boolean z, mv1 mv1Var, ArrayList arrayList) {
        cls.getClass();
        this.a = cls;
        this.b = z;
        this.c = mv1Var;
        this.d = arrayList;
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
        if (!(obj instanceof q52)) {
            return false;
        }
        q52 q52Var = (q52) obj;
        return a21.h(this.a, q52Var.a) && this.b == q52Var.b && a21.h(this.c, q52Var.c) && this.d.equals(q52Var.d);
    }

    public final int hashCode() {
        int b = jv1.b(this.a.hashCode() * 31, 31, this.b);
        mv1 mv1Var = this.c;
        return this.d.hashCode() + ((b + (mv1Var == null ? 0 : mv1Var.hashCode())) * 31);
    }

    @Override // defpackage.t52
    public final boolean isNullable() {
        return this.b;
    }

    public final String toString() {
        return "Parameterized(jClass=" + this.a + ", isNullable=" + this.b + ", introspection=" + this.c + ", params=" + this.d + ")";
    }
}
