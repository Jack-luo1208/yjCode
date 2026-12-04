package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vv2 {
    public static final vv2 d;
    public final Map a;
    public final Map b;
    public final Map c;

    static {
        ad0 ad0Var = ad0.h;
        d = new vv2(ad0Var, ad0Var, ad0Var);
    }

    public vv2(Map map, Map map2, Map map3) {
        this.a = map;
        this.b = map2;
        this.c = map3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vv2)) {
            return false;
        }
        vv2 vv2Var = (vv2) obj;
        return this.a.equals(vv2Var.a) && this.b.equals(vv2Var.b) && this.c.equals(vv2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "StackHeaderToolbarMenuGroupMetadata(itemGroupMap=" + this.a + ", groupSingleSelection=" + this.b + ", groupMemberItems=" + this.c + ")";
    }
}
