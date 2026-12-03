package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.swmansion.rnscreens.ScreenStackFragment;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yn2 implements Animation.AnimationListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ yn2(ViewGroup viewGroup, int i) {
        this.a = i;
        this.b = viewGroup;
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        kz2 kz2Var;
        int i = 1;
        switch (this.a) {
            case 0:
                animation.getClass();
                zn2 zn2Var = (zn2) this.b;
                if (zn2Var.getBlockFrameworkTransitionFinalization$react_native_screens_release()) {
                    zn2Var.setBlockFrameworkTransitionFinalization$react_native_screens_release(false);
                    zn2Var.setNeedsTransitionFinalization$react_native_screens_release(true);
                }
                ScreenStackFragment fragment$react_native_screens_release = zn2Var.getFragment$react_native_screens_release();
                fragment$react_native_screens_release.Z(true);
                View view = fragment$react_native_screens_release.O;
                ViewParent parent = view != null ? view.getParent() : null;
                if (parent instanceof jn2) {
                    jn2 jn2Var = (jn2) parent;
                    zn2 zn2Var2 = fragment$react_native_screens_release.u0;
                    if (zn2Var2 == null) {
                        a21.Z("coordinatorLayout");
                        throw null;
                    }
                    if (!jn2Var.u) {
                        jn2Var.k();
                    }
                    if (zn2Var2.getNeedsTransitionFinalization$react_native_screens_release()) {
                        if (zn2Var2.getBlockFrameworkTransitionFinalization$react_native_screens_release()) {
                            w82.r("[RNScreens] Attempt to finalize transition on view that blocks the action!");
                            return;
                        }
                        jn2Var.endViewTransition(zn2Var2);
                    }
                }
                pm2 a0 = fragment$react_native_screens_release.a0();
                if (a0.z) {
                    a0.z = false;
                    a0.y = false;
                    pm2.a(a0);
                }
                zn2Var.setNeedsTransitionFinalization$react_native_screens_release(false);
                return;
            case 1:
                yb2 yb2Var = (yb2) this.b;
                if (!yb2Var.j) {
                    yb2Var.i();
                    return;
                }
                yb2Var.G.setAlpha(255);
                yb2Var.G.start();
                if (yb2Var.L && (kz2Var = yb2Var.i) != null) {
                    rk rkVar = (rk) kz2Var;
                    SwipeRefreshLayoutManager.addEventEmitters$lambda$0((v23) rkVar.h, (yb2) rkVar.i);
                }
                yb2Var.u = yb2Var.A.getTop();
                return;
            default:
                mz2 mz2Var = (mz2) this.b;
                gz2 gz2Var = new gz2(mz2Var, i);
                mz2Var.I = gz2Var;
                gz2Var.setDuration(150L);
                qp qpVar = mz2Var.A;
                qpVar.h = null;
                qpVar.clearAnimation();
                mz2Var.A.startAnimation(mz2Var.I);
                return;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        switch (this.a) {
            case 0:
                animation.getClass();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        switch (this.a) {
            case 0:
                animation.getClass();
                ((zn2) this.b).getFragment$react_native_screens_release().Z(false);
                break;
        }
    }
}
