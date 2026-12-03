package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pr2 extends AnimatorListenerAdapter {
    public final /* synthetic */ BottomSheetBehavior a;
    public final /* synthetic */ int b;
    public final /* synthetic */ rr2 c;

    public pr2(BottomSheetBehavior bottomSheetBehavior, int i, rr2 rr2Var) {
        this.a = bottomSheetBehavior;
        this.b = i;
        this.c = rr2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        rr2 rr2Var = this.c;
        rr2Var.d = null;
        pm2 b = rr2Var.b();
        b.getParent().requestLayout();
        b.d();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
        BottomSheetBehavior bottomSheetBehavior = this.a;
        int i = this.b;
        bottomSheetBehavior.l = i;
        rr2.c(this.c.b(), i);
    }
}
