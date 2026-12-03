package defpackage;

import android.content.Context;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.swmansion.rnscreens.ScreenStackFragment;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zn2 extends CoordinatorLayout implements oa2 {
    public final ScreenStackFragment E;
    public final h70 F;
    public boolean G;
    public boolean H;
    public final yn2 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn2(Context context, ScreenStackFragment screenStackFragment) {
        super(context, null);
        h70 h70Var = new h70();
        this.E = screenStackFragment;
        this.F = h70Var;
        this.I = new yn2(this, 0);
    }

    @Override // android.view.View
    public final void clearAnimation() {
        this.G = false;
        this.H = false;
        super.clearAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        if (getVisibility() != 4) {
            super.clearFocus();
        }
    }

    public final boolean getBlockFrameworkTransitionFinalization$react_native_screens_release() {
        return this.G;
    }

    public final ScreenStackFragment getFragment$react_native_screens_release() {
        return this.E;
    }

    public final boolean getNeedsTransitionFinalization$react_native_screens_release() {
        return this.H;
    }

    @Override // defpackage.oa2
    public ay1 getPointerEvents() {
        return (ay1) this.F.i;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets onApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        onApplyWindowInsets.getClass();
        return onApplyWindowInsets;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ScreenStackFragment screenStackFragment = this.E;
        if (pa3.D0(screenStackFragment.a0())) {
            screenStackFragment.a0().c(z);
        }
    }

    public final void setBlockFrameworkTransitionFinalization$react_native_screens_release(boolean z) {
        this.G = z;
    }

    public final void setNeedsTransitionFinalization$react_native_screens_release(boolean z) {
        this.H = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return pa3.D0(this.E.a0());
    }

    @Override // android.view.View
    public final void startAnimation(Animation animation) {
        animation.getClass();
        ScreenStackFragment screenStackFragment = this.E;
        gz2 gz2Var = new gz2(screenStackFragment);
        gz2Var.setDuration(animation.getDuration());
        boolean z = screenStackFragment.s;
        if (z) {
            this.G = true;
        }
        boolean z2 = animation instanceof AnimationSet;
        yn2 yn2Var = this.I;
        if (z2 && !z) {
            AnimationSet animationSet = (AnimationSet) animation;
            animationSet.addAnimation(gz2Var);
            animationSet.setAnimationListener(yn2Var);
            super.startAnimation(animationSet);
            return;
        }
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.addAnimation(animation);
        animationSet2.addAnimation(gz2Var);
        animationSet2.setAnimationListener(yn2Var);
        super.startAnimation(animationSet2);
    }
}
