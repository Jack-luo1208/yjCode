package com.google.android.material.behavior;

import ai.workbuddy.mobile.R;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.imageutils.JfifUtil;
import defpackage.bx;
import defpackage.c6;
import defpackage.fr0;
import defpackage.ij;
import defpackage.ko;
import defpackage.kv0;
import defpackage.lv0;
import defpackage.o2;
import defpackage.st2;
import defpackage.ya;
import defpackage.yw;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class HideViewOnScrollBehavior<V extends View> extends yw {
    public fr0 a;
    public AccessibilityManager b;
    public kv0 c;
    public int e;
    public int f;
    public TimeInterpolator g;
    public TimeInterpolator h;
    public ViewPropertyAnimator k;
    public final LinkedHashSet d = new LinkedHashSet();
    public int i = 0;
    public int j = 2;

    public HideViewOnScrollBehavior() {
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }

    @Override // defpackage.yw
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (this.b == null) {
            this.b = (AccessibilityManager) view.getContext().getSystemService(AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.b;
        if (accessibilityManager != null && this.c == null) {
            kv0 kv0Var = new kv0(this, view, 1);
            this.c = kv0Var;
            accessibilityManager.addTouchExplorationStateChangeListener(kv0Var);
            view.addOnAttachStateChangeListener(new ko(4, this));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i2 = ((bx) view.getLayoutParams()).c;
        if (i2 == 80 || i2 == 81) {
            w(1);
        } else {
            int absoluteGravity = Gravity.getAbsoluteGravity(i2, i);
            w((absoluteGravity == 3 || absoluteGravity == 19) ? 2 : 0);
        }
        this.i = this.a.s(view, marginLayoutParams);
        this.e = ij.V(view.getContext(), R.attr.motionDurationLong2, JfifUtil.MARKER_APP1);
        this.f = ij.V(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.g = ij.W(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, c6.d);
        this.h = ij.W(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, c6.c);
        return false;
    }

    @Override // defpackage.yw
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        if (i <= 0) {
            if (i < 0) {
                x(view);
                return;
            }
            return;
        }
        if (this.j == 1) {
            return;
        }
        AccessibilityManager accessibilityManager = this.b;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            ViewPropertyAnimator viewPropertyAnimator = this.k;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.j = 1;
            Iterator it = this.d.iterator();
            if (it.hasNext()) {
                throw st2.d(it);
            }
            this.k = this.a.v(view, this.i).setInterpolator(this.h).setDuration(this.f).setListener(new o2(5, this));
        }
    }

    @Override // defpackage.yw
    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        return i == 2;
    }

    public final void w(int i) {
        fr0 fr0Var = this.a;
        if (fr0Var == null || fr0Var.u() != i) {
            if (i == 0) {
                this.a = new lv0(2);
                return;
            }
            if (i == 1) {
                this.a = new lv0(0);
            } else if (i == 2) {
                this.a = new lv0(1);
            } else {
                ya.i(st2.g("Invalid view edge position value: ", i, ". Must be 0, 1 or 2."));
            }
        }
    }

    public final void x(View view) {
        if (this.j == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.k;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.j = 2;
        Iterator it = this.d.iterator();
        if (it.hasNext()) {
            throw st2.d(it);
        }
        this.a.getClass();
        this.k = this.a.v(view, 0).setInterpolator(this.g).setDuration(this.e).setListener(new o2(5, this));
    }
}
