package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class mz2 extends ViewGroup implements rr1, qr1, or1 {
    public static final int[] R = {R.attr.enabled};
    public final qp A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public final up G;
    public gz2 H;
    public gz2 I;
    public hz2 J;
    public hz2 K;
    public boolean L;
    public int M;
    public boolean N;
    public final yn2 O;
    public final iz2 P;
    public final iz2 Q;
    public View h;
    public kz2 i;
    public boolean j;
    public final int k;
    public float l;
    public float m;
    public final uc n;
    public final pr1 o;
    public final int[] p;
    public final int[] q;
    public final int[] r;
    public boolean s;
    public final int t;
    public int u;
    public float v;
    public float w;
    public boolean x;
    public int y;
    public final DecelerateInterpolator z;

    public mz2(v23 v23Var) {
        super(v23Var, null);
        this.j = false;
        this.l = -1.0f;
        this.p = new int[2];
        this.q = new int[2];
        this.r = new int[2];
        this.y = -1;
        this.B = -1;
        yb2 yb2Var = (yb2) this;
        int i = 1;
        this.O = new yn2(yb2Var, i);
        this.P = new iz2(yb2Var, 0);
        this.Q = new iz2(yb2Var, i);
        this.k = ViewConfiguration.get(v23Var).getScaledTouchSlop();
        this.t = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.z = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.M = (int) (displayMetrics.density * 40.0f);
        qp qpVar = new qp(getContext());
        float f = qpVar.getContext().getResources().getDisplayMetrics().density;
        TypedArray obtainStyledAttributes = qpVar.getContext().obtainStyledAttributes(z32.a);
        qpVar.i = obtainStyledAttributes.getColor(0, -328966);
        obtainStyledAttributes.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        WeakHashMap weakHashMap = tc3.a;
        qpVar.setElevation(f * 4.0f);
        shapeDrawable.getPaint().setColor(qpVar.i);
        qpVar.setBackground(shapeDrawable);
        this.A = qpVar;
        up upVar = new up(getContext());
        this.G = upVar;
        upVar.c(1);
        this.A.setImageDrawable(this.G);
        this.A.setVisibility(8);
        addView(this.A);
        setChildrenDrawingOrderEnabled(true);
        int i2 = (int) (displayMetrics.density * 64.0f);
        this.E = i2;
        this.l = i2;
        this.n = new uc();
        this.o = new pr1(this);
        setNestedScrollingEnabled(true);
        int i3 = -this.M;
        this.u = i3;
        this.D = i3;
        h(1.0f);
        TypedArray obtainStyledAttributes2 = v23Var.obtainStyledAttributes((AttributeSet) null, R);
        setEnabled(obtainStyledAttributes2.getBoolean(0, true));
        obtainStyledAttributes2.recycle();
    }

    private void setColorViewAlpha(int i) {
        this.A.getBackground().setAlpha(i);
        this.G.setAlpha(i);
    }

    @Override // defpackage.qr1
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.qr1
    public final void b(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // defpackage.qr1
    public final void c(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    public abstract boolean d();

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.o.a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.o.b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.o.c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.o.d(i, i2, i3, i4, iArr, 0, null);
    }

    public final void e() {
        if (this.h == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.A)) {
                    this.h = childAt;
                    return;
                }
            }
        }
    }

    public final void f(float f) {
        if (f > this.l) {
            k(true, true);
            return;
        }
        this.j = false;
        up upVar = this.G;
        tp tpVar = upVar.h;
        tpVar.e = 0.0f;
        tpVar.f = 0.0f;
        upVar.invalidateSelf();
        yn2 yn2Var = new yn2(this, 2);
        this.C = this.u;
        iz2 iz2Var = this.Q;
        iz2Var.reset();
        iz2Var.setDuration(200L);
        iz2Var.setInterpolator(this.z);
        qp qpVar = this.A;
        qpVar.h = yn2Var;
        qpVar.clearAnimation();
        qpVar.startAnimation(iz2Var);
        tp tpVar2 = upVar.h;
        if (tpVar2.n) {
            tpVar2.n = false;
        }
        upVar.invalidateSelf();
    }

    public final void g(float f) {
        float f2;
        hz2 hz2Var;
        hz2 hz2Var2;
        up upVar = this.G;
        tp tpVar = upVar.h;
        if (!tpVar.n) {
            tpVar.n = true;
        }
        upVar.invalidateSelf();
        float min = Math.min(1.0f, Math.abs(f / this.l));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.l;
        int i = this.F;
        if (i > 0) {
            f2 = i;
        } else {
            boolean z = this.N;
            int i2 = this.E;
            if (z) {
                i2 -= this.D;
            }
            f2 = i2;
        }
        double max2 = Math.max(0.0f, Math.min(abs, f2 * 2.0f) / f2) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i3 = this.D + ((int) ((f2 * min) + (f2 * pow * 2.0f)));
        qp qpVar = this.A;
        if (qpVar.getVisibility() != 0) {
            qpVar.setVisibility(0);
        }
        qpVar.setScaleX(1.0f);
        qpVar.setScaleY(1.0f);
        if (f < this.l) {
            if (upVar.h.t > 76 && ((hz2Var2 = this.J) == null || !hz2Var2.hasStarted() || hz2Var2.hasEnded())) {
                hz2 hz2Var3 = new hz2(this, upVar.h.t, 76);
                hz2Var3.setDuration(300L);
                qpVar.h = null;
                qpVar.clearAnimation();
                qpVar.startAnimation(hz2Var3);
                this.J = hz2Var3;
            }
        } else if (upVar.h.t < 255 && ((hz2Var = this.K) == null || !hz2Var.hasStarted() || hz2Var.hasEnded())) {
            hz2 hz2Var4 = new hz2(this, upVar.h.t, 255);
            hz2Var4.setDuration(300L);
            qpVar.h = null;
            qpVar.clearAnimation();
            qpVar.startAnimation(hz2Var4);
            this.K = hz2Var4;
        }
        float min2 = Math.min(0.8f, max * 0.8f);
        tp tpVar2 = upVar.h;
        tpVar2.e = 0.0f;
        tpVar2.f = min2;
        upVar.invalidateSelf();
        float min3 = Math.min(1.0f, max);
        tp tpVar3 = upVar.h;
        if (min3 != tpVar3.p) {
            tpVar3.p = min3;
        }
        upVar.invalidateSelf();
        upVar.h.g = ((pow * 2.0f) + ((max * 0.4f) - 0.25f)) * 0.5f;
        upVar.invalidateSelf();
        setTargetOffsetTopAndBottom(i3 - this.u);
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        int i3 = this.B;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        uc ucVar = this.n;
        return ucVar.b | ucVar.a;
    }

    public int getProgressCircleDiameter() {
        return this.M;
    }

    public int getProgressViewEndOffset() {
        return this.E;
    }

    public int getProgressViewStartOffset() {
        return this.D;
    }

    public final void h(float f) {
        setTargetOffsetTopAndBottom((this.C + ((int) ((this.D - r0) * f))) - this.A.getTop());
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.o.f(0);
    }

    public final void i() {
        this.A.clearAnimation();
        this.G.stop();
        this.A.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.D - this.u);
        this.u = this.A.getTop();
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.o.d;
    }

    @Override // defpackage.rr1
    public final void j(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i5 != 0) {
            return;
        }
        int i6 = iArr[1];
        if (i5 == 0) {
            this.o.d(i, i2, i3, i4, this.q, i5, iArr);
        }
        int i7 = i4 - (iArr[1] - i6);
        if ((i7 == 0 ? this.q[1] + i4 : i7) >= 0 || d()) {
            return;
        }
        float abs = this.m + Math.abs(r12);
        this.m = abs;
        g(abs);
        iArr[1] = iArr[1] + i7;
    }

    public final void k(boolean z, boolean z2) {
        if (this.j != z) {
            this.L = z2;
            e();
            this.j = z;
            qp qpVar = this.A;
            yn2 yn2Var = this.O;
            if (!z) {
                gz2 gz2Var = new gz2(this, 1);
                this.I = gz2Var;
                gz2Var.setDuration(150L);
                qpVar.h = yn2Var;
                qpVar.clearAnimation();
                qpVar.startAnimation(this.I);
                return;
            }
            this.C = this.u;
            iz2 iz2Var = this.P;
            iz2Var.reset();
            iz2Var.setDuration(200L);
            iz2Var.setInterpolator(this.z);
            if (yn2Var != null) {
                qpVar.h = yn2Var;
            }
            qpVar.clearAnimation();
            qpVar.startAnimation(iz2Var);
        }
    }

    @Override // defpackage.qr1
    public final void l(View view, int i, int i2, int i3, int i4, int i5) {
        j(view, i, i2, i3, i4, i5, this.r);
    }

    @Override // defpackage.qr1
    public final boolean m(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            return onStartNestedScroll(view, view2, i);
        }
        return false;
    }

    public final void n(float f) {
        float f2 = this.w;
        float f3 = f - f2;
        float f4 = this.k;
        if (f3 <= f4 || this.x) {
            return;
        }
        this.v = f2 + f4;
        this.x = true;
        this.G.setAlpha(76);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e();
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !d() && !this.j && !this.s) {
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        int i = this.y;
                        if (i == -1) {
                            Log.e("mz2", "Got ACTION_MOVE event but don't have an active pointer id.");
                            return false;
                        }
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        if (findPointerIndex >= 0) {
                            n(motionEvent.getY(findPointerIndex));
                        }
                    } else if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            int actionIndex = motionEvent.getActionIndex();
                            if (motionEvent.getPointerId(actionIndex) == this.y) {
                                this.y = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            }
                        }
                    }
                    return this.x;
                }
                this.x = false;
                this.y = -1;
                return this.x;
            }
            setTargetOffsetTopAndBottom(this.D - this.A.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.y = pointerId;
            this.x = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 >= 0) {
                this.w = motionEvent.getY(findPointerIndex2);
                return this.x;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.h == null) {
            e();
        }
        View view = this.h;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.A.getMeasuredWidth();
        int measuredHeight2 = this.A.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.u;
        this.A.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.h == null) {
            e();
        }
        View view = this.h;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.A.measure(View.MeasureSpec.makeMeasureSpec(this.M, 1073741824), View.MeasureSpec.makeMeasureSpec(this.M, 1073741824));
        this.B = -1;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3) == this.A) {
                this.B = i3;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.o.a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.o.b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.m;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = (int) f;
                    this.m = 0.0f;
                } else {
                    this.m = f - f2;
                    iArr[1] = i2;
                }
                g(this.m);
            }
        }
        if (this.N && i2 > 0 && this.m == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.A.setVisibility(8);
        }
        int i3 = i - iArr[0];
        int i4 = i2 - iArr[1];
        int[] iArr2 = this.p;
        if (dispatchNestedPreScroll(i3, i4, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        j(view, i, i2, i3, i4, 0, this.r);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.n.a = i;
        startNestedScroll(i & 2);
        this.m = 0.0f;
        this.s = true;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        lz2 lz2Var = (lz2) parcelable;
        super.onRestoreInstanceState(lz2Var.getSuperState());
        setRefreshing(lz2Var.h);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new lz2(super.onSaveInstanceState(), this.j);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return (!isEnabled() || this.j || (i & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.n.a = 0;
        this.s = false;
        float f = this.m;
        if (f > 0.0f) {
            f(f);
            this.m = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !d() && !this.j && !this.s) {
            if (actionMasked == 0) {
                this.y = motionEvent.getPointerId(0);
                this.x = false;
                return true;
            }
            if (actionMasked == 1) {
                int findPointerIndex = motionEvent.findPointerIndex(this.y);
                if (findPointerIndex < 0) {
                    Log.e("mz2", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.x) {
                    float y = (motionEvent.getY(findPointerIndex) - this.v) * 0.5f;
                    this.x = false;
                    f(y);
                }
                this.y = -1;
                return false;
            }
            if (actionMasked == 2) {
                int findPointerIndex2 = motionEvent.findPointerIndex(this.y);
                if (findPointerIndex2 < 0) {
                    Log.e("mz2", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = motionEvent.getY(findPointerIndex2);
                n(y2);
                if (this.x) {
                    float f = (y2 - this.v) * 0.5f;
                    if (f > 0.0f) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        g(f);
                    }
                }
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == this.y) {
                            this.y = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            return true;
                        }
                    }
                    return true;
                }
                int actionIndex2 = motionEvent.getActionIndex();
                if (actionIndex2 < 0) {
                    Log.e("mz2", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.y = motionEvent.getPointerId(actionIndex2);
                return true;
            }
        }
        return false;
    }

    public void setAnimationProgress(float f) {
        this.A.setScaleX(f);
        this.A.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        e();
        up upVar = this.G;
        tp tpVar = upVar.h;
        tpVar.i = iArr;
        tpVar.a(0);
        tpVar.a(0);
        upVar.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = context.getColor(iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i) {
        this.l = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        i();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z) {
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        pr1 pr1Var = this.o;
        if (pr1Var.d) {
            ViewGroup viewGroup = pr1Var.c;
            WeakHashMap weakHashMap = tc3.a;
            viewGroup.stopNestedScroll();
        }
        pr1Var.d = z;
    }

    public void setOnChildScrollUpCallback(jz2 jz2Var) {
    }

    public void setOnRefreshListener(kz2 kz2Var) {
        this.i = kz2Var;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.A.setBackgroundColor(i);
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        setProgressBackgroundColorSchemeColor(getContext().getColor(i));
    }

    public void setRefreshing(boolean z) {
        int i = 0;
        if (!z || this.j == z) {
            k(z, false);
            return;
        }
        this.j = z;
        boolean z2 = this.N;
        int i2 = this.E;
        if (!z2) {
            i2 += this.D;
        }
        setTargetOffsetTopAndBottom(i2 - this.u);
        this.L = false;
        qp qpVar = this.A;
        qpVar.setVisibility(0);
        this.G.setAlpha(255);
        gz2 gz2Var = new gz2(this, i);
        this.H = gz2Var;
        gz2Var.setDuration(this.t);
        yn2 yn2Var = this.O;
        if (yn2Var != null) {
            qpVar.h = yn2Var;
        }
        qpVar.clearAnimation();
        qpVar.startAnimation(this.H);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i == 0) {
                this.M = (int) (displayMetrics.density * 56.0f);
            } else {
                this.M = (int) (displayMetrics.density * 40.0f);
            }
            this.A.setImageDrawable(null);
            this.G.c(i);
            this.A.setImageDrawable(this.G);
        }
    }

    public void setSlingshotDistance(int i) {
        this.F = i;
    }

    public void setTargetOffsetTopAndBottom(int i) {
        qp qpVar = this.A;
        qpVar.bringToFront();
        WeakHashMap weakHashMap = tc3.a;
        qpVar.offsetTopAndBottom(i);
        this.u = qpVar.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return this.o.g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.o.h(0);
    }
}
