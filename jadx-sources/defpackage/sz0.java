package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sz0 implements sy2 {
    public final ArrayList a;

    public sz0(ArrayList arrayList) {
        aq1.m("List of suppliers is empty!", !arrayList.isEmpty());
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sz0) {
            return wu1.s(this.a, ((sz0) obj).a);
        }
        return false;
    }

    @Override // defpackage.sy2
    public final Object get() {
        return new rz0(this);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        rz Q = wu1.Q(this);
        Q.o("list", this.a);
        return Q.toString();
    }
}
