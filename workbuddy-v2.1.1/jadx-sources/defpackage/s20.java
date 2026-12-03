package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s20 extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ du2 d;
    public final /* synthetic */ t20 e;

    public s20(ViewGroup viewGroup, View view, boolean z, du2 du2Var, t20 t20Var) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = du2Var;
        this.e = t20Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        ViewGroup viewGroup = this.a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        boolean z = this.c;
        du2 du2Var = this.d;
        if (z || du2Var.a == 3) {
            int i = du2Var.a;
            view.getClass();
            jv1.a(i, view, viewGroup);
        }
        t20 t20Var = this.e;
        ((du2) t20Var.c.h).c(t20Var);
        if (up0.L(2)) {
            Log.v("FragmentManager", "Animator from operation " + du2Var + " has ended.");
        }
    }
}
