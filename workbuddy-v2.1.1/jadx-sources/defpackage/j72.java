package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.HasChildPressedStateDelay;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j72 extends ga0 implements HasChildPressedStateDelay {
    public int M;
    public int N;
    public boolean O;
    public Boolean P;

    public Boolean getHasChildPressedStateDelay() {
        return this.P;
    }

    @Override // defpackage.ga0, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        try {
            if (!super.onInterceptTouchEvent(motionEvent)) {
                return false;
            }
            ir0.m0(this, motionEvent);
            this.O = true;
            return true;
        } catch (IllegalArgumentException e) {
            wg0.u("ReactNative", "Error intercepting touch event.", e);
            return false;
        }
    }

    @Override // defpackage.ga0, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getActionMasked() == 1 && this.O) {
            ir0.l0(this, motionEvent);
            this.O = false;
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    public final void q() {
        int i = this.M;
        View d = d(i);
        if (d != null) {
            b(d);
        } else {
            ya.r("No drawer view found with gravity ", ga0.h(i));
        }
    }

    public final void r() {
        int i = this.M;
        View d = d(i);
        if (d != null) {
            l(d);
        } else {
            ya.r("No drawer view found with gravity ", ga0.h(i));
        }
    }

    public final void s() {
        if (getChildCount() == 2) {
            View childAt = getChildAt(1);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            layoutParams.getClass();
            da0 da0Var = (da0) layoutParams;
            da0Var.a = this.M;
            ((ViewGroup.MarginLayoutParams) da0Var).width = this.N;
            childAt.setLayoutParams(da0Var);
            childAt.setClickable(true);
        }
    }

    public final void setDrawerPosition$ReactAndroid(int i) {
        this.M = i;
        s();
    }

    public final void setDrawerWidth$ReactAndroid(int i) {
        this.N = i;
        s();
    }

    @Override // com.facebook.react.uimanager.HasChildPressedStateDelay
    public void setHasChildPressedStateDelay(Boolean bool) {
        this.P = bool;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        Boolean hasChildPressedStateDelay = getHasChildPressedStateDelay();
        return hasChildPressedStateDelay != null ? hasChildPressedStateDelay.booleanValue() : super.shouldDelayChildPressedState();
    }
}
