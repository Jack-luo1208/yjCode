package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oq1 {
    public final boolean a;
    public final boolean b;
    public final qq1 c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final Boolean g;

    public oq1(boolean z, boolean z2, qq1 qq1Var, String str) {
        qz2 qz2Var = uq1.Z;
        Boolean bool = Boolean.TRUE;
        this.a = z;
        this.b = z2;
        this.c = qq1Var;
        this.d = str;
        this.e = true;
        this.f = true;
        this.g = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oq1)) {
            return false;
        }
        oq1 oq1Var = (oq1) obj;
        return this.a == oq1Var.a && this.b == oq1Var.b && a21.h(this.c, oq1Var.c) && a21.h(this.d, oq1Var.d) && this.e == oq1Var.e && this.f == oq1Var.f && a21.h(this.g, oq1Var.g);
    }

    public final int hashCode() {
        int b = jv1.b(Boolean.hashCode(this.a) * 31, 31, this.b);
        qq1 qq1Var = this.c;
        int hashCode = (b + (qq1Var == null ? 0 : qq1Var.hashCode())) * 31;
        String str = this.d;
        int b2 = jv1.b(jv1.b(jv1.b((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, false), 31, this.e), 31, this.f);
        Boolean bool = this.g;
        return b2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "Config(enabled=" + this.a + ", shouldCancelWhenOutside=" + this.b + ", hitSlop=" + this.c + ", testID=" + this.d + ", shouldActivateOnStart=false, disallowInterruption=" + this.e + ", yieldsToContinuousGestures=" + this.f + ", delaysChildPressedState=" + this.g + ")";
    }
}
