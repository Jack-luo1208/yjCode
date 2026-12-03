package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nv2 {
    public final List a;
    public final List b;

    public nv2(List list, List list2) {
        list2.getClass();
        this.a = list;
        this.b = list2;
    }

    public static nv2 a(nv2 nv2Var, List list) {
        List list2 = nv2Var.a;
        list.getClass();
        return new nv2(list2, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00cf A[LOOP:0: B:2:0x0009->B:13:0x00cf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00c2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List b(java.util.List r25, java.lang.String r26, android.graphics.drawable.Drawable r27) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv2.b(java.util.List, java.lang.String, android.graphics.drawable.Drawable):java.util.List");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nv2)) {
            return false;
        }
        nv2 nv2Var = (nv2) obj;
        return this.a.equals(nv2Var.a) && a21.h(this.b, nv2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StackHeaderToolbarMenuConfig(groups=" + this.a + ", children=" + this.b + ")";
    }
}
