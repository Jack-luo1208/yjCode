package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class je1 {
    public final ed1 a;
    public final List b;
    public final ArrayList c;
    public final List d;

    public je1(ed1 ed1Var, List list, ArrayList arrayList, List list2) {
        this.a = ed1Var;
        this.b = list;
        this.c = arrayList;
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof je1)) {
            return false;
        }
        je1 je1Var = (je1) obj;
        return this.a.equals(je1Var.a) && this.b.equals(je1Var.b) && this.c.equals(je1Var.c) && this.d.equals(je1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jv1.b((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 961)) * 31)) * 31, 31, false);
    }

    public final String toString() {
        return "MethodSignatureData(returnType=" + this.a + ", receiverType=null, valueParameters=" + this.b + ", typeParameters=" + this.c + ", hasStableParameterNames=false, errors=" + this.d + ')';
    }
}
