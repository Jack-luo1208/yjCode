package defpackage;

import java.util.Collection;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j31 {
    public final gt1 a;
    public final Collection b;
    public final boolean c;

    public j31(gt1 gt1Var, Collection collection) {
        this(gt1Var, collection, gt1Var.a == ft1.j);
    }

    public j31(gt1 gt1Var, Collection collection, boolean z) {
        collection.getClass();
        this.a = gt1Var;
        this.b = collection;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j31)) {
            return false;
        }
        j31 j31Var = (j31) obj;
        return a21.h(this.a, j31Var.a) && a21.h(this.b, j31Var.b) && this.c == j31Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.a + ", qualifierApplicabilityTypes=" + this.b + ", definitelyNotNull=" + this.c + ')';
    }
}
