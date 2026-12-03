package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oi {
    public df1 a;
    public df1 b;
    public df1 c;
    public df1 d;
    public df1 e;
    public df1 f;
    public df1 g;
    public df1 h;
    public df1 i;
    public df1 j;
    public df1 k;
    public df1 l;
    public df1 m;

    public static hu a(rx rxVar, rx rxVar2, rx rxVar3, rx rxVar4, float f, float f2) {
        float f3 = rxVar.b;
        float f4 = rxVar3.b;
        float f5 = f3 + f4;
        float f6 = rxVar.a;
        float f7 = rxVar2.a;
        float f8 = f6 + f7;
        float f9 = rxVar2.b;
        float f10 = rxVar4.b;
        float f11 = f9 + f10;
        float f12 = rxVar3.a;
        float f13 = rxVar4.a;
        float f14 = f12 + f13;
        float min = f5 > 0.0f ? Math.min(f2 / f5, 1.0f) : 0.0f;
        float min2 = f8 > 0.0f ? Math.min(f / f8, 1.0f) : 0.0f;
        float min3 = f11 > 0.0f ? Math.min(f2 / f11, 1.0f) : 0.0f;
        float min4 = f14 > 0.0f ? Math.min(f / f14, 1.0f) : 0.0f;
        return new hu(new rx(Math.min(min2, min) * f6, Math.min(min2, min) * f3), new rx(Math.min(min3, min2) * f7, Math.min(min3, min2) * f9), new rx(Math.min(min4, min) * f12, Math.min(min4, min) * f4), new rx(Math.min(min4, min3) * f13, Math.min(min4, min3) * f10));
    }

    public final boolean b() {
        return (this.a == null && this.b == null && this.c == null && this.d == null && this.e == null && this.f == null && this.g == null && this.h == null && this.i == null && this.j == null && this.k == null && this.l == null && this.m == null) ? false : true;
    }

    public final hu c(int i, Context context, float f, float f2) {
        context.getClass();
        rx rxVar = new rx(0.0f, 0.0f);
        if (i == 0) {
            df1 df1Var = this.j;
            if (df1Var == null && (df1Var = this.f) == null && (df1Var = this.b) == null) {
                df1Var = this.a;
            }
            rx rxVar2 = df1Var != null ? new rx(df1Var, f, f2) : rxVar;
            df1 df1Var2 = this.k;
            if (df1Var2 == null && (df1Var2 = this.g) == null && (df1Var2 = this.c) == null) {
                df1Var2 = this.a;
            }
            rx rxVar3 = df1Var2 != null ? new rx(df1Var2, f, f2) : rxVar;
            df1 df1Var3 = this.l;
            if (df1Var3 == null && (df1Var3 = this.h) == null && (df1Var3 = this.d) == null) {
                df1Var3 = this.a;
            }
            rx rxVar4 = df1Var3 != null ? new rx(df1Var3, f, f2) : rxVar;
            df1 df1Var4 = this.m;
            if (df1Var4 == null && (df1Var4 = this.i) == null && (df1Var4 = this.e) == null) {
                df1Var4 = this.a;
            }
            if (df1Var4 != null) {
                rxVar = new rx(df1Var4, f, f2);
            }
            return a(rxVar2, rxVar3, rxVar4, rxVar, f, f2);
        }
        if (i != 1) {
            ya.i("Expected?.resolved layout direction");
            return null;
        }
        boolean z = context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true);
        df1 df1Var5 = this.k;
        if (z) {
            if (df1Var5 == null && (df1Var5 = this.g) == null && (df1Var5 = this.c) == null) {
                df1Var5 = this.a;
            }
            rx rxVar5 = df1Var5 != null ? new rx(df1Var5, f, f2) : rxVar;
            df1 df1Var6 = this.j;
            if (df1Var6 == null && (df1Var6 = this.f) == null && (df1Var6 = this.b) == null) {
                df1Var6 = this.a;
            }
            rx rxVar6 = df1Var6 != null ? new rx(df1Var6, f, f2) : rxVar;
            df1 df1Var7 = this.m;
            if (df1Var7 == null && (df1Var7 = this.i) == null && (df1Var7 = this.e) == null) {
                df1Var7 = this.a;
            }
            rx rxVar7 = df1Var7 != null ? new rx(df1Var7, f, f2) : rxVar;
            df1 df1Var8 = this.l;
            if (df1Var8 == null && (df1Var8 = this.h) == null && (df1Var8 = this.d) == null) {
                df1Var8 = this.a;
            }
            if (df1Var8 != null) {
                rxVar = new rx(df1Var8, f, f2);
            }
            return a(rxVar5, rxVar6, rxVar7, rxVar, f, f2);
        }
        if (df1Var5 == null && (df1Var5 = this.g) == null && (df1Var5 = this.b) == null) {
            df1Var5 = this.a;
        }
        rx rxVar8 = df1Var5 != null ? new rx(df1Var5, f, f2) : rxVar;
        df1 df1Var9 = this.j;
        if (df1Var9 == null && (df1Var9 = this.f) == null && (df1Var9 = this.c) == null) {
            df1Var9 = this.a;
        }
        rx rxVar9 = df1Var9 != null ? new rx(df1Var9, f, f2) : rxVar;
        df1 df1Var10 = this.m;
        if (df1Var10 == null && (df1Var10 = this.h) == null && (df1Var10 = this.d) == null) {
            df1Var10 = this.a;
        }
        rx rxVar10 = df1Var10 != null ? new rx(df1Var10, f, f2) : rxVar;
        df1 df1Var11 = this.l;
        if (df1Var11 == null && (df1Var11 = this.i) == null && (df1Var11 = this.e) == null) {
            df1Var11 = this.a;
        }
        if (df1Var11 != null) {
            rxVar = new rx(df1Var11, f, f2);
        }
        return a(rxVar8, rxVar9, rxVar10, rxVar, f, f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oi)) {
            return false;
        }
        oi oiVar = (oi) obj;
        return a21.h(this.a, oiVar.a) && a21.h(this.b, oiVar.b) && a21.h(this.c, oiVar.c) && a21.h(this.d, oiVar.d) && a21.h(this.e, oiVar.e) && a21.h(this.f, oiVar.f) && a21.h(this.g, oiVar.g) && a21.h(this.h, oiVar.h) && a21.h(this.i, oiVar.i) && a21.h(this.j, oiVar.j) && a21.h(this.k, oiVar.k) && a21.h(this.l, oiVar.l) && a21.h(this.m, oiVar.m);
    }

    public final int hashCode() {
        df1 df1Var = this.a;
        int hashCode = (df1Var == null ? 0 : df1Var.hashCode()) * 31;
        df1 df1Var2 = this.b;
        int hashCode2 = (hashCode + (df1Var2 == null ? 0 : df1Var2.hashCode())) * 31;
        df1 df1Var3 = this.c;
        int hashCode3 = (hashCode2 + (df1Var3 == null ? 0 : df1Var3.hashCode())) * 31;
        df1 df1Var4 = this.d;
        int hashCode4 = (hashCode3 + (df1Var4 == null ? 0 : df1Var4.hashCode())) * 31;
        df1 df1Var5 = this.e;
        int hashCode5 = (hashCode4 + (df1Var5 == null ? 0 : df1Var5.hashCode())) * 31;
        df1 df1Var6 = this.f;
        int hashCode6 = (hashCode5 + (df1Var6 == null ? 0 : df1Var6.hashCode())) * 31;
        df1 df1Var7 = this.g;
        int hashCode7 = (hashCode6 + (df1Var7 == null ? 0 : df1Var7.hashCode())) * 31;
        df1 df1Var8 = this.h;
        int hashCode8 = (hashCode7 + (df1Var8 == null ? 0 : df1Var8.hashCode())) * 31;
        df1 df1Var9 = this.i;
        int hashCode9 = (hashCode8 + (df1Var9 == null ? 0 : df1Var9.hashCode())) * 31;
        df1 df1Var10 = this.j;
        int hashCode10 = (hashCode9 + (df1Var10 == null ? 0 : df1Var10.hashCode())) * 31;
        df1 df1Var11 = this.k;
        int hashCode11 = (hashCode10 + (df1Var11 == null ? 0 : df1Var11.hashCode())) * 31;
        df1 df1Var12 = this.l;
        int hashCode12 = (hashCode11 + (df1Var12 == null ? 0 : df1Var12.hashCode())) * 31;
        df1 df1Var13 = this.m;
        return hashCode12 + (df1Var13 != null ? df1Var13.hashCode() : 0);
    }

    public final String toString() {
        return "BorderRadiusStyle(uniform=" + this.a + ", topLeft=" + this.b + ", topRight=" + this.c + ", bottomLeft=" + this.d + ", bottomRight=" + this.e + ", topStart=" + this.f + ", topEnd=" + this.g + ", bottomStart=" + this.h + ", bottomEnd=" + this.i + ", startStart=" + this.j + ", startEnd=" + this.k + ", endStart=" + this.l + ", endEnd=" + this.m + ")";
    }
}
