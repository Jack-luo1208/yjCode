package defpackage;

import android.animation.Animator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sp implements Animator.AnimatorListener {
    public final /* synthetic */ tp a;
    public final /* synthetic */ up b;

    public sp(up upVar, tp tpVar) {
        this.b = upVar;
        this.a = tpVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        up upVar = this.b;
        tp tpVar = this.a;
        upVar.a(1.0f, tpVar, true);
        tpVar.k = tpVar.e;
        tpVar.l = tpVar.f;
        tpVar.m = tpVar.g;
        tpVar.a((tpVar.j + 1) % tpVar.i.length);
        if (!upVar.m) {
            upVar.l += 1.0f;
            return;
        }
        upVar.m = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (tpVar.n) {
            tpVar.n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.b.l = 0.0f;
    }
}
