package defpackage;

import ai.workbuddy.mobile.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dh0 extends AnimatorListenerAdapter implements k53 {
    public final View a;
    public boolean b = false;

    public dh0(View view) {
        this.a = view;
    }

    @Override // defpackage.k53
    public final void b(l53 l53Var) {
    }

    @Override // defpackage.k53
    public final void c() {
        View view = this.a;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? se3.a.G(view) : 0.0f));
    }

    @Override // defpackage.k53
    public final void d() {
        this.a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // defpackage.k53
    public final void e(l53 l53Var) {
    }

    @Override // defpackage.k53
    public final void f(l53 l53Var) {
    }

    @Override // defpackage.k53
    public final void g(l53 l53Var) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        se3.a.o0(this.a, 1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        boolean z2 = this.b;
        View view = this.a;
        if (z2) {
            view.setLayerType(0, null);
        }
        if (z) {
            return;
        }
        ue3 ue3Var = se3.a;
        ue3Var.o0(view, 1.0f);
        ue3Var.getClass();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.b = true;
            view.setLayerType(2, null);
        }
    }
}
