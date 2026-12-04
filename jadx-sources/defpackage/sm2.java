package defpackage;

import android.animation.Animator;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.ScreenStackFragment;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sm2 implements Animator.AnimatorListener {
    public final ScreenStackFragment a;
    public final uz1 b;
    public final qm2 c;
    public rm2 d = rm2.h;

    public sm2(ScreenStackFragment screenStackFragment, uz1 uz1Var, qm2 qm2Var) {
        this.a = screenStackFragment;
        this.b = uz1Var;
        this.c = qm2Var;
    }

    public final void a() {
        rm2 rm2Var;
        int ordinal = this.d.ordinal();
        if (ordinal != 0) {
            rm2Var = rm2.j;
            if (ordinal != 1 && ordinal != 2) {
                ka1.a();
                return;
            }
        } else {
            rm2Var = rm2.i;
        }
        this.d = rm2Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        qm2 qm2Var = this.c;
        uz1 uz1Var = this.b;
        animator.getClass();
        if (this.d == rm2.i) {
            a();
            animator.removeListener(this);
            int ordinal = qm2Var.ordinal();
            if (ordinal == 0) {
                pm2 pm2Var = (pm2) uz1Var.i;
                EventDispatcher reactEventDispatcher = pm2Var.getReactEventDispatcher();
                if (reactEventDispatcher != null) {
                    reactEventDispatcher.a(new z90(a21.D(pm2Var), pm2Var.getId(), 13));
                }
            } else {
                if (ordinal != 1) {
                    ka1.a();
                    return;
                }
                pm2 pm2Var2 = (pm2) uz1Var.i;
                EventDispatcher reactEventDispatcher2 = pm2Var2.getReactEventDispatcher();
                if (reactEventDispatcher2 != null) {
                    reactEventDispatcher2.a(new z90(a21.D(pm2Var2), pm2Var2.getId(), 14));
                }
            }
            boolean z = qm2Var == qm2.i;
            uz1Var.j(1.0f, z, z);
            pm2 a0 = this.a.a0();
            if (a0.z) {
                a0.z = false;
                a0.y = false;
                pm2.a(a0);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        uz1 uz1Var = this.b;
        pm2 pm2Var = (pm2) uz1Var.i;
        animator.getClass();
        if (this.d == rm2.h) {
            a();
            qm2 qm2Var = this.c;
            int ordinal = qm2Var.ordinal();
            if (ordinal == 0) {
                EventDispatcher reactEventDispatcher = pm2Var.getReactEventDispatcher();
                if (reactEventDispatcher != null) {
                    reactEventDispatcher.a(new z90(a21.D(pm2Var), pm2Var.getId(), 16));
                }
            } else if (ordinal != 1) {
                ka1.a();
                return;
            } else {
                EventDispatcher reactEventDispatcher2 = pm2Var.getReactEventDispatcher();
                if (reactEventDispatcher2 != null) {
                    reactEventDispatcher2.a(new z90(a21.D(pm2Var), pm2Var.getId(), 17));
                }
            }
            boolean z = qm2Var == qm2.i;
            uz1Var.j(0.0f, z, z);
        }
    }
}
