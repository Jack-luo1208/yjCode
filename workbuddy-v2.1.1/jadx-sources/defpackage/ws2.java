package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ws2 extends wf3 {
    public static final DecelerateInterpolator P = new DecelerateInterpolator();
    public static final AccelerateInterpolator Q = new AccelerateInterpolator();
    public static final ts2 R = new ts2(0);
    public static final ts2 S = new ts2(1);
    public static final us2 T = new us2(0);
    public static final ts2 U = new ts2(2);
    public static final ts2 V = new ts2(3);
    public static final us2 W = new us2(1);
    public final vs2 O;

    public ws2(int i) {
        us2 us2Var = W;
        this.O = us2Var;
        if (i == 3) {
            this.O = R;
        } else if (i == 5) {
            this.O = U;
        } else if (i == 48) {
            this.O = T;
        } else if (i == 80) {
            this.O = us2Var;
        } else if (i == 8388611) {
            this.O = S;
        } else {
            if (i != 8388613) {
                ya.i("Invalid slide direction");
                throw null;
            }
            this.O = V;
        }
        il0 il0Var = new il0();
        il0Var.h = i;
        this.D = il0Var;
    }

    @Override // defpackage.wf3
    public final ObjectAnimator R(ViewGroup viewGroup, View view, t53 t53Var, t53 t53Var2) {
        if (t53Var2 == null) {
            return null;
        }
        int[] iArr = (int[]) t53Var2.a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        vs2 vs2Var = this.O;
        return jo0.g(view, t53Var2, iArr[0], iArr[1], vs2Var.b(viewGroup, view), vs2Var.a(viewGroup, view), translationX, translationY, P, this);
    }

    @Override // defpackage.wf3
    public final ObjectAnimator S(ViewGroup viewGroup, View view, t53 t53Var, t53 t53Var2) {
        if (t53Var == null) {
            return null;
        }
        int[] iArr = (int[]) t53Var.a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        vs2 vs2Var = this.O;
        return jo0.g(view, t53Var, iArr[0], iArr[1], translationX, translationY, vs2Var.b(viewGroup, view), vs2Var.a(viewGroup, view), Q, this);
    }

    @Override // defpackage.wf3, defpackage.l53
    public final void e(t53 t53Var) {
        wf3.P(t53Var);
        int[] iArr = new int[2];
        t53Var.b.getLocationOnScreen(iArr);
        t53Var.a.put("android:slide:screenPosition", iArr);
    }

    @Override // defpackage.l53
    public final void h(t53 t53Var) {
        wf3.P(t53Var);
        int[] iArr = new int[2];
        t53Var.b.getLocationOnScreen(iArr);
        t53Var.a.put("android:slide:screenPosition", iArr);
    }

    @Override // defpackage.l53
    public final boolean v() {
        return true;
    }
}
