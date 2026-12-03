package defpackage;

import ai.workbuddy.mobile.R;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wg3 extends zg3 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final jh0 f = new jh0(0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, ah3 ah3Var) {
        tg3 j = j(view);
        if (j != null) {
            j.onEnd(ah3Var);
            if (j.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), ah3Var);
            }
        }
    }

    public static void f(View view, ah3 ah3Var, wh3 wh3Var, boolean z) {
        tg3 j = j(view);
        if (j != null) {
            j.mDispachedInsets = wh3Var;
            if (!z) {
                j.onPrepare(ah3Var);
                z = j.getDispatchMode() == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), ah3Var, wh3Var, z);
            }
        }
    }

    public static void g(View view, wh3 wh3Var, List list) {
        tg3 j = j(view);
        if (j != null) {
            wh3Var = j.onProgress(wh3Var, list);
            if (j.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), wh3Var, list);
            }
        }
    }

    public static void h(View view, ah3 ah3Var, sg3 sg3Var) {
        tg3 j = j(view);
        if (j != null) {
            j.onStart(ah3Var, sg3Var);
            if (j.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), ah3Var, sg3Var);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static tg3 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof vg3) {
            return ((vg3) tag).a;
        }
        return null;
    }
}
