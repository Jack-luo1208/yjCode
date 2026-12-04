package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c20 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ jf2 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ h20 e;

    public c20(h20 h20Var, jf2 jf2Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = h20Var;
        this.b = jf2Var;
        this.c = view;
        this.d = viewPropertyAnimator;
    }

    public c20(h20 h20Var, jf2 jf2Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = h20Var;
        this.b = jf2Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        jf2 jf2Var = this.b;
        h20 h20Var = this.e;
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        switch (i) {
            case 0:
                viewPropertyAnimator.setListener(null);
                this.c.setAlpha(1.0f);
                h20Var.c(jf2Var);
                h20Var.q.remove(jf2Var);
                h20Var.i();
                break;
            default:
                viewPropertyAnimator.setListener(null);
                h20Var.c(jf2Var);
                h20Var.o.remove(jf2Var);
                h20Var.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.e.getClass();
                break;
            default:
                this.e.getClass();
                break;
        }
    }
}
