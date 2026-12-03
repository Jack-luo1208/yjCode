package com.google.android.material.bottomsheet;

import ai.workbuddy.mobile.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.a21;
import defpackage.a42;
import defpackage.aj;
import defpackage.bj;
import defpackage.bx;
import defpackage.c6;
import defpackage.dk1;
import defpackage.f00;
import defpackage.f4;
import defpackage.fa;
import defpackage.gj;
import defpackage.j1;
import defpackage.jh0;
import defpackage.jv1;
import defpackage.n01;
import defpackage.o2;
import defpackage.oe;
import defpackage.st2;
import defpackage.tc3;
import defpackage.u1;
import defpackage.vq2;
import defpackage.wi;
import defpackage.xc3;
import defpackage.xi;
import defpackage.xk1;
import defpackage.ya;
import defpackage.yi;
import defpackage.yw;
import defpackage.zi;
import defpackage.zj1;
import defpackage.zk1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends yw implements zj1 {
    public final bj A;
    public final ValueAnimator B;
    public int C;
    public int D;
    public int E;
    public float F;
    public int G;
    public final float H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public boolean M;
    public int N;
    public xc3 O;
    public boolean P;
    public int Q;
    public boolean R;
    public final float S;
    public int T;
    public int U;
    public int V;
    public WeakReference W;
    public WeakReference X;
    public WeakReference Y;
    public WeakReference Z;
    public final int a;
    public final ArrayList a0;
    public boolean b;
    public VelocityTracker b0;
    public final float c;
    public dk1 c0;
    public final int d;
    public int d0;
    public int e;
    public int e0;
    public boolean f;
    public boolean f0;
    public int g;
    public HashMap g0;
    public final int h;
    public final SparseIntArray h0;
    public final zk1 i;
    public final yi i0;
    public final ColorStateList j;
    public final int k;
    public int l;
    public int m;
    public boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public int v;
    public int w;
    public final boolean x;
    public final vq2 y;
    public boolean z;

    public BottomSheetBehavior() {
        this.a = 0;
        this.b = true;
        this.k = -1;
        this.l = -1;
        this.A = new bj(this);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = true;
        this.N = 4;
        this.S = 0.1f;
        this.a0 = new ArrayList();
        this.e0 = -1;
        this.h0 = new SparseIntArray();
        this.i0 = new yi(this, 0);
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        this.a = 0;
        this.b = true;
        this.k = -1;
        this.l = -1;
        this.A = new bj(this);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = true;
        this.N = 4;
        this.S = 0.1f;
        this.a0 = new ArrayList();
        this.e0 = -1;
        this.h0 = new SparseIntArray();
        this.i0 = new yi(this, 0);
        this.h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a42.e);
        if (obtainStyledAttributes.hasValue(3)) {
            this.j = f00.D(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(22)) {
            this.y = vq2.c(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        vq2 vq2Var = this.y;
        if (vq2Var != null) {
            zk1 zk1Var = new zk1(vq2Var);
            this.i = zk1Var;
            zk1Var.l(context);
            ColorStateList colorStateList = this.j;
            if (colorStateList != null) {
                this.i.o(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.i.setTint(typedValue.data);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(y(), 1.0f);
        this.B = ofFloat;
        ofFloat.setDuration(500L);
        this.B.addUpdateListener(new wi(0, this));
        this.H = obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            this.k = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.l = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(10);
        if (peekValue == null || (i = peekValue.data) != -1) {
            O(obtainStyledAttributes.getDimensionPixelSize(10, -1));
        } else {
            O(i);
        }
        N(obtainStyledAttributes.getBoolean(9, false));
        this.n = obtainStyledAttributes.getBoolean(14, false);
        L(obtainStyledAttributes.getBoolean(7, true));
        this.J = obtainStyledAttributes.getBoolean(13, false);
        this.K = obtainStyledAttributes.getBoolean(4, true);
        this.L = obtainStyledAttributes.getBoolean(5, true);
        this.a = obtainStyledAttributes.getInt(11, 0);
        M(obtainStyledAttributes.getFloat(8, 0.5f));
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(6);
        if (peekValue2 == null || peekValue2.type != 16) {
            K(obtainStyledAttributes.getDimensionPixelOffset(6, 0));
        } else {
            K(peekValue2.data);
        }
        this.d = obtainStyledAttributes.getInt(12, 500);
        this.o = obtainStyledAttributes.getBoolean(18, false);
        this.p = obtainStyledAttributes.getBoolean(19, false);
        this.q = obtainStyledAttributes.getBoolean(20, false);
        this.r = obtainStyledAttributes.getBoolean(21, true);
        this.s = obtainStyledAttributes.getBoolean(15, false);
        this.t = obtainStyledAttributes.getBoolean(16, false);
        this.u = obtainStyledAttributes.getBoolean(17, false);
        this.x = obtainStyledAttributes.getBoolean(24, true);
        obtainStyledAttributes.recycle();
        this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static View C(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View C = C(viewGroup.getChildAt(i));
            if (C != null) {
                return C;
            }
        }
        return null;
    }

    public static BottomSheetBehavior D(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof bx)) {
            ya.i("The view is not a child of CoordinatorLayout");
            return null;
        }
        yw ywVar = ((bx) layoutParams).a;
        if (ywVar instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) ywVar;
        }
        ya.i("The view is not associated with BottomSheetBehavior");
        return null;
    }

    public static int E(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    public final void A(View view, int i) {
        if (view == null) {
            return;
        }
        tc3.m(view, 524288);
        tc3.j(view, 0);
        tc3.m(view, 262144);
        tc3.j(view, 0);
        tc3.m(view, 1048576);
        tc3.j(view, 0);
        SparseIntArray sparseIntArray = this.h0;
        int i2 = sparseIntArray.get(i, -1);
        if (i2 != -1) {
            tc3.m(view, i2);
            tc3.j(view, 0);
            sparseIntArray.delete(i);
        }
    }

    public final void B(int i) {
        float f;
        float f2;
        View view = (View) this.W.get();
        if (view != null) {
            ArrayList arrayList = this.a0;
            if (arrayList.isEmpty()) {
                return;
            }
            int i2 = this.G;
            if (i > i2 || i2 == F()) {
                int i3 = this.G;
                f = i3 - i;
                f2 = this.V - i3;
            } else {
                int i4 = this.G;
                f = i4 - i;
                f2 = i4 - F();
            }
            float f3 = f / f2;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                ((zi) arrayList.get(i5)).b(view, f3);
            }
        }
    }

    public final int F() {
        if (this.b) {
            return this.D;
        }
        return Math.max(this.C, this.r ? 0 : this.w);
    }

    public final int G(int i) {
        if (i == 3) {
            return F();
        }
        if (i == 4) {
            return this.G;
        }
        if (i == 5) {
            return this.V;
        }
        if (i == 6) {
            return this.E;
        }
        ya.i(jv1.d(i, "Invalid state to get top offset: "));
        return 0;
    }

    public final boolean H() {
        WeakReference weakReference = this.W;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.W.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void I(zi ziVar) {
        this.a0.remove(ziVar);
    }

    public final void J(gj gjVar) {
        WeakReference weakReference;
        if (gjVar != null || (weakReference = this.X) == null) {
            this.X = new WeakReference(gjVar);
            U(gjVar, 1);
        } else {
            A((View) weakReference.get(), 1);
            this.X = null;
        }
    }

    public final void K(int i) {
        if (i < 0) {
            ya.i("offset must be greater than or equal to 0");
        } else {
            this.C = i;
            V(this.N, true);
        }
    }

    public final void L(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        if (this.W != null) {
            x();
        }
        Q((this.b && this.N == 6) ? 3 : this.N);
        V(this.N, true);
        T();
    }

    public final void M(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            ya.i("ratio must be a float value between 0 and 1");
            return;
        }
        this.F = f;
        if (this.W != null) {
            this.E = (int) ((1.0f - f) * this.V);
        }
    }

    public final void N(boolean z) {
        if (this.I != z) {
            this.I = z;
            if (!z && this.N == 5) {
                P(4);
            }
            T();
        }
    }

    public final void O(int i) {
        boolean z = this.f;
        if (i == -1) {
            if (z) {
                return;
            } else {
                this.f = true;
            }
        } else {
            if (!z && this.e == i) {
                return;
            }
            this.f = false;
            this.e = Math.max(0, i);
        }
        X();
    }

    public final void P(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(st2.o(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.I && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.b && G(i) <= this.D) ? 3 : i;
        WeakReference weakReference = this.W;
        if (weakReference == null || weakReference.get() == null) {
            Q(i);
            return;
        }
        View view = (View) this.W.get();
        fa faVar = new fa(this, view, i2);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
            view.post(faVar);
        } else {
            faVar.run();
        }
    }

    public final void Q(int i) {
        View view;
        if (this.N == i) {
            return;
        }
        this.N = i;
        if (i != 4 && i != 3 && i != 6) {
            boolean z = this.I;
        }
        WeakReference weakReference = this.W;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = 0;
        if (i == 3) {
            W(true);
        } else if (i == 6 || i == 5 || i == 4) {
            W(false);
        }
        V(i, true);
        while (true) {
            ArrayList arrayList = this.a0;
            if (i2 >= arrayList.size()) {
                T();
                return;
            } else {
                ((zi) arrayList.get(i2)).c(view, i);
                i2++;
            }
        }
    }

    public final boolean R(View view, float f) {
        if (this.J) {
            return true;
        }
        if (view.getTop() < this.G) {
            return false;
        }
        return Math.abs(((f * this.S) + ((float) view.getTop())) - ((float) this.G)) / ((float) z()) > 0.5f;
    }

    public final void S(int i, View view, boolean z) {
        int G = G(i);
        xc3 xc3Var = this.O;
        if (xc3Var == null || (!z ? xc3Var.s(view, view.getLeft(), G) : xc3Var.q(view.getLeft(), G))) {
            Q(i);
            return;
        }
        Q(2);
        V(i, true);
        this.A.a(i);
    }

    public final void T() {
        WeakReference weakReference = this.W;
        if (weakReference != null) {
            U((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.X;
        if (weakReference2 != null) {
            U((View) weakReference2.get(), 1);
        }
    }

    public final void U(View view, int i) {
        int i2;
        int i3;
        if (view == null) {
            return;
        }
        A(view, i);
        int i4 = 2;
        if (!this.b && this.N != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            f4 f4Var = new f4(r4, i4, this);
            ArrayList h = tc3.h(view);
            int i5 = 0;
            while (true) {
                if (i5 >= h.size()) {
                    int i6 = 0;
                    int i7 = -1;
                    while (true) {
                        int[] iArr = tc3.d;
                        if (i6 >= 32 || i7 != -1) {
                            break;
                        }
                        int i8 = iArr[i6];
                        boolean z = true;
                        for (int i9 = 0; i9 < h.size(); i9++) {
                            z &= ((u1) h.get(i9)).a() != i8;
                        }
                        if (z) {
                            i7 = i8;
                        }
                        i6++;
                    }
                    i2 = i7;
                } else {
                    if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((u1) h.get(i5)).a).getLabel())) {
                        i2 = ((u1) h.get(i5)).a();
                        break;
                    }
                    i5++;
                }
            }
            if (i2 != -1) {
                i3 = i2;
                u1 u1Var = new u1(null, i3, string, f4Var, null);
                j1 e = tc3.e(view);
                if (e == null) {
                    e = new j1();
                }
                tc3.p(view, e);
                tc3.m(view, u1Var.a());
                tc3.h(view).add(u1Var);
                tc3.j(view, 0);
            } else {
                i3 = i2;
            }
            this.h0.put(i, i3);
        }
        if (this.I) {
            int i10 = 5;
            if (this.N != 5) {
                tc3.n(view, u1.m, null, new f4(i10, i4, this));
            }
        }
        int i11 = this.N;
        int i12 = 4;
        int i13 = 3;
        if (i11 == 3) {
            tc3.n(view, u1.l, null, new f4(this.b ? 4 : 6, i4, this));
            return;
        }
        if (i11 == 4) {
            tc3.n(view, u1.k, null, new f4(this.b ? 3 : 6, i4, this));
        } else {
            if (i11 != 6) {
                return;
            }
            tc3.n(view, u1.l, null, new f4(i12, i4, this));
            tc3.n(view, u1.k, null, new f4(i13, i4, this));
        }
    }

    public final void V(int i, boolean z) {
        zk1 zk1Var;
        if (i == 2) {
            return;
        }
        boolean z2 = this.N == 3 && (this.x || H());
        if (this.z == z2 || (zk1Var = this.i) == null) {
            return;
        }
        this.z = z2;
        ValueAnimator valueAnimator = this.B;
        if (z && valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(zk1Var.i.j, z2 ? y() : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float y = this.z ? y() : 1.0f;
        xk1 xk1Var = zk1Var.i;
        if (xk1Var.j != y) {
            xk1Var.j = y;
            zk1Var.m = true;
            zk1Var.n = true;
            zk1Var.invalidateSelf();
        }
    }

    public final void W(boolean z) {
        WeakReference weakReference = this.W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.g0 != null) {
                    return;
                } else {
                    this.g0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.W.get() && z) {
                    this.g0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.g0 = null;
        }
    }

    public final void X() {
        View view;
        if (this.W != null) {
            x();
            if (this.N != 4 || (view = (View) this.W.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // defpackage.zj1
    public final void a() {
        dk1 dk1Var = this.c0;
        if (dk1Var == null) {
            return;
        }
        int i = dk1Var.d;
        int i2 = dk1Var.c;
        oe oeVar = dk1Var.f;
        dk1Var.f = null;
        if (oeVar != null) {
            float f = oeVar.c;
            if (Build.VERSION.SDK_INT >= 34) {
                if (!this.I) {
                    AnimatorSet a = dk1Var.a();
                    a.setDuration(c6.c(i2, i, f));
                    a.start();
                    P(4);
                    return;
                }
                o2 o2Var = new o2(2, this);
                View view = dk1Var.b;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
                ofFloat.setInterpolator(new jh0(1));
                ofFloat.setDuration(c6.c(i2, i, f));
                ofFloat.addListener(new o2(6, dk1Var));
                ofFloat.addListener(o2Var);
                ofFloat.start();
                return;
            }
        }
        P(this.I ? 5 : 4);
    }

    @Override // defpackage.zj1
    public final void b(oe oeVar) {
        dk1 dk1Var = this.c0;
        if (dk1Var == null) {
            return;
        }
        if (dk1Var.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        oe oeVar2 = dk1Var.f;
        dk1Var.f = oeVar;
        if (oeVar2 == null) {
            return;
        }
        dk1Var.b(oeVar.c);
    }

    @Override // defpackage.zj1
    public final void c(oe oeVar) {
        dk1 dk1Var = this.c0;
        if (dk1Var == null) {
            return;
        }
        dk1Var.f = oeVar;
    }

    @Override // defpackage.zj1
    public final void d() {
        dk1 dk1Var = this.c0;
        if (dk1Var == null) {
            return;
        }
        if (dk1Var.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        oe oeVar = dk1Var.f;
        dk1Var.f = null;
        if (oeVar == null) {
            return;
        }
        AnimatorSet a = dk1Var.a();
        a.setDuration(dk1Var.e);
        a.start();
    }

    @Override // defpackage.yw
    public final void g(bx bxVar) {
        this.W = null;
        this.O = null;
        this.c0 = null;
    }

    @Override // defpackage.yw
    public final void j() {
        this.W = null;
        this.O = null;
        this.c0 = null;
    }

    @Override // defpackage.yw
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i;
        xc3 xc3Var;
        if (!view.isShown() || !this.K) {
            this.P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.d0 = -1;
            this.e0 = -1;
            VelocityTracker velocityTracker = this.b0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.b0 = null;
            }
        }
        if (this.b0 == null) {
            this.b0 = VelocityTracker.obtain();
        }
        this.b0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.e0 = y;
            if (this.N != 2) {
                WeakReference weakReference = this.Z;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.o(view2, x, y)) {
                    this.d0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    int i2 = this.e0;
                    WeakReference weakReference2 = this.Y;
                    View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
                    if (view3 == null || !coordinatorLayout.o(view3, x, i2)) {
                        this.f0 = true;
                    }
                }
            }
            this.P = this.d0 == -1 && !coordinatorLayout.o(view, x, this.e0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f0 = false;
            this.d0 = -1;
            if (this.P) {
                this.P = false;
                return false;
            }
        }
        if (this.P || (xc3Var = this.O) == null || !xc3Var.r(motionEvent)) {
            WeakReference weakReference3 = this.Z;
            View view4 = weakReference3 != null ? (View) weakReference3.get() : null;
            if (actionMasked != 2 || view4 == null || this.P || this.N == 1 || coordinatorLayout.o(view4, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.O == null || (i = this.e0) == -1 || Math.abs(i - motionEvent.getY()) <= this.O.b) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.yw
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i2 = 0;
        if (this.W == null) {
            this.g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z = (Build.VERSION.SDK_INT < 29 || this.n || this.f) ? false : true;
            if (this.o || this.p || this.q || this.s || this.t || this.u || z) {
                a21.t(view, new xi(this, z, 0));
            }
            tc3.r(view, new n01(view));
            this.W = new WeakReference(view);
            this.c0 = new dk1(view);
            zk1 zk1Var = this.i;
            if (zk1Var != null) {
                view.setBackground(zk1Var);
                float f = this.H;
                if (f == -1.0f) {
                    f = view.getElevation();
                }
                zk1Var.n(f);
            } else {
                ColorStateList colorStateList = this.j;
                if (colorStateList != null) {
                    view.setBackgroundTintList(colorStateList);
                }
            }
            T();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.O == null) {
            this.O = new xc3(coordinatorLayout.getContext(), coordinatorLayout, this.i0);
        }
        int top = view.getTop();
        coordinatorLayout.q(view, i);
        this.U = coordinatorLayout.getWidth();
        this.V = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.T = height;
        int i3 = this.V;
        int i4 = i3 - height;
        int i5 = this.w;
        if (i4 < i5) {
            int i6 = this.l;
            if (this.r) {
                if (i6 != -1) {
                    i3 = Math.min(i3, i6);
                }
                this.T = i3;
            } else {
                int i7 = i3 - i5;
                if (i6 != -1) {
                    i7 = Math.min(i7, i6);
                }
                this.T = i7;
            }
        }
        this.D = Math.max(0, this.V - this.T);
        this.E = (int) ((1.0f - this.F) * this.V);
        x();
        int i8 = this.N;
        if (i8 == 3) {
            int F = F();
            WeakHashMap weakHashMap = tc3.a;
            view.offsetTopAndBottom(F);
        } else if (i8 == 6) {
            int i9 = this.E;
            WeakHashMap weakHashMap2 = tc3.a;
            view.offsetTopAndBottom(i9);
        } else if (this.I && i8 == 5) {
            int i10 = this.V;
            WeakHashMap weakHashMap3 = tc3.a;
            view.offsetTopAndBottom(i10);
        } else if (i8 == 4) {
            int i11 = this.G;
            WeakHashMap weakHashMap4 = tc3.a;
            view.offsetTopAndBottom(i11);
        } else if (i8 == 1 || i8 == 2) {
            int top2 = top - view.getTop();
            WeakHashMap weakHashMap5 = tc3.a;
            view.offsetTopAndBottom(top2);
        }
        V(this.N, false);
        this.Z = new WeakReference(C(view));
        while (true) {
            ArrayList arrayList = this.a0;
            if (i2 >= arrayList.size()) {
                return true;
            }
            ((zi) arrayList.get(i2)).a(view);
            i2++;
        }
    }

    @Override // defpackage.yw
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(E(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.k, marginLayoutParams.width), E(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.l, marginLayoutParams.height));
        return true;
    }

    @Override // defpackage.yw
    public final boolean n(View view) {
        WeakReference weakReference = this.Z;
        return (weakReference == null || view != weakReference.get() || this.N == 3 || this.M) ? false : true;
    }

    @Override // defpackage.yw
    public final void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference weakReference = this.Z;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != view3) {
            return;
        }
        int top = view.getTop();
        int i4 = top - i2;
        boolean z = this.L;
        if (i2 > 0) {
            if (!this.R && !z && view2 == view3 && view2.canScrollVertically(1)) {
                this.M = true;
                return;
            }
            if (i4 < F()) {
                int F = top - F();
                iArr[1] = F;
                WeakHashMap weakHashMap = tc3.a;
                view.offsetTopAndBottom(-F);
                Q(3);
            } else {
                if (!this.K) {
                    return;
                }
                iArr[1] = i2;
                WeakHashMap weakHashMap2 = tc3.a;
                view.offsetTopAndBottom(-i2);
                Q(1);
            }
        } else if (i2 < 0) {
            boolean canScrollVertically = view2.canScrollVertically(-1);
            if (!this.R && !z && view2 == view3 && canScrollVertically) {
                this.M = true;
                return;
            }
            if (!canScrollVertically) {
                int i5 = this.G;
                if (i4 > i5 && !this.I) {
                    int i6 = top - i5;
                    iArr[1] = i6;
                    WeakHashMap weakHashMap3 = tc3.a;
                    view.offsetTopAndBottom(-i6);
                    Q(4);
                } else {
                    if (!this.K) {
                        return;
                    }
                    iArr[1] = i2;
                    WeakHashMap weakHashMap4 = tc3.a;
                    view.offsetTopAndBottom(-i2);
                    Q(1);
                }
            }
        }
        B(view.getTop());
        this.Q = i2;
        this.R = true;
        this.M = false;
    }

    @Override // defpackage.yw
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
    }

    @Override // defpackage.yw
    public final void r(View view, Parcelable parcelable) {
        aj ajVar = (aj) parcelable;
        int i = this.a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.e = ajVar.k;
            }
            if (i == -1 || (i & 2) == 2) {
                this.b = ajVar.l;
            }
            if (i == -1 || (i & 4) == 4) {
                this.I = ajVar.m;
            }
            if (i == -1 || (i & 8) == 8) {
                this.J = ajVar.n;
            }
        }
        int i2 = ajVar.j;
        if (i2 == 1 || i2 == 2) {
            this.N = 4;
        } else {
            this.N = i2;
        }
    }

    @Override // defpackage.yw
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new aj(this);
    }

    @Override // defpackage.yw
    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        this.Q = 0;
        this.R = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r4.getTop() <= r2.E) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        if (java.lang.Math.abs(r3 - r2.D) < java.lang.Math.abs(r3 - r2.G)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        if (r3 < java.lang.Math.abs(r3 - r2.G)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0090, code lost:
    
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.G)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ac, code lost:
    
        if (java.lang.Math.abs(r3 - r2.E) < java.lang.Math.abs(r3 - r2.G)) goto L50;
     */
    @Override // defpackage.yw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.F()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.Q(r0)
            return
        Lf:
            java.lang.ref.WeakReference r3 = r2.Z
            if (r3 == 0) goto Lb5
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto Lb5
            boolean r3 = r2.R
            if (r3 != 0) goto L1f
            goto Lb5
        L1f:
            int r3 = r2.Q
            r5 = 6
            if (r3 <= 0) goto L34
            boolean r3 = r2.b
            if (r3 == 0) goto L2a
            goto Laf
        L2a:
            int r3 = r4.getTop()
            int r6 = r2.E
            if (r3 <= r6) goto Laf
            goto Lae
        L34:
            boolean r3 = r2.I
            if (r3 == 0) goto L55
            android.view.VelocityTracker r3 = r2.b0
            if (r3 != 0) goto L3e
            r3 = 0
            goto L4d
        L3e:
            r6 = 1000(0x3e8, float:1.401E-42)
            float r1 = r2.c
            r3.computeCurrentVelocity(r6, r1)
            android.view.VelocityTracker r3 = r2.b0
            int r6 = r2.d0
            float r3 = r3.getYVelocity(r6)
        L4d:
            boolean r3 = r2.R(r4, r3)
            if (r3 == 0) goto L55
            r0 = 5
            goto Laf
        L55:
            int r3 = r2.Q
            r6 = 4
            if (r3 != 0) goto L93
            int r3 = r4.getTop()
            boolean r1 = r2.b
            if (r1 == 0) goto L74
            int r5 = r2.D
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.G
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L97
            goto Laf
        L74:
            int r1 = r2.E
            if (r3 >= r1) goto L83
            int r6 = r2.G
            int r6 = r3 - r6
            int r6 = java.lang.Math.abs(r6)
            if (r3 >= r6) goto Lae
            goto Laf
        L83:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.G
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
            goto Lae
        L93:
            boolean r3 = r2.b
            if (r3 == 0) goto L99
        L97:
            r0 = r6
            goto Laf
        L99:
            int r3 = r4.getTop()
            int r0 = r2.E
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.G
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
        Lae:
            r0 = r5
        Laf:
            r3 = 0
            r2.S(r0, r4, r3)
            r2.R = r3
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.u(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // defpackage.yw
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.N;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        xc3 xc3Var = this.O;
        if (xc3Var != null && (this.K || i == 1)) {
            xc3Var.k(motionEvent);
        }
        if (actionMasked == 0) {
            this.d0 = -1;
            this.e0 = -1;
            VelocityTracker velocityTracker = this.b0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.b0 = null;
            }
        }
        if (this.b0 == null) {
            this.b0 = VelocityTracker.obtain();
        }
        this.b0.addMovement(motionEvent);
        if (this.O != null && ((this.K || this.N == 1) && actionMasked == 2 && !this.P)) {
            float abs = Math.abs(this.e0 - motionEvent.getY());
            xc3 xc3Var2 = this.O;
            if (abs > xc3Var2.b) {
                xc3Var2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.P;
    }

    public final void w(zi ziVar) {
        ArrayList arrayList = this.a0;
        if (arrayList.contains(ziVar)) {
            return;
        }
        arrayList.add(ziVar);
    }

    public final void x() {
        int z = z();
        boolean z2 = this.b;
        int i = this.V;
        if (z2) {
            this.G = Math.max(i - z, this.D);
        } else {
            this.G = i - z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float y() {
        /*
            r5 = this;
            r0 = 0
            zk1 r1 = r5.i
            if (r1 == 0) goto L85
            java.lang.ref.WeakReference r2 = r5.W
            if (r2 == 0) goto L85
            java.lang.Object r2 = r2.get()
            if (r2 == 0) goto L85
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r2 < r3) goto L85
            java.lang.ref.WeakReference r2 = r5.W
            java.lang.Object r2 = r2.get()
            android.view.View r2 = (android.view.View) r2
            boolean r5 = r5.H()
            if (r5 == 0) goto L85
            android.view.WindowInsets r5 = r2.getRootWindowInsets()
            if (r5 == 0) goto L85
            float[] r2 = r1.J
            if (r2 == 0) goto L31
            r3 = 3
            r2 = r2[r3]
            goto L3f
        L31:
            xk1 r2 = r1.i
            vq2 r2 = r2.a
            sx r2 = r2.e
            android.graphics.RectF r3 = r1.h()
            float r2 = r2.a(r3)
        L3f:
            android.view.RoundedCorner r3 = defpackage.eg.r(r5)
            if (r3 == 0) goto L54
            int r3 = defpackage.eg.c(r3)
            float r3 = (float) r3
            int r4 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r4 <= 0) goto L54
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 <= 0) goto L54
            float r3 = r3 / r2
            goto L55
        L54:
            r3 = r0
        L55:
            float[] r2 = r1.J
            if (r2 == 0) goto L5d
            r1 = 0
            r1 = r2[r1]
            goto L6b
        L5d:
            xk1 r2 = r1.i
            vq2 r2 = r2.a
            sx r2 = r2.f
            android.graphics.RectF r1 = r1.h()
            float r1 = r2.a(r1)
        L6b:
            android.view.RoundedCorner r5 = defpackage.eg.C(r5)
            if (r5 == 0) goto L80
            int r5 = defpackage.eg.c(r5)
            float r5 = (float) r5
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 <= 0) goto L80
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 <= 0) goto L80
            float r0 = r5 / r1
        L80:
            float r5 = java.lang.Math.max(r3, r0)
            return r5
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.y():float");
    }

    public final int z() {
        int i;
        int i2;
        int i3;
        if (this.f) {
            i = Math.min(Math.max(this.g, this.V - ((this.U * 9) / 16)), this.T);
            i2 = this.v;
        } else {
            if (!this.n && !this.o && (i3 = this.m) > 0) {
                return Math.max(this.e, i3 + this.h);
            }
            i = this.e;
            i2 = this.v;
        }
        return i + i2;
    }
}
