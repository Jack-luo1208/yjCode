package defpackage;

import android.content.Context;
import android.graphics.Color;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ct extends l5 {
    public final yp1 e;
    public final ReactApplicationContext f;
    public int g;
    public int h;
    public int i;
    public int j;
    public ReadableMap k;
    public boolean l;

    public ct(ReadableMap readableMap, yp1 yp1Var, ReactApplicationContext reactApplicationContext) {
        this.e = yp1Var;
        this.f = reactApplicationContext;
        f(readableMap);
    }

    @Override // defpackage.l5
    public final String c() {
        int i = this.d;
        int i2 = this.g;
        int i3 = this.h;
        int i4 = this.i;
        int i5 = this.j;
        StringBuilder p = st2.p("ColorAnimatedNode[", i, "]: r: ", i2, "  g: ");
        p.append(i3);
        p.append(" b: ");
        p.append(i4);
        p.append(" a: ");
        p.append(i5);
        return p.toString();
    }

    public final int e() {
        g();
        int i = this.g;
        yp1 yp1Var = this.e;
        sa3 sa3Var = (sa3) yp1Var.i(i);
        sa3 sa3Var2 = (sa3) yp1Var.i(this.h);
        sa3 sa3Var3 = (sa3) yp1Var.i(this.i);
        sa3 sa3Var4 = (sa3) yp1Var.i(this.j);
        return (Math.max(0, Math.min(255, jo0.W((sa3Var4 != null ? sa3Var4.e : 0.0d) * 255.0d))) << 24) | (Math.max(0, Math.min(255, jo0.W(sa3Var != null ? sa3Var.e : 0.0d))) << 16) | (Math.max(0, Math.min(255, jo0.W(sa3Var2 != null ? sa3Var2.e : 0.0d))) << 8) | Math.max(0, Math.min(255, jo0.W(sa3Var3 != null ? sa3Var3.e : 0.0d)));
    }

    public final void f(ReadableMap readableMap) {
        this.g = readableMap.getInt("r");
        this.h = readableMap.getInt("g");
        this.i = readableMap.getInt("b");
        this.j = readableMap.getInt("a");
        this.k = readableMap.getMap("nativeColor");
        this.l = false;
        g();
    }

    public final void g() {
        Integer color;
        if (this.k == null || this.l) {
            return;
        }
        Context currentActivity = this.f.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = tx2.D(this);
        }
        if (currentActivity == null || (color = ColorPropConverter.getColor(this.k, currentActivity)) == null) {
            return;
        }
        int intValue = color.intValue();
        int i = this.g;
        yp1 yp1Var = this.e;
        sa3 sa3Var = (sa3) yp1Var.i(i);
        sa3 sa3Var2 = (sa3) yp1Var.i(this.h);
        sa3 sa3Var3 = (sa3) yp1Var.i(this.i);
        sa3 sa3Var4 = (sa3) yp1Var.i(this.j);
        if (sa3Var != null) {
            sa3Var.e = Color.red(intValue);
        }
        if (sa3Var2 != null) {
            sa3Var2.e = Color.green(intValue);
        }
        if (sa3Var3 != null) {
            sa3Var3.e = Color.blue(intValue);
        }
        if (sa3Var4 != null) {
            sa3Var4.e = Color.alpha(intValue) / 255.0d;
        }
        this.l = true;
    }
}
