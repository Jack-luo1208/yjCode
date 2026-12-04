package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rv2 {
    public final mv2 a;
    public final mv2 b;
    public final mv2 c;
    public final mv2 d;
    public final Boolean e;
    public final Boolean f;
    public final zv2 g;
    public final mv2 h;
    public final mv2 i;
    public final mv2 j;
    public final mv2 k;
    public final mv2 l;
    public final Boolean m;
    public final mv2 n;

    public rv2(mv2 mv2Var, mv2 mv2Var2, mv2 mv2Var3, mv2 mv2Var4, Boolean bool, Boolean bool2, zv2 zv2Var, mv2 mv2Var5, mv2 mv2Var6, mv2 mv2Var7, mv2 mv2Var8, mv2 mv2Var9, Boolean bool3, mv2 mv2Var10) {
        this.a = mv2Var;
        this.b = mv2Var2;
        this.c = mv2Var3;
        this.d = mv2Var4;
        this.e = bool;
        this.f = bool2;
        this.g = zv2Var;
        this.h = mv2Var5;
        this.i = mv2Var6;
        this.j = mv2Var7;
        this.k = mv2Var8;
        this.l = mv2Var9;
        this.m = bool3;
        this.n = mv2Var10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rv2)) {
            return false;
        }
        rv2 rv2Var = (rv2) obj;
        return a21.h(this.a, rv2Var.a) && a21.h(this.b, rv2Var.b) && a21.h(this.c, rv2Var.c) && a21.h(this.d, rv2Var.d) && a21.h(this.e, rv2Var.e) && a21.h(this.f, rv2Var.f) && this.g == rv2Var.g && a21.h(this.h, rv2Var.h) && a21.h(this.i, rv2Var.i) && a21.h(this.j, rv2Var.j) && a21.h(this.k, rv2Var.k) && a21.h(this.l, rv2Var.l) && a21.h(this.m, rv2Var.m) && a21.h(this.n, rv2Var.n);
    }

    public final int hashCode() {
        mv2 mv2Var = this.a;
        int hashCode = (mv2Var == null ? 0 : mv2Var.hashCode()) * 31;
        mv2 mv2Var2 = this.b;
        int hashCode2 = (hashCode + (mv2Var2 == null ? 0 : mv2Var2.hashCode())) * 31;
        mv2 mv2Var3 = this.c;
        int hashCode3 = (hashCode2 + (mv2Var3 == null ? 0 : mv2Var3.hashCode())) * 31;
        mv2 mv2Var4 = this.d;
        int hashCode4 = (hashCode3 + (mv2Var4 == null ? 0 : mv2Var4.hashCode())) * 31;
        Boolean bool = this.e;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f;
        int hashCode6 = (hashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        zv2 zv2Var = this.g;
        int hashCode7 = (hashCode6 + (zv2Var == null ? 0 : zv2Var.hashCode())) * 31;
        mv2 mv2Var5 = this.h;
        int hashCode8 = (hashCode7 + (mv2Var5 == null ? 0 : mv2Var5.hashCode())) * 31;
        mv2 mv2Var6 = this.i;
        int hashCode9 = (hashCode8 + (mv2Var6 == null ? 0 : mv2Var6.hashCode())) * 31;
        mv2 mv2Var7 = this.j;
        int hashCode10 = (hashCode9 + (mv2Var7 == null ? 0 : mv2Var7.hashCode())) * 31;
        mv2 mv2Var8 = this.k;
        int hashCode11 = (hashCode10 + (mv2Var8 == null ? 0 : mv2Var8.hashCode())) * 31;
        mv2 mv2Var9 = this.l;
        int hashCode12 = (hashCode11 + (mv2Var9 == null ? 0 : mv2Var9.hashCode())) * 31;
        Boolean bool3 = this.m;
        int hashCode13 = (hashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        mv2 mv2Var10 = this.n;
        return hashCode13 + (mv2Var10 != null ? mv2Var10.hashCode() : 0);
    }

    public final String toString() {
        return "StackHeaderToolbarMenuElementOptions(title=" + this.a + ", titleCondensed=" + this.b + ", tooltipText=" + this.c + ", accessibilityLabel=" + this.d + ", hidden=" + this.e + ", disabled=" + this.f + ", showAsAction=" + this.g + ", icon=" + this.h + ", iconTintColorNormal=" + this.i + ", iconTintColorPressed=" + this.j + ", iconTintColorFocused=" + this.k + ", iconTintColorDisabled=" + this.l + ", checked=" + this.m + ", menuTitle=" + this.n + ")";
    }
}
