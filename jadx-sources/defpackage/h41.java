package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h41 {
    public final s73 a;
    public final i41 b;
    public final boolean c;
    public final boolean d;
    public final Set e;
    public final ks2 f;

    public h41(s73 s73Var, i41 i41Var, boolean z, boolean z2, Set set, ks2 ks2Var) {
        this.a = s73Var;
        this.b = i41Var;
        this.c = z;
        this.d = z2;
        this.e = set;
        this.f = ks2Var;
    }

    public /* synthetic */ h41(s73 s73Var, boolean z, boolean z2, Set set, int i) {
        this(s73Var, i41.h, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : set, null);
    }

    public static h41 a(h41 h41Var, i41 i41Var, boolean z, Set set, ks2 ks2Var, int i) {
        s73 s73Var = h41Var.a;
        if ((i & 2) != 0) {
            i41Var = h41Var.b;
        }
        i41 i41Var2 = i41Var;
        if ((i & 4) != 0) {
            z = h41Var.c;
        }
        boolean z2 = z;
        boolean z3 = h41Var.d;
        if ((i & 16) != 0) {
            set = h41Var.e;
        }
        Set set2 = set;
        if ((i & 32) != 0) {
            ks2Var = h41Var.f;
        }
        h41Var.getClass();
        s73Var.getClass();
        i41Var2.getClass();
        return new h41(s73Var, i41Var2, z2, z3, set2, ks2Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h41)) {
            return false;
        }
        h41 h41Var = (h41) obj;
        return a21.h(h41Var.f, this.f) && h41Var.a == this.a && h41Var.b == this.b && h41Var.c == this.c && h41Var.d == this.d;
    }

    public final int hashCode() {
        ks2 ks2Var = this.f;
        int hashCode = ks2Var != null ? ks2Var.hashCode() : 0;
        int hashCode2 = this.a.hashCode() + (hashCode * 31) + hashCode;
        int hashCode3 = this.b.hashCode() + (hashCode2 * 31) + hashCode2;
        int i = (hashCode3 * 31) + (this.c ? 1 : 0) + hashCode3;
        return (i * 31) + (this.d ? 1 : 0) + i;
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.a + ", flexibility=" + this.b + ", isRaw=" + this.c + ", isForAnnotationParameter=" + this.d + ", visitedTypeParameters=" + this.e + ", defaultType=" + this.f + ')';
    }
}
