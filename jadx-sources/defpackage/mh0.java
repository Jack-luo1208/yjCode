package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mh0 extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ nh0 b;

    public mh0(nh0 nh0Var) {
        this.b = nh0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            this.a = false;
            return;
        }
        nh0 nh0Var = this.b;
        if (((Float) nh0Var.z.getAnimatedValue()).floatValue() == 0.0f) {
            nh0Var.A = 0;
            nh0Var.f(0);
        } else {
            nh0Var.A = 2;
            nh0Var.s.invalidate();
        }
    }
}
