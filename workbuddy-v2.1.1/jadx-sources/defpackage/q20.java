package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q20 extends cu2 {
    public final r20 c;

    public q20(r20 r20Var) {
        this.c = r20Var;
    }

    @Override // defpackage.cu2
    public final void b(ViewGroup viewGroup) {
        viewGroup.getClass();
        du2 du2Var = (du2) this.c.h;
        View view = du2Var.c.O;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        du2Var.c(this);
        if (up0.L(2)) {
            Log.v("FragmentManager", "Animation from operation " + du2Var + " has been cancelled.");
        }
    }

    @Override // defpackage.cu2
    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        r20 r20Var = this.c;
        du2 du2Var = (du2) r20Var.h;
        if (r20Var.B0()) {
            du2Var.c(this);
            return;
        }
        Context context = viewGroup.getContext();
        View view = du2Var.c.O;
        context.getClass();
        m9 G0 = r20Var.G0(context);
        if (G0 == null) {
            w82.r("Required value was null.");
            return;
        }
        Animation animation = (Animation) G0.i;
        if (animation == null) {
            w82.r("Required value was null.");
            return;
        }
        if (du2Var.a != 1) {
            view.startAnimation(animation);
            du2Var.c(this);
            return;
        }
        viewGroup.startViewTransition(view);
        gp0 gp0Var = new gp0(animation, viewGroup, view);
        gp0Var.setAnimationListener(new p20(du2Var, viewGroup, view, this));
        view.startAnimation(gp0Var);
        if (up0.L(2)) {
            Log.v("FragmentManager", "Animation from operation " + du2Var + " has started.");
        }
    }
}
