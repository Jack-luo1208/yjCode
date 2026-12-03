package defpackage;

import android.animation.Animator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mb2 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ mb2(FrameLayout frameLayout, int i) {
        this.a = i;
        this.b = frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.a;
        FrameLayout frameLayout = this.b;
        animator.getClass();
        switch (i) {
            case 0:
                nb2.c(frameLayout, co2.m, 0.0f, 0.0f, false);
                animator.removeListener(this);
                break;
            default:
                ((hb2) frameLayout).getReactScrollViewScrollState().e = true;
                nb2.i(frameLayout);
                nb2.c(frameLayout, co2.k, 0.0f, 0.0f, true);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i = this.a;
        FrameLayout frameLayout = this.b;
        animator.getClass();
        switch (i) {
            case 0:
                nb2.c(frameLayout, co2.m, 0.0f, 0.0f, false);
                animator.removeListener(this);
                break;
            default:
                ((hb2) frameLayout).getReactScrollViewScrollState().f = true;
                nb2.i(frameLayout);
                nb2.n(frameLayout);
                nb2.c(frameLayout, co2.k, 0.0f, 0.0f, true);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.a;
        animator.getClass();
        switch (i) {
            case 0:
                break;
            default:
                lb2 reactScrollViewScrollState = ((hb2) this.b).getReactScrollViewScrollState();
                reactScrollViewScrollState.e = false;
                reactScrollViewScrollState.f = false;
                break;
        }
    }
}
