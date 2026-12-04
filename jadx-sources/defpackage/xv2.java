package defpackage;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xv2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final zv2 h;
    public final Drawable i;
    public final Integer j;
    public final Integer k;
    public final Integer l;
    public final Integer m;
    public final String n;
    public final aw2 o;
    public final boolean p;

    public xv2(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, zv2 zv2Var, Drawable drawable, Integer num, Integer num2, Integer num3, Integer num4, String str6, aw2 aw2Var, boolean z3) {
        zv2Var.getClass();
        aw2Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
        this.g = z2;
        this.h = zv2Var;
        this.i = drawable;
        this.j = num;
        this.k = num2;
        this.l = num3;
        this.m = num4;
        this.n = str6;
        this.o = aw2Var;
        this.p = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xv2)) {
            return false;
        }
        xv2 xv2Var = (xv2) obj;
        return this.a.equals(xv2Var.a) && a21.h(this.b, xv2Var.b) && a21.h(this.c, xv2Var.c) && a21.h(this.d, xv2Var.d) && a21.h(this.e, xv2Var.e) && this.f == xv2Var.f && this.g == xv2Var.g && this.h == xv2Var.h && a21.h(this.i, xv2Var.i) && a21.h(this.j, xv2Var.j) && a21.h(this.k, xv2Var.k) && a21.h(this.l, xv2Var.l) && a21.h(this.m, xv2Var.m) && a21.h(this.n, xv2Var.n) && this.o == xv2Var.o && this.p == xv2Var.p;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int hashCode5 = (this.h.hashCode() + jv1.b(jv1.b((hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f), 31, this.g)) * 31;
        Drawable drawable = this.i;
        int hashCode6 = (hashCode5 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Integer num = this.j;
        int hashCode7 = (hashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.k;
        int hashCode8 = (hashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.l;
        int hashCode9 = (hashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.m;
        int hashCode10 = (hashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.n;
        int hashCode11 = str5 != null ? str5.hashCode() : 0;
        return Boolean.hashCode(this.p) + ((this.o.hashCode() + ((hashCode10 + hashCode11) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder h = jv1.h("StackHeaderToolbarMenuItemConfig(id=", this.a, ", title=", this.b, ", titleCondensed=");
        h.append(this.c);
        h.append(", tooltipText=");
        h.append(this.d);
        h.append(", accessibilityLabel=");
        h.append(this.e);
        h.append(", hidden=");
        h.append(this.f);
        h.append(", disabled=");
        h.append(this.g);
        h.append(", showAsAction=");
        h.append(this.h);
        h.append(", icon=");
        h.append(this.i);
        h.append(", iconTintColorNormal=");
        h.append(this.j);
        h.append(", iconTintColorPressed=");
        h.append(this.k);
        h.append(", iconTintColorFocused=");
        h.append(this.l);
        h.append(", iconTintColorDisabled=");
        h.append(this.m);
        h.append(", groupId=");
        h.append(this.n);
        h.append(", itemType=");
        h.append(this.o);
        h.append(", initialToggleState=");
        h.append(this.p);
        h.append(")");
        return h.toString();
    }
}
