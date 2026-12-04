package defpackage;

import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d70 extends ViewGroup implements a72, oa2 {
    public final h70 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d70(v23 v23Var, float f) {
        super(v23Var);
        v23Var.getClass();
        h70 h70Var = new h70(3);
        h70Var.i = null;
        this.h = h70Var;
        h70Var.i = new h70(this, 1);
        setFocusable(false);
        setBackgroundColor(-16777216);
        setAlpha(f);
    }

    @Override // defpackage.z62
    public final int b(float f, float f2) {
        throw new IllegalStateException("[RNScreens] DimmingView should never be asked for the view tag!");
    }

    @Override // defpackage.a72
    public final boolean d() {
        return getBlockGestures$react_native_screens_release();
    }

    public final boolean getBlockGestures$react_native_screens_release() {
        return !(Math.abs(getAlpha() - 0.0f) <= 1.0E-4f);
    }

    @Override // defpackage.oa2
    public ay1 getPointerEvents() {
        return this.h.getPointerEvents();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.i = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getBlockGestures$react_native_screens_release() && motionEvent != null && motionEvent.getActionMasked() == 1) {
            callOnClick();
        }
        return getBlockGestures$react_native_screens_release();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
