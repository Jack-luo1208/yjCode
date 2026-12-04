package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wk2 extends ad2 implements ViewTreeObserver.OnPreDrawListener {
    public zr0 D;
    public kb0 E;
    public ke2 F;
    public ArrayList G;
    public final m9 H;

    public wk2(v23 v23Var) {
        super(v23Var);
        this.H = new m9(25, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        m9 m9Var = this.H;
        m9Var.i = windowInsets;
        m9Var.j = getRootWindowInsets();
        WindowInsets dispatchApplyWindowInsets = super.dispatchApplyWindowInsets(windowInsets);
        dispatchApplyWindowInsets.getClass();
        return dispatchApplyWindowInsets;
    }

    public final WindowInsets getDispatchedWindowInsets$react_native_safe_area_context_release() {
        m9 m9Var = this.H;
        WindowInsets windowInsets = (WindowInsets) m9Var.i;
        if (windowInsets != null && a21.h(getRootWindowInsets(), (WindowInsets) m9Var.j)) {
            return windowInsets;
        }
        return null;
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        requestApplyInsets();
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
        m9 m9Var = this.H;
        m9Var.i = null;
        m9Var.j = null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        q();
        return true;
    }

    public final void q() {
        kb0 z;
        zr0 zr0Var = this.D;
        if (zr0Var == null || (z = jo0.z(this, getDispatchedWindowInsets$react_native_safe_area_context_release())) == null) {
            return;
        }
        View rootView = getRootView();
        rootView.getClass();
        ke2 w = jo0.w((ViewGroup) rootView, this);
        if (w == null) {
            return;
        }
        ArrayList c = vk2.c(this);
        if (a21.h(this.E, z) && a21.h(this.F, w) && a21.h(this.G, c)) {
            return;
        }
        zr0Var.a(this, z, vk2.a(this, z, c, qx.i), vk2.a(this, z, c, qx.j), w);
        this.E = z;
        this.F = w;
        this.G = c;
    }

    public final void setOnInsetsChangeHandler(zr0 zr0Var) {
        this.D = zr0Var;
        q();
    }
}
