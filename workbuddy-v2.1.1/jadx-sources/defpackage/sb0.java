package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.Color;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sb0 {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public sb0(Context context) {
        boolean k0 = pa3.k0(context, R.attr.elevationOverlayEnabled, false);
        int p = ij.p(context, R.attr.elevationOverlayColor, 0);
        int p2 = ij.p(context, R.attr.elevationOverlayAccentColor, 0);
        int p3 = ij.p(context, R.attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = k0;
        this.b = p;
        this.c = p2;
        this.d = p3;
        this.e = f2;
    }

    public final int a(int i, float f2) {
        int i2;
        if (!this.a || ot.e(i, 255) != this.d) {
            return i;
        }
        float min = (this.e <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / r1)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int alpha = Color.alpha(i);
        int B = ij.B(ot.e(i, 255), this.b, min);
        if (min > 0.0f && (i2 = this.c) != 0) {
            B = ot.c(ot.e(i2, f), B);
        }
        return ot.e(B, alpha);
    }
}
