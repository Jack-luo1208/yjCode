package defpackage;

import ai.workbuddy.mobile.R;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class lc3 {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static wh3 b(View view, wh3 wh3Var, Rect rect) {
        WindowInsets f = wh3Var.f();
        if (f != null) {
            return wh3.g(view, view.computeSystemWindowInsets(f, rect));
        }
        rect.setEmpty();
        return wh3Var;
    }

    public static void c(View view, au1 au1Var) {
        kc3 kc3Var = au1Var != null ? new kc3(view, au1Var) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, kc3Var);
        }
        if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (kc3Var != null) {
            view.setOnApplyWindowInsetsListener(kc3Var);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        }
    }
}
