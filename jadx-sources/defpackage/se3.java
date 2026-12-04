package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class se3 {
    public static final ue3 a;
    public static final so b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            a = new ve3();
        } else {
            a = new ue3();
        }
        b = new so(Float.class, "translationAlpha", 6);
        new so(Rect.class, "clipBounds", 7);
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        a.G0(view, i, i2, i3, i4);
    }

    public static void b(View view, int i) {
        a.H0(view, i);
    }
}
