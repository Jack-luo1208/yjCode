package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vv1 {
    public final boolean a;
    public final List b;

    public vv1(boolean z, List list) {
        list.getClass();
        this.a = z;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vv1)) {
            return false;
        }
        vv1 vv1Var = (vv1) obj;
        return this.a == vv1Var.a && a21.h(this.b, vv1Var.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31;
    }

    public final String toString() {
        return "ParameterizedKey(isNullable=" + this.a + ", parameters=" + this.b + ", introspection=null)";
    }
}
