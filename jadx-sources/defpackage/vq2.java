package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vq2 {
    public ir0 a = new gk2();
    public ir0 b = new gk2();
    public ir0 c = new gk2();
    public ir0 d = new gk2();
    public sx e = new i(0.0f);
    public sx f = new i(0.0f);
    public sx g = new i(0.0f);
    public sx h = new i(0.0f);
    public nb0 i;
    public nb0 j;
    public nb0 k;
    public nb0 l;

    public vq2() {
        int i = 0;
        this.i = new nb0(i);
        this.j = new nb0(i);
        this.k = new nb0(i);
        this.l = new nb0(i);
    }

    public static uq2 a(Context context, int i, int i2) {
        return b(context, i, i2, new i(0.0f));
    }

    public static uq2 b(Context context, int i, int i2, i iVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i2, true);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(a42.G);
        try {
            int i3 = obtainStyledAttributes.getInt(0, 0);
            int i4 = obtainStyledAttributes.getInt(3, i3);
            int i5 = obtainStyledAttributes.getInt(4, i3);
            int i6 = obtainStyledAttributes.getInt(2, i3);
            int i7 = obtainStyledAttributes.getInt(1, i3);
            sx d = d(obtainStyledAttributes, 5, iVar);
            sx d2 = d(obtainStyledAttributes, 8, d);
            sx d3 = d(obtainStyledAttributes, 9, d);
            sx d4 = d(obtainStyledAttributes, 7, d);
            sx d5 = d(obtainStyledAttributes, 6, d);
            uq2 uq2Var = new uq2();
            uq2Var.a = n20.n(i4);
            uq2Var.e = d2;
            uq2Var.b = n20.n(i5);
            uq2Var.f = d3;
            uq2Var.c = n20.n(i6);
            uq2Var.g = d4;
            uq2Var.d = n20.n(i7);
            uq2Var.h = d5;
            return uq2Var;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static uq2 c(Context context, AttributeSet attributeSet, int i, int i2) {
        i iVar = new i(0.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a42.x, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, iVar);
    }

    public static sx d(TypedArray typedArray, int i, sx sxVar) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue != null) {
            int i2 = peekValue.type;
            if (i2 == 5) {
                return new i(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new ih2(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return sxVar;
    }

    public final boolean e() {
        return (this.b instanceof gk2) && (this.a instanceof gk2) && (this.c instanceof gk2) && (this.d instanceof gk2);
    }

    public final boolean f(RectF rectF) {
        boolean z = this.l.getClass().equals(nb0.class) && this.j.getClass().equals(nb0.class) && this.i.getClass().equals(nb0.class) && this.k.getClass().equals(nb0.class);
        float a = this.e.a(rectF);
        return z && ((this.f.a(rectF) > a ? 1 : (this.f.a(rectF) == a ? 0 : -1)) == 0 && (this.h.a(rectF) > a ? 1 : (this.h.a(rectF) == a ? 0 : -1)) == 0 && (this.g.a(rectF) > a ? 1 : (this.g.a(rectF) == a ? 0 : -1)) == 0) && e();
    }

    public final uq2 g() {
        uq2 uq2Var = new uq2();
        uq2Var.a = this.a;
        uq2Var.b = this.b;
        uq2Var.c = this.c;
        uq2Var.d = this.d;
        uq2Var.e = this.e;
        uq2Var.f = this.f;
        uq2Var.g = this.g;
        uq2Var.h = this.h;
        uq2Var.i = this.i;
        uq2Var.j = this.j;
        uq2Var.k = this.k;
        uq2Var.l = this.l;
        return uq2Var;
    }

    public final String toString() {
        return "[" + this.e + ", " + this.f + ", " + this.g + ", " + this.h + "]";
    }
}
