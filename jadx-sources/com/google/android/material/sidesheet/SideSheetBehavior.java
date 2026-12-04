package com.google.android.material.sidesheet;

import ai.workbuddy.mobile.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import defpackage.a42;
import defpackage.al1;
import defpackage.bj;
import defpackage.bl1;
import defpackage.bx;
import defpackage.c6;
import defpackage.f00;
import defpackage.g00;
import defpackage.i;
import defpackage.jh0;
import defpackage.jv1;
import defpackage.kp1;
import defpackage.m83;
import defpackage.o2;
import defpackage.oe;
import defpackage.st2;
import defpackage.tc3;
import defpackage.u1;
import defpackage.uq2;
import defpackage.vq2;
import defpackage.xc3;
import defpackage.ya;
import defpackage.yi;
import defpackage.yw;
import defpackage.ze1;
import defpackage.zj1;
import defpackage.zk1;
import defpackage.zr2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends yw implements zj1 {
    public m83 a;
    public final zk1 b;
    public final ColorStateList c;
    public final vq2 d;
    public final bj e;
    public final float f;
    public final boolean g;
    public int h;
    public xc3 i;
    public boolean j;
    public final float k;
    public int l;
    public int m;
    public int n;
    public int o;
    public WeakReference p;
    public WeakReference q;
    public final int r;
    public VelocityTracker s;
    public bl1 t;
    public int u;
    public final LinkedHashSet v;
    public final yi w;

    public SideSheetBehavior() {
        this.e = new bj(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new yi(this, 1);
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.e = new bj(this);
        this.g = true;
        this.h = 5;
        this.k = 0.1f;
        this.r = -1;
        this.v = new LinkedHashSet();
        this.w = new yi(this, 1);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a42.H);
        if (obtainStyledAttributes.hasValue(3)) {
            this.c = f00.D(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.d = vq2.c(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (obtainStyledAttributes.hasValue(5)) {
            int resourceId = obtainStyledAttributes.getResourceId(5, -1);
            this.r = resourceId;
            WeakReference weakReference = this.q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.q = null;
            WeakReference weakReference2 = this.p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1 && view.isLaidOut()) {
                    view.requestLayout();
                }
            }
        }
        vq2 vq2Var = this.d;
        if (vq2Var != null) {
            zk1 zk1Var = new zk1(vq2Var);
            this.b = zk1Var;
            zk1Var.l(context);
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                this.b.o(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.b.setTint(typedValue.data);
            }
        }
        this.f = obtainStyledAttributes.getDimension(2, -1.0f);
        this.g = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void A() {
        View view;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        tc3.m(view, 262144);
        tc3.j(view, 0);
        tc3.m(view, 1048576);
        tc3.j(view, 0);
        if (this.h != 5) {
            tc3.n(view, u1.m, null, new kp1(5, 2, this));
        }
        if (this.h != 3) {
            tc3.n(view, u1.k, null, new kp1(3, 2, this));
        }
    }

    @Override // defpackage.zj1
    public final void a() {
        int i;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        bl1 bl1Var = this.t;
        if (bl1Var == null) {
            return;
        }
        oe oeVar = bl1Var.f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        bl1Var.f = null;
        int i2 = 5;
        if (oeVar == null || Build.VERSION.SDK_INT < 34) {
            w(5);
            return;
        }
        m83 m83Var = this.a;
        if (m83Var != null && m83Var.F() != 0) {
            i2 = 3;
        }
        o2 o2Var = new o2(8, this);
        WeakReference weakReference = this.q;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int t = this.a.t(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: yr2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SideSheetBehavior.this.a.f0(marginLayoutParams, c6.c(t, 0, valueAnimator.getAnimatedFraction()));
                    view.requestLayout();
                }
            };
        }
        View view2 = bl1Var.b;
        boolean z = oeVar.d == 0;
        boolean z2 = (Gravity.getAbsoluteGravity(i2, view2.getLayoutDirection()) & 3) == 3;
        float scaleX = view2.getScaleX() * view2.getWidth();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i = z2 ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
        } else {
            i = 0;
        }
        float f = scaleX + i;
        Property property = View.TRANSLATION_X;
        if (z2) {
            f = -f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, f);
        if (animatorUpdateListener != null) {
            ofFloat.addUpdateListener(animatorUpdateListener);
        }
        ofFloat.setInterpolator(new jh0(1));
        ofFloat.setDuration(c6.c(bl1Var.c, bl1Var.d, oeVar.c));
        ofFloat.addListener(new al1(bl1Var, z, i2));
        ofFloat.addListener(o2Var);
        ofFloat.start();
    }

    @Override // defpackage.zj1
    public final void b(oe oeVar) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        bl1 bl1Var = this.t;
        if (bl1Var == null) {
            return;
        }
        m83 m83Var = this.a;
        int i = (m83Var == null || m83Var.F() == 0) ? 5 : 3;
        if (bl1Var.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        oe oeVar2 = bl1Var.f;
        bl1Var.f = oeVar;
        if (oeVar2 != null) {
            bl1Var.a(oeVar.c, oeVar.d == 0, i);
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.p.get();
        WeakReference weakReference2 = this.q;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.a.f0(marginLayoutParams, (int) ((view.getScaleX() * this.l) + this.o));
        view2.requestLayout();
    }

    @Override // defpackage.zj1
    public final void c(oe oeVar) {
        bl1 bl1Var = this.t;
        if (bl1Var == null) {
            return;
        }
        bl1Var.f = oeVar;
    }

    @Override // defpackage.zj1
    public final void d() {
        bl1 bl1Var = this.t;
        if (bl1Var == null) {
            return;
        }
        View view = bl1Var.b;
        if (bl1Var.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        oe oeVar = bl1Var.f;
        bl1Var.f = null;
        if (oeVar == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(bl1Var.e);
        animatorSet.start();
    }

    @Override // defpackage.yw
    public final void g(bx bxVar) {
        this.p = null;
        this.i = null;
        this.t = null;
    }

    @Override // defpackage.yw
    public final void j() {
        this.p = null;
        this.i = null;
        this.t = null;
    }

    @Override // defpackage.yw
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        xc3 xc3Var;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && tc3.g(view) == null) || !this.g) {
            this.j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.j) {
            this.j = false;
            return false;
        }
        return (this.j || (xc3Var = this.i) == null || !xc3Var.r(motionEvent)) ? false : true;
    }

    @Override // defpackage.yw
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        View view2;
        View view3;
        int D;
        int i2;
        View findViewById;
        int i3 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference = this.p;
        zk1 zk1Var = this.b;
        int i4 = 0;
        if (weakReference == null) {
            this.p = new WeakReference(view);
            this.t = new bl1(view);
            if (zk1Var != null) {
                view.setBackground(zk1Var);
                float f = this.f;
                if (f == -1.0f) {
                    f = view.getElevation();
                }
                zk1Var.n(f);
            } else {
                ColorStateList colorStateList = this.c;
                if (colorStateList != null) {
                    WeakHashMap weakHashMap = tc3.a;
                    view.setBackgroundTintList(colorStateList);
                }
            }
            int i5 = this.h == 5 ? 4 : 0;
            if (view.getVisibility() != i5) {
                view.setVisibility(i5);
            }
            A();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (tc3.g(view) == null) {
                tc3.q(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i6 = Gravity.getAbsoluteGravity(((bx) view.getLayoutParams()).c, i) == 3 ? 1 : 0;
        m83 m83Var = this.a;
        if (m83Var == null || m83Var.F() != i6) {
            bx bxVar = null;
            vq2 vq2Var = this.d;
            if (i6 == 0) {
                this.a = new ze1(this, i3);
                if (vq2Var != null) {
                    WeakReference weakReference2 = this.p;
                    if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof bx)) {
                        bxVar = (bx) view3.getLayoutParams();
                    }
                    if (bxVar == null || ((ViewGroup.MarginLayoutParams) bxVar).rightMargin <= 0) {
                        uq2 g = vq2Var.g();
                        g.f = new i(0.0f);
                        g.g = new i(0.0f);
                        vq2 a = g.a();
                        if (zk1Var != null) {
                            zk1Var.setShapeAppearanceModel(a);
                        }
                    }
                }
            } else {
                if (i6 != 1) {
                    ya.i(st2.g("Invalid sheet edge position value: ", i6, ". Must be 0 or 1."));
                    return false;
                }
                this.a = new ze1(this, i4);
                if (vq2Var != null) {
                    WeakReference weakReference3 = this.p;
                    if (weakReference3 != null && (view2 = (View) weakReference3.get()) != null && (view2.getLayoutParams() instanceof bx)) {
                        bxVar = (bx) view2.getLayoutParams();
                    }
                    if (bxVar == null || ((ViewGroup.MarginLayoutParams) bxVar).leftMargin <= 0) {
                        uq2 g2 = vq2Var.g();
                        g2.e = new i(0.0f);
                        g2.h = new i(0.0f);
                        vq2 a2 = g2.a();
                        if (zk1Var != null) {
                            zk1Var.setShapeAppearanceModel(a2);
                        }
                    }
                }
            }
        }
        if (this.i == null) {
            this.i = new xc3(coordinatorLayout.getContext(), coordinatorLayout, this.w);
        }
        int D2 = this.a.D(view);
        coordinatorLayout.q(view, i);
        this.m = coordinatorLayout.getWidth();
        this.n = this.a.E(coordinatorLayout);
        this.l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.o = marginLayoutParams != null ? this.a.f(marginLayoutParams) : 0;
        int i7 = this.h;
        if (i7 == 1 || i7 == 2) {
            D = D2 - this.a.D(view);
        } else if (i7 == 3) {
            D = 0;
        } else {
            if (i7 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.h);
            }
            D = this.a.y();
        }
        WeakHashMap weakHashMap2 = tc3.a;
        view.offsetLeftAndRight(D);
        if (this.q == null && (i2 = this.r) != -1 && (findViewById = coordinatorLayout.findViewById(i2)) != null) {
            this.q = new WeakReference(findViewById);
        }
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.yw
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // defpackage.yw
    public final void r(View view, Parcelable parcelable) {
        int i = ((zr2) parcelable).j;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.h = i;
    }

    @Override // defpackage.yw
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new zr2(this);
    }

    @Override // defpackage.yw
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.h == 1 && actionMasked == 0) {
            return true;
        }
        if (y()) {
            this.i.k(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.s) != null) {
            velocityTracker.recycle();
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (y() && actionMasked == 2 && !this.j && y()) {
            float abs = Math.abs(this.u - motionEvent.getX());
            xc3 xc3Var = this.i;
            if (abs > xc3Var.b) {
                xc3Var.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.j;
    }

    public final void w(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(st2.o(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.p;
        if (weakReference == null || weakReference.get() == null) {
            x(i);
            return;
        }
        View view = (View) this.p.get();
        g00 g00Var = new g00(i, 4, this);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
            view.post(g00Var);
        } else {
            g00Var.run();
        }
    }

    public final void x(int i) {
        View view;
        if (this.h == i) {
            return;
        }
        this.h = i;
        WeakReference weakReference = this.p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = this.h == 5 ? 4 : 0;
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
        Iterator it = this.v.iterator();
        if (it.hasNext()) {
            throw st2.d(it);
        }
        A();
    }

    public final boolean y() {
        if (this.i != null) {
            return this.g || this.h == 1;
        }
        return false;
    }

    public final void z(int i, View view, boolean z) {
        int v;
        if (i == 3) {
            v = this.a.v();
        } else {
            if (i != 5) {
                ya.i(jv1.d(i, "Invalid state to get outer edge offset: "));
                return;
            }
            v = this.a.y();
        }
        xc3 xc3Var = this.i;
        if (xc3Var == null || (!z ? xc3Var.s(view, v, view.getTop()) : xc3Var.q(v, view.getTop()))) {
            x(i);
        } else {
            x(2);
            this.e.a(i);
        }
    }
}
