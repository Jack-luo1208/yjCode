package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.appcompat.widget.Toolbar;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iz extends Toolbar {
    public final on2 e0;
    public final boolean f0;
    public final boolean g0;
    public m01 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final hz l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz(Context context, on2 on2Var) {
        super(context, null);
        context.getClass();
        this.e0 = on2Var;
        this.f0 = true;
        this.g0 = true;
        this.h0 = m01.e;
        getMenu();
        this.l0 = new hz(0, this);
    }

    public final on2 getConfig() {
        return this.e0;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int i;
        this.k0 = true;
        WindowInsets onApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        m01 E = fr0.E(this, 128, onApplyWindowInsets);
        m01 E2 = fr0.E(this, 519, onApplyWindowInsets);
        on2 on2Var = this.e0;
        boolean consumeTopInset = on2Var.getLegacyTopInsetBehavior() ? true : on2Var.getConsumeTopInset();
        boolean consumeLeftInset = on2Var.getConsumeLeftInset();
        boolean consumeRightInset = on2Var.getConsumeRightInset();
        boolean consumeBottomInset = on2Var.getConsumeBottomInset();
        if (!consumeTopInset && !consumeLeftInset && !consumeRightInset && !consumeBottomInset) {
            this.k0 = false;
            this.h0 = m01.e;
            w();
            return onApplyWindowInsets;
        }
        m01 b = m01.b(consumeLeftInset ? E.a + E2.a : 0, 0, consumeRightInset ? E.c + E2.c : 0, 0);
        if (consumeTopInset) {
            i = Math.max(E.b, this.g0 ? E2.b : 0);
        } else {
            i = 0;
        }
        m01 b2 = m01.b(0, i, 0, consumeBottomInset ? E.d : 0);
        m01 b3 = m01.b(b.a + b2.a, b.b + b2.b, b.c + b2.c, b.d + b2.d);
        if (!a21.h(this.h0, b3)) {
            this.h0 = b3;
            int i2 = b3.a;
            int i3 = b3.b;
            int i4 = b3.c;
            int i5 = b3.d;
            this.i0 = this.f0;
            setPadding(i2, i3, i4, i5);
        }
        return onApplyWindowInsets;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Activity currentActivity;
        super.onAttachedToWindow();
        on2 on2Var = this.e0;
        if (on2Var.getLegacyTopInsetBehavior() || !on2Var.getConsumeTopInset() || this.k0) {
            return;
        }
        Context context = getContext();
        v23 v23Var = context instanceof v23 ? (v23) context : null;
        if (v23Var == null || (currentActivity = v23Var.a.getCurrentActivity()) == null) {
            return;
        }
        View decorView = currentActivity.getWindow().getDecorView();
        decorView.getClass();
        WeakHashMap weakHashMap = tc3.a;
        wh3 a = mc3.a(decorView);
        int i = a == null ? 0 : a.a.h(647).b;
        if (i > 0) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int paddingBottom = getPaddingBottom();
            this.i0 = this.f0;
            setPadding(paddingLeft, i, paddingRight, paddingBottom);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k0 = false;
        this.h0 = m01.e;
        w();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e0.c(this, z || this.i0);
        this.i0 = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        hz hzVar;
        Window window;
        WindowManager.LayoutParams attributes;
        super.requestLayout();
        Context context = getContext();
        context.getClass();
        Activity currentActivity = ((v23) context).a.getCurrentActivity();
        Integer valueOf = (currentActivity == null || (window = currentActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : Integer.valueOf(attributes.softInputMode);
        if (Build.VERSION.SDK_INT > 29 || valueOf == null || valueOf.intValue() != 32 || this.j0 || (hzVar = this.l0) == null) {
            return;
        }
        this.j0 = true;
        v62 v62Var = v62.f;
        if (v62Var != null) {
            v62Var.b(u62.j, hzVar);
        } else {
            w82.r("ReactChoreographer needs to be initialized.");
        }
    }

    public final void w() {
        if (getPaddingTop() == 0 && getPaddingBottom() == 0 && getPaddingLeft() == 0 && getPaddingRight() == 0) {
            return;
        }
        this.i0 = this.f0;
        setPadding(0, 0, 0, 0);
    }
}
