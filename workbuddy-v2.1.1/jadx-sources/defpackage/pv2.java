package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pv2 implements qv2 {
    public final xv2 a;
    public final nv2 b;
    public final String c;

    public pv2(xv2 xv2Var, nv2 nv2Var, String str) {
        this.a = xv2Var;
        this.b = nv2Var;
        this.c = str;
    }

    public static pv2 a(pv2 pv2Var, xv2 xv2Var, nv2 nv2Var, int i) {
        if ((i & 1) != 0) {
            xv2Var = pv2Var.a;
        }
        if ((i & 2) != 0) {
            nv2Var = pv2Var.b;
        }
        return new pv2(xv2Var, nv2Var, pv2Var.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pv2)) {
            return false;
        }
        pv2 pv2Var = (pv2) obj;
        return this.a.equals(pv2Var.a) && this.b.equals(pv2Var.b) && a21.h(this.c, pv2Var.c);
    }

    @Override // defpackage.qv2
    public final xv2 getItem() {
        return this.a;
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Submenu(item=");
        sb.append(this.a);
        sb.append(", menu=");
        sb.append(this.b);
        sb.append(", menuTitle=");
        return st2.o(sb, this.c, ")");
    }
}
