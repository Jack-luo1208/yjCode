package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fo0 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ go0 b;
    public final /* synthetic */ AnimatorSet c;

    public /* synthetic */ fo0(go0 go0Var, AnimatorSet animatorSet, int i) {
        this.a = i;
        this.b = go0Var;
        this.c = animatorSet;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        AnimatorSet animatorSet = this.c;
        go0 go0Var = this.b;
        animator.getClass();
        switch (i) {
            case 0:
                go0Var.c.i = false;
                if (a21.h(go0Var.i, animatorSet)) {
                    go0Var.i = null;
                }
                if (go0Var.f == ho0.k) {
                    go0Var.f = ho0.j;
                    bo0 bo0Var = go0Var.e;
                    if (bo0Var != null) {
                        bo0Var.d();
                    }
                    go0Var.a();
                    break;
                }
                break;
            default:
                go0Var.c.i = false;
                if (a21.h(go0Var.i, animatorSet)) {
                    go0Var.i = null;
                }
                View view = go0Var.b;
                BottomSheetBehavior D = BottomSheetBehavior.D(view);
                Object parent = view.getParent();
                View view2 = parent instanceof View ? (View) parent : null;
                view.offsetTopAndBottom((view2 != null ? view2.getHeight() : view.getHeight()) - view.getTop());
                D.P(5);
                go0Var.a.dismiss();
                if (go0Var.f == ho0.i) {
                    go0Var.f = ho0.h;
                    bo0 bo0Var2 = go0Var.e;
                    if (bo0Var2 != null) {
                        bo0Var2.a();
                    }
                    go0Var.a();
                    break;
                }
                break;
        }
    }
}
