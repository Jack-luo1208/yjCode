package defpackage;

import ai.workbuddy.mobile.R;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class eh0 extends wf3 {
    public eh0(int i) {
        this.M = i;
    }

    public static float U(t53 t53Var, float f) {
        Float f2;
        return (t53Var == null || (f2 = (Float) t53Var.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // defpackage.wf3
    public final ObjectAnimator R(ViewGroup viewGroup, View view, t53 t53Var, t53 t53Var2) {
        se3.a.getClass();
        return T(view, U(t53Var, 0.0f), 1.0f);
    }

    @Override // defpackage.wf3
    public final ObjectAnimator S(ViewGroup viewGroup, View view, t53 t53Var, t53 t53Var2) {
        ue3 ue3Var = se3.a;
        ue3Var.getClass();
        ObjectAnimator T = T(view, U(t53Var, 1.0f), 0.0f);
        if (T == null) {
            ue3Var.o0(view, U(t53Var2, 1.0f));
        }
        return T;
    }

    public final ObjectAnimator T(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        se3.a.o0(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, se3.b, f2);
        dh0 dh0Var = new dh0(view);
        ofFloat.addListener(dh0Var);
        q().a(dh0Var);
        return ofFloat;
    }

    @Override // defpackage.l53
    public final void h(t53 t53Var) {
        wf3.P(t53Var);
        View view = t53Var.b;
        Float f = (Float) view.getTag(R.id.transition_pause_alpha);
        if (f == null) {
            f = view.getVisibility() == 0 ? Float.valueOf(se3.a.G(view)) : Float.valueOf(0.0f);
        }
        t53Var.a.put("android:fade:transitionAlpha", f);
    }

    @Override // defpackage.l53
    public final boolean v() {
        return true;
    }
}
