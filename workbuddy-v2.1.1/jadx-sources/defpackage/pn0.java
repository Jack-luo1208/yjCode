package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pn0 {
    public final boolean a;
    public final List b;
    public final boolean c;
    public final int d;
    public final float e;
    public final Integer f;

    public pn0(boolean z, List list, boolean z2, int i, float f, Integer num) {
        list.getClass();
        this.a = z;
        this.b = list;
        this.c = z2;
        this.d = i;
        this.e = f;
        this.f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pn0)) {
            return false;
        }
        pn0 pn0Var = (pn0) obj;
        return this.a == pn0Var.a && a21.h(this.b, pn0Var.b) && this.c == pn0Var.c && this.d == pn0Var.d && Float.compare(this.e, pn0Var.e) == 0 && a21.h(this.f, pn0Var.f);
    }

    public final int hashCode() {
        int hashCode = (Float.hashCode(this.e) + st2.b(this.d, jv1.b((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31, this.c), 31)) * 31;
        Integer num = this.f;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "FormSheetConfig(isOpen=" + this.a + ", detents=" + this.b + ", prefersGrabberVisible=" + this.c + ", initialDetentIndex=" + this.d + ", preferredCornerRadius=" + this.e + ", nativeContainerBackgroundColor=" + this.f + ")";
    }
}
