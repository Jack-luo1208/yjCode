package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c03 {
    public final Integer a;
    public final Integer b;
    public final String c;
    public final n21 d;
    public final n21 e;
    public final n21 f;
    public final n21 g;
    public final Float h;
    public final Integer i;
    public final Boolean j;
    public final Float k;
    public final Float l;
    public final String m;
    public final Float n;
    public final Float o;
    public final String p;
    public final String q;
    public final Integer r;
    public final Integer s;

    public c03(Integer num, Integer num2, String str, n21 n21Var, n21 n21Var2, n21 n21Var3, n21 n21Var4, Float f, Integer num3, Boolean bool, Float f2, Float f3, String str2, Float f4, Float f5, String str3, String str4, Integer num4, Integer num5) {
        this.a = num;
        this.b = num2;
        this.c = str;
        this.d = n21Var;
        this.e = n21Var2;
        this.f = n21Var3;
        this.g = n21Var4;
        this.h = f;
        this.i = num3;
        this.j = bool;
        this.k = f2;
        this.l = f3;
        this.m = str2;
        this.n = f4;
        this.o = f5;
        this.p = str3;
        this.q = str4;
        this.r = num4;
        this.s = num5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c03)) {
            return false;
        }
        c03 c03Var = (c03) obj;
        return a21.h(this.a, c03Var.a) && a21.h(this.b, c03Var.b) && a21.h(this.c, c03Var.c) && a21.h(this.d, c03Var.d) && a21.h(this.e, c03Var.e) && a21.h(this.f, c03Var.f) && a21.h(this.g, c03Var.g) && a21.h(this.h, c03Var.h) && a21.h(this.i, c03Var.i) && a21.h(this.j, c03Var.j) && a21.h(this.k, c03Var.k) && a21.h(this.l, c03Var.l) && a21.h(this.m, c03Var.m) && a21.h(this.n, c03Var.n) && a21.h(this.o, c03Var.o) && a21.h(this.p, c03Var.p) && a21.h(this.q, c03Var.q) && a21.h(this.r, c03Var.r) && a21.h(this.s, c03Var.s);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.c;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        n21 n21Var = this.d;
        int hashCode4 = (hashCode3 + (n21Var == null ? 0 : n21Var.hashCode())) * 31;
        n21 n21Var2 = this.e;
        int hashCode5 = (hashCode4 + (n21Var2 == null ? 0 : n21Var2.hashCode())) * 31;
        n21 n21Var3 = this.f;
        int hashCode6 = (hashCode5 + (n21Var3 == null ? 0 : n21Var3.hashCode())) * 31;
        n21 n21Var4 = this.g;
        int hashCode7 = (hashCode6 + (n21Var4 == null ? 0 : n21Var4.hashCode())) * 31;
        Float f = this.h;
        int hashCode8 = (hashCode7 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num3 = this.i;
        int hashCode9 = (hashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.j;
        int hashCode10 = (hashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f2 = this.k;
        int hashCode11 = (hashCode10 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.l;
        int hashCode12 = (hashCode11 + (f3 == null ? 0 : f3.hashCode())) * 31;
        String str2 = this.m;
        int hashCode13 = (hashCode12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f4 = this.n;
        int hashCode14 = (hashCode13 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.o;
        int hashCode15 = (hashCode14 + (f5 == null ? 0 : f5.hashCode())) * 31;
        String str3 = this.p;
        int hashCode16 = (hashCode15 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.q;
        int hashCode17 = (hashCode16 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.r;
        int hashCode18 = (hashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.s;
        return hashCode18 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        return "TabsAppearance(tabBarBackgroundColor=" + this.a + ", tabBarItemRippleColor=" + this.b + ", tabBarItemLabelVisibilityMode=" + this.c + ", normal=" + this.d + ", selected=" + this.e + ", focused=" + this.f + ", disabled=" + this.g + ", tabBarItemIconSize=" + this.h + ", tabBarItemActiveIndicatorColor=" + this.i + ", tabBarItemActiveIndicatorEnabled=" + this.j + ", tabBarItemActiveIndicatorWidth=" + this.k + ", tabBarItemActiveIndicatorHeight=" + this.l + ", tabBarItemTitleFontFamily=" + this.m + ", tabBarItemTitleSmallLabelFontSize=" + this.n + ", tabBarItemTitleLargeLabelFontSize=" + this.o + ", tabBarItemTitleFontWeight=" + this.p + ", tabBarItemTitleFontStyle=" + this.q + ", tabBarItemBadgeBackgroundColor=" + this.r + ", tabBarItemBadgeTextColor=" + this.s + ")";
    }
}
