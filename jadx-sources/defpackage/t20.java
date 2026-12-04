package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t20 extends cu2 {
    public final r20 c;
    public AnimatorSet d;

    public t20(r20 r20Var) {
        this.c = r20Var;
    }

    @Override // defpackage.cu2
    public final void b(ViewGroup viewGroup) {
        viewGroup.getClass();
        AnimatorSet animatorSet = this.d;
        du2 du2Var = (du2) this.c.h;
        if (animatorSet == null) {
            du2Var.c(this);
            return;
        }
        if (!du2Var.g) {
            animatorSet.end();
        } else if (Build.VERSION.SDK_INT >= 26) {
            v20.a.a(animatorSet);
        }
        if (up0.L(2)) {
            StringBuilder sb = new StringBuilder("Animator from operation ");
            sb.append(du2Var);
            sb.append(" has been canceled");
            sb.append(du2Var.g ? " with seeking." : ".");
            sb.append(' ');
            Log.v("FragmentManager", sb.toString());
        }
    }

    @Override // defpackage.cu2
    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        du2 du2Var = (du2) this.c.h;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            du2Var.c(this);
            return;
        }
        animatorSet.start();
        if (up0.L(2)) {
            Log.v("FragmentManager", "Animator from operation " + du2Var + " has started.");
        }
    }

    @Override // defpackage.cu2
    public final void d(oe oeVar, ViewGroup viewGroup) {
        oeVar.getClass();
        viewGroup.getClass();
        du2 du2Var = (du2) this.c.h;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            du2Var.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !du2Var.c.t) {
            return;
        }
        if (up0.L(2)) {
            Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + du2Var);
        }
        long a = u20.a.a(animatorSet);
        long j = (long) (oeVar.c * a);
        if (j == 0) {
            j = 1;
        }
        if (j == a) {
            j = a - 1;
        }
        if (up0.L(2)) {
            Log.v("FragmentManager", "Setting currentPlayTime to " + j + " for Animator " + animatorSet + " on operation " + du2Var);
        }
        v20.a.b(animatorSet, j);
    }

    @Override // defpackage.cu2
    public final void e(ViewGroup viewGroup) {
        t20 t20Var;
        viewGroup.getClass();
        r20 r20Var = this.c;
        if (r20Var.B0()) {
            return;
        }
        Context context = viewGroup.getContext();
        context.getClass();
        m9 G0 = r20Var.G0(context);
        this.d = G0 != null ? (AnimatorSet) G0.j : null;
        du2 du2Var = (du2) r20Var.h;
        dp0 dp0Var = du2Var.c;
        boolean z = du2Var.a == 3;
        View view = dp0Var.O;
        viewGroup.startViewTransition(view);
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            t20Var = this;
            animatorSet.addListener(new s20(viewGroup, view, z, du2Var, t20Var));
        } else {
            t20Var = this;
        }
        AnimatorSet animatorSet2 = t20Var.d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
