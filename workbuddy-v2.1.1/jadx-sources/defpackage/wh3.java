package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wh3 {
    public static final wh3 b;
    public final sh3 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = qh3.w;
        } else if (i >= 30) {
            b = oh3.v;
        } else {
            b = sh3.b;
        }
    }

    public wh3() {
        this.a = new sh3(this);
    }

    public wh3(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new rh3(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new qh3(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new ph3(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new oh3(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new nh3(this, windowInsets);
        } else if (i >= 28) {
            this.a = new mh3(this, windowInsets);
        } else {
            this.a = new lh3(this, windowInsets);
        }
    }

    public static m01 e(m01 m01Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, m01Var.a - i);
        int max2 = Math.max(0, m01Var.b - i2);
        int max3 = Math.max(0, m01Var.c - i3);
        int max4 = Math.max(0, m01Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? m01Var : m01.b(max, max2, max3, max4);
    }

    public static wh3 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        wh3 wh3Var = new wh3(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = tc3.a;
            wh3 a = mc3.a(view);
            sh3 sh3Var = wh3Var.a;
            sh3Var.v(a);
            View rootView = view.getRootView();
            sh3Var.d(rootView);
            sh3Var.n(rootView);
            sh3Var.o();
            sh3Var.x(view.getWindowSystemUiVisibility());
        }
        return wh3Var;
    }

    public final int a() {
        return this.a.l().d;
    }

    public final int b() {
        return this.a.l().a;
    }

    public final int c() {
        return this.a.l().c;
    }

    public final int d() {
        return this.a.l().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wh3) {
            return Objects.equals(this.a, ((wh3) obj).a);
        }
        return false;
    }

    public final WindowInsets f() {
        sh3 sh3Var = this.a;
        if (sh3Var instanceof kh3) {
            return ((kh3) sh3Var).c;
        }
        return null;
    }

    public final int hashCode() {
        sh3 sh3Var = this.a;
        if (sh3Var == null) {
            return 0;
        }
        return sh3Var.hashCode();
    }
}
