package defpackage;

import ai.workbuddy.mobile.R;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.HasChildPressedStateDelay;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class aa2 extends NestedScrollView implements x62, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, b62, ga2, hb2, jb2, fb2, gb2, ib2, ze3, HasChildPressedStateDelay {
    public static Field C0;
    public static boolean D0;
    public boolean A0;
    public boolean B0;
    public boolean M;
    public mx2 N;
    public int O;
    public long P;
    public Boolean Q;
    public ay1 R;
    public int S;
    public int T;
    public final su1 U;
    public final OverScroller V;
    public final vb3 W;
    public final Rect a0;
    public final ObjectAnimator b0;
    public Rect c0;
    public af3 d0;
    public boolean e0;
    public lb2 f0;
    public boolean g0;
    public Rect h0;
    public hv1 i0;
    public boolean j0;
    public boolean k0;
    public Runnable l0;
    public boolean m0;
    public ColorDrawable n0;
    public int o0;
    public boolean p0;
    public int q0;
    public List r0;
    public boolean s0;
    public boolean t0;
    public int u0;
    public View v0;
    public ReadableMap w0;
    public int x0;
    public int y0;
    public fj1 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa2(v23 v23Var) {
        super(v23Var, null);
        v23Var.getClass();
        this.M = true;
        this.R = ay1.l;
        this.U = new su1();
        this.V = getOverScrollerFromParent();
        this.W = new vb3();
        this.a0 = new Rect();
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "scrollY", 0, 0);
        ofInt.getClass();
        this.b0 = ofInt;
        this.c0 = new Rect();
        this.f0 = new lb2();
        this.i0 = ir0.d.enablePropsUpdateReconciliationAndroid() ? hv1.i : hv1.k;
        this.s0 = true;
        this.t0 = true;
        this.x0 = -1;
        this.y0 = -1;
        this.B0 = true;
        setOnHierarchyChangeListener(this);
        setScrollBarStyle(33554432);
        setClipChildren(false);
        tc3.p(this, new bb2());
        J();
    }

    public static int H(int i, int i2, int i3, int i4) {
        int i5;
        if (i == 1) {
            return i2;
        }
        if (i == 2) {
            i5 = (i4 - i3) / 2;
        } else {
            if (i != 3) {
                w82.r(jv1.d(i, "Invalid SnapToAlignment value: "));
                return 0;
            }
            i5 = i4 - i3;
        }
        return i2 - i5;
    }

    private final View getContentView() {
        return getChildAt(0);
    }

    private final int getMaxScrollY() {
        View view = this.v0;
        return Math.max(0, (view != null ? view.getHeight() : 0) - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
    }

    private final int getSnapInterval() {
        int i = this.q0;
        return i != 0 ? i : getHeight();
    }

    public final void G(int i) {
        int floor;
        int min;
        int i2;
        int i3;
        int top;
        int top2;
        int height;
        OverScroller overScroller;
        int i4 = i;
        if (getChildCount() <= 0) {
            return;
        }
        if (this.q0 == 0 && this.r0 == null && this.u0 == 0) {
            double snapInterval = getSnapInterval();
            double g = nb2.g(this, getScrollY(), getReactScrollViewScrollState().a.y, i4);
            double L = L(i);
            double d = g / snapInterval;
            int floor2 = (int) Math.floor(d);
            int ceil = (int) Math.ceil(d);
            int rint = (int) Math.rint(d);
            int rint2 = (int) Math.rint(L / snapInterval);
            if (i4 > 0 && ceil == floor2) {
                ceil++;
            } else if (i4 < 0 && floor2 == ceil) {
                floor2--;
            }
            if (i4 > 0 && rint < ceil && rint2 > floor2) {
                rint = ceil;
            } else if (i4 < 0 && rint > floor2 && rint2 < ceil) {
                rint = floor2;
            }
            double d2 = rint * snapInterval;
            if (d2 == g) {
                return;
            }
            this.g0 = true;
            i(getScrollX(), (int) d2);
            return;
        }
        boolean z = getFlingAnimator() != this.b0;
        int maxScrollY = getMaxScrollY();
        int L2 = L(i);
        if (this.p0) {
            L2 = getScrollY();
        }
        int height2 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        List list = this.r0;
        if (list != null) {
            i3 = ((Number) list.get(0)).intValue();
            i2 = ((Number) list.get(list.size() - 1)).intValue();
            int size = list.size();
            min = maxScrollY;
            floor = 0;
            for (int i5 = 0; i5 < size; i5++) {
                int intValue = ((Number) list.get(i5)).intValue();
                if (intValue <= L2 && L2 - intValue < L2 - floor) {
                    floor = intValue;
                }
                if (intValue >= L2 && intValue - L2 < min - L2) {
                    min = intValue;
                }
            }
        } else {
            int i6 = this.u0;
            if (i6 != 0) {
                int i7 = this.q0;
                if (i7 > 0) {
                    double d3 = L2 / i7;
                    double floor3 = Math.floor(d3);
                    int i8 = this.q0;
                    floor = Math.max(H(i6, (int) (floor3 * i8), i8, height2), 0);
                    int i9 = this.u0;
                    double ceil2 = Math.ceil(d3);
                    int i10 = this.q0;
                    min = Math.min(H(i9, (int) (ceil2 * i10), i10, height2), maxScrollY);
                } else {
                    View contentView = getContentView();
                    contentView.getClass();
                    ViewGroup viewGroup = (ViewGroup) contentView;
                    int childCount = viewGroup.getChildCount();
                    int i11 = maxScrollY;
                    int i12 = i11;
                    int i13 = 0;
                    int i14 = 0;
                    for (int i15 = 0; i15 < childCount; i15++) {
                        View childAt = viewGroup.getChildAt(i15);
                        int i16 = this.u0;
                        if (i16 != 1) {
                            if (i16 == 2) {
                                top2 = childAt.getTop();
                                height = (height2 - childAt.getHeight()) / 2;
                            } else if (i16 != 3) {
                                w82.r(jv1.d(i16, "Invalid SnapToAlignment value: "));
                                return;
                            } else {
                                top2 = childAt.getTop();
                                height = height2 - childAt.getHeight();
                            }
                            top = top2 - height;
                        } else {
                            top = childAt.getTop();
                        }
                        if (top <= L2 && L2 - top < L2 - i13) {
                            i13 = top;
                        }
                        if (top >= L2 && top - L2 < i12 - L2) {
                            i12 = top;
                        }
                        i11 = Math.min(i11, top);
                        i14 = Math.max(i14, top);
                    }
                    floor = Math.max(i13, i11);
                    min = Math.min(i12, i14);
                }
            } else {
                double snapInterval2 = getSnapInterval();
                double d4 = L2 / snapInterval2;
                floor = (int) (Math.floor(d4) * snapInterval2);
                min = Math.min((int) (Math.ceil(d4) * snapInterval2), maxScrollY);
            }
            i2 = maxScrollY;
            i3 = 0;
        }
        int i17 = L2 - floor;
        int i18 = min - L2;
        int i19 = Math.abs(i17) < Math.abs(i18) ? floor : min;
        if (this.t0 || L2 < i2) {
            if (this.s0 || L2 > i3) {
                if (i4 > 0) {
                    if (!z) {
                        i4 += (int) (i18 * 10.0d);
                    }
                    L2 = min;
                } else if (i4 < 0) {
                    if (!z) {
                        i4 -= (int) (i17 * 10.0d);
                    }
                    L2 = floor;
                } else {
                    L2 = i19;
                }
            } else if (getScrollY() > i3) {
                L2 = i3;
            }
        } else if (getScrollY() < i2) {
            L2 = i2;
        }
        int min2 = Math.min(Math.max(0, L2), maxScrollY);
        if (z || (overScroller = this.V) == null) {
            i(getScrollX(), min2);
            return;
        }
        this.g0 = true;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        if (i4 == 0) {
            i4 = min2 - getScrollY();
        }
        overScroller.fling(scrollX, scrollY, 0, i4, 0, 0, min2, min2, 0, (min2 == 0 || min2 == maxScrollY) ? height2 / 2 : 0);
        postInvalidateOnAnimation();
    }

    public final void I(int i, int i2) {
        if (this.l0 != null) {
            return;
        }
        if (this.m0) {
            nb2.d(this, i, i2);
        }
        this.g0 = false;
        a82 a82Var = new a82(this, 1);
        this.l0 = a82Var;
        postOnAnimationDelayed(a82Var, 20L);
    }

    public final void J() {
        this.c0 = new Rect();
        this.d0 = null;
        this.g0 = false;
        this.h0 = null;
        this.i0 = ir0.d.enablePropsUpdateReconciliationAndroid() ? hv1.i : hv1.k;
        this.j0 = false;
        this.k0 = false;
        this.l0 = null;
        this.e0 = false;
        setScrollEnabled(true);
        this.m0 = false;
        this.n0 = null;
        this.o0 = 0;
        this.p0 = false;
        this.q0 = 0;
        this.r0 = null;
        this.s0 = true;
        this.t0 = true;
        this.u0 = 0;
        this.v0 = null;
        this.w0 = null;
        this.x0 = -1;
        this.y0 = -1;
        setStateWrapper(null);
        this.f0 = new lb2();
        setPointerEvents(ay1.l);
        setLastScrollDispatchTime(0L);
        setScrollEventThrottle(0);
        this.z0 = null;
        setFadingEdgeLengthStart(0);
        setFadingEdgeLengthEnd(0);
        this.A0 = false;
        this.B0 = true;
    }

    public final boolean K() {
        View contentView = getContentView();
        return (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) ? false : true;
    }

    public final int L(int i) {
        return getFlingAnimator() == this.b0 ? nb2.l(this, 0, i, 0, getMaxScrollY()).y : nb2.g(this, getScrollY(), getReactScrollViewScrollState().a.y, i) + nb2.l(this, 0, i, 0, getMaxScrollY()).y;
    }

    @Override // defpackage.fb2
    public final void d(int i, int i2) {
        ObjectAnimator objectAnimator = this.b0;
        objectAnimator.cancel();
        int f = nb2.f(getContext());
        objectAnimator.setDuration(f).setIntValues(i, i2);
        objectAnimator.start();
        if (this.m0) {
            nb2.d(this, 0, f > 0 ? (i2 - i) / f : 0);
            getFlingAnimator().addListener(new mb2(this, 0));
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (getScrollEnabled()) {
            ay1 pointerEvents = getPointerEvents();
            ay1.h.getClass();
            if (ls1.r(pointerEvents)) {
                if (motionEvent.getActionMasked() == 8) {
                    float axisValue = motionEvent.getAxisValue(9);
                    if (axisValue != 0.0f) {
                        boolean dispatchGenericMotionEvent = super.dispatchGenericMotionEvent(motionEvent);
                        if (!dispatchGenericMotionEvent || (!this.k0 && this.q0 == 0 && this.r0 == null && this.u0 == 0)) {
                            I(0, 0);
                            return dispatchGenericMotionEvent;
                        }
                        Runnable runnable = this.l0;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                            this.l0 = null;
                        }
                        z72 z72Var = new z72(this, axisValue, 1);
                        this.l0 = z72Var;
                        postOnAnimationDelayed(z72Var, 20L);
                        return dispatchGenericMotionEvent;
                    }
                }
                return super.dispatchGenericMotionEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.o0 != 0) {
            View contentView = getContentView();
            ColorDrawable colorDrawable = this.n0;
            if (colorDrawable != null && contentView != null && contentView.getBottom() < getHeight()) {
                colorDrawable.setBounds(0, contentView.getBottom(), getWidth(), getHeight());
                colorDrawable.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // defpackage.ga2
    public final void e(int i, int i2, int i3, int i4) {
        this.c0.set(i, i2, i3, i4);
    }

    @Override // defpackage.x62
    public final void f(Set set) {
        if (this.e0) {
            Trace.beginSection(f00.p0("ReactNestedScrollView.updateClippingRect"));
            try {
                Rect rect = this.h0;
                if (rect == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                y62.a(this, rect);
                KeyEvent.Callback contentView = getContentView();
                if (contentView instanceof x62) {
                    ((x62) contentView).f(set);
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        View e;
        view.getClass();
        View focusSearch = super.focusSearch(view, i);
        return (!ir0.d.enableCustomFocusSearchOnClippedElementsAndroid() || !(focusSearch == null || findViewById(focusSearch.getId()) == null) || (e = nb2.e(this, view, i)) == null) ? focusSearch : e;
    }

    @Override // defpackage.ib2
    public final void g(int i, int i2) {
        scrollTo(i, i2);
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.V;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currY = overScroller.getCurrY();
        boolean computeScrollOffset = overScroller.computeScrollOffset();
        overScroller.forceFinished(true);
        if (!computeScrollOffset) {
            scrollTo(getScrollX(), (overScroller.getCurrY() - currY) + i2);
            return;
        }
        this.V.fling(getScrollX(), i2, 0, (int) (overScroller.getCurrVelocity() * Math.signum(overScroller.getFinalY() - overScroller.getStartY())), 0, 0, 0, Integer.MAX_VALUE);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public float getBottomFadingEdgeStrength() {
        return getFadingEdgeLengthEnd() / Math.max(getFadingEdgeLengthStart(), getFadingEdgeLengthEnd());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean getChildVisibleRect(View view, Rect rect, Point point) {
        view.getClass();
        rect.getClass();
        return super.getChildVisibleRect(view, rect, point);
    }

    public int getFadingEdgeLengthEnd() {
        return this.T;
    }

    public int getFadingEdgeLengthStart() {
        return this.S;
    }

    @Override // defpackage.fb2
    public ValueAnimator getFlingAnimator() {
        return this.b0;
    }

    public Boolean getHasChildPressedStateDelay() {
        return this.Q;
    }

    @Override // defpackage.gb2
    public long getLastScrollDispatchTime() {
        return this.P;
    }

    public OverScroller getOverScrollerFromParent() {
        if (!D0) {
            D0 = true;
            try {
                Field declaredField = NestedScrollView.class.getDeclaredField("k");
                C0 = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
            } catch (NoSuchFieldException unused) {
                wg0.t("ReactNative", "Failed to get mScroller field for NestedScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = C0;
        if (field == null) {
            return null;
        }
        try {
            Object obj = field.get(this);
            if (obj instanceof OverScroller) {
                return (OverScroller) obj;
            }
            wg0.t("ReactNative", "Failed to cast mScroller field in NestedScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
            return null;
        } catch (IllegalAccessException e) {
            w82.l("Failed to get mScroller from NestedScrollView!", e);
            return null;
        }
    }

    @Override // defpackage.ga2
    public String getOverflow() {
        int ordinal = this.i0.ordinal();
        if (ordinal == 0) {
            return "visible";
        }
        if (ordinal == 1) {
            return "hidden";
        }
        if (ordinal == 2) {
            return "scroll";
        }
        ka1.a();
        return null;
    }

    @Override // defpackage.ga2
    public Rect getOverflowInset() {
        return this.c0;
    }

    public ay1 getPointerEvents() {
        return this.R;
    }

    @Override // defpackage.hb2
    public lb2 getReactScrollViewScrollState() {
        return this.f0;
    }

    @Override // defpackage.x62
    public boolean getRemoveClippedSubviews() {
        return this.e0;
    }

    @Override // defpackage.b62
    public boolean getScrollEnabled() {
        return this.M;
    }

    @Override // defpackage.gb2
    public int getScrollEventThrottle() {
        return this.O;
    }

    @Override // defpackage.jb2
    public mx2 getStateWrapper() {
        return this.N;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public float getTopFadingEdgeStrength() {
        return getFadingEdgeLengthStart() / Math.max(getFadingEdgeLengthStart(), getFadingEdgeLengthEnd());
    }

    @Override // defpackage.ze3
    public af3 getVirtualViewContainerState() {
        af3 af3Var = this.d0;
        if (af3Var == null) {
            af3Var = ir0.d.enableVirtualViewContainerStateExperimental() ? new cf3(this) : new bf3(this);
            this.d0 = af3Var;
        }
        return af3Var;
    }

    @Override // defpackage.b62
    public final boolean h(View view) {
        Rect rect = this.a0;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        int o = o(rect);
        view.getDrawingRect(rect);
        return o != 0 && Math.abs(o) < rect.width();
    }

    @Override // defpackage.ib2
    public final void i(int i, int i2) {
        nb2.m(this, i, i2);
        if (K()) {
            this.x0 = -1;
            this.y0 = -1;
        } else {
            this.x0 = i;
            this.y0 = i2;
        }
    }

    @Override // defpackage.x62
    public final void k(Rect rect) {
        rect.getClass();
        Rect rect2 = this.h0;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            w82.r("Required value was null.");
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.e0) {
            f(null);
        }
        fj1 fj1Var = this.z0;
        if (fj1Var != null) {
            fj1Var.c();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        view.getClass();
        view2.getClass();
        this.v0 = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        view.getClass();
        view2.getClass();
        View view3 = this.v0;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
        }
        this.v0 = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fj1 fj1Var = this.z0;
        if (fj1Var != null) {
            fj1Var.d();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.i0 != hv1.i) {
            f00.o(this, canvas, null);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        Object tag = getTag(R.id.react_test_id);
        String str = tag instanceof String ? (String) tag : null;
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (getScrollEnabled()) {
            ay1 pointerEvents = getPointerEvents();
            ay1.h.getClass();
            if (!ls1.r(pointerEvents)) {
                return true;
            }
            try {
                if (super.onInterceptTouchEvent(motionEvent)) {
                    if (!ir0.d.shouldTriggerResponderTransferOnScrollAndroid()) {
                        ir0.m0(this, motionEvent);
                    }
                    nb2.c(this, co2.i, 0.0f, 0.0f, false);
                    this.j0 = true;
                    this.A0 = false;
                    getFlingAnimator().cancel();
                    return true;
                }
            } catch (IllegalArgumentException e) {
                wg0.u("ReactNative", "Error intercepting touch event.", e);
                return false;
            }
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (K()) {
            int i5 = this.x0;
            if (i5 == -1) {
                i5 = getScrollX();
            }
            int i6 = this.y0;
            if (i6 == -1) {
                i6 = getScrollY();
            }
            scrollTo(i5, i6);
        }
        nb2.b(this);
        af3 af3Var = this.d0;
        if (af3Var != null) {
            af3Var.d(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.getClass();
        if (this.v0 == null) {
            return;
        }
        if (isShown() && K()) {
            int scrollY = getScrollY();
            int maxScrollY = getMaxScrollY();
            if (scrollY > maxScrollY) {
                scrollTo(getScrollX(), maxScrollY);
            }
        }
        nb2.a(this);
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a21.i(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        int maxScrollY;
        OverScroller overScroller = this.V;
        if (overScroller != null && this.v0 != null && !overScroller.isFinished() && overScroller.getCurrY() != overScroller.getFinalY() && i2 >= (maxScrollY = getMaxScrollY())) {
            overScroller.abortAnimation();
            i2 = maxScrollY;
        }
        if (ir0.d.shouldTriggerResponderTransferOnScrollAndroid() && z2 && !this.A0) {
            nb2.c(this, co2.k, 0.0f, 0.0f, false);
            this.A0 = true;
        }
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        su1 su1Var = this.U;
        Trace.beginSection(f00.p0("ReactNestedScrollView.onScrollChanged"));
        try {
            super.onScrollChanged(i, i2, i3, i4);
            this.g0 = true;
            if (su1Var.a(i, i2)) {
                if (this.e0) {
                    f(null);
                }
                float f = su1Var.c;
                float f2 = su1Var.d;
                CopyOnWriteArrayList copyOnWriteArrayList = nb2.a;
                nb2.o(this, getScrollX(), getScrollY());
                nb2.c(this, co2.k, f, f2, false);
                af3 af3Var = this.d0;
                if (af3Var != null) {
                    af3Var.d(null);
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.e0) {
            f(null);
        }
        af3 af3Var = this.d0;
        if (af3Var != null) {
            af3Var.d(null);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        motionEvent.getClass();
        if (getScrollEnabled()) {
            ay1 pointerEvents = getPointerEvents();
            ay1.h.getClass();
            if (ls1.q(pointerEvents)) {
                vb3 vb3Var = this.W;
                vb3Var.a(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 1 && this.j0) {
                    nb2.n(this);
                    float f = vb3Var.b;
                    float f2 = vb3Var.c;
                    nb2.c(this, co2.j, f, f2, false);
                    if (!ir0.d.shouldTriggerResponderTransferOnScrollAndroid()) {
                        ir0.l0(this, motionEvent);
                    }
                    this.j0 = false;
                    I(Math.round(f), Math.round(f2));
                }
                if (actionMasked == 0 && (runnable = this.l0) != null) {
                    removeCallbacks(runnable);
                    this.l0 = null;
                    getFlingAnimator().cancel();
                }
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (IllegalArgumentException e) {
                    wg0.u("ReactNative", "Error handling touch event.", e);
                    return false;
                }
            }
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean p(KeyEvent keyEvent) {
        keyEvent.getClass();
        int keyCode = keyEvent.getKeyCode();
        if (getScrollEnabled() || !(keyCode == 19 || keyCode == 20)) {
            return super.p(keyEvent);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void r(int i) {
        if (Build.VERSION.SDK_INT == 28) {
            float signum = Math.signum(this.U.d);
            if (signum == 0.0f) {
                signum = Math.signum(i);
            }
            i = (int) (Math.abs(i) * signum);
        }
        int i2 = i;
        if (this.k0) {
            G(i2);
        } else if (this.V != null) {
            this.V.fling(getScrollX(), getScrollY(), 0, i2, 0, 0, 0, Integer.MAX_VALUE, 0, ((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
            postInvalidateOnAnimation();
        } else {
            super.r(i2);
        }
        I(0, i2);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        view.getClass();
        if (view2 != null && this.B0) {
            View view3 = view2;
            View view4 = null;
            while (view3 != null && view3 != this) {
                if (view3 instanceof aa2) {
                    view4 = view3;
                }
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
            if (view4 == null) {
                view4 = view2;
            }
            Rect rect = new Rect();
            view4.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view4, rect);
            int o = o(rect);
            if (o != 0) {
                scrollBy(0, o);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        view.getClass();
        rect.getClass();
        if (this.B0) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        nb2.n(this);
        if (K()) {
            this.x0 = -1;
            this.y0 = -1;
        } else {
            this.x0 = i;
            this.y0 = i2;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        f00.a0(this, Integer.valueOf(i));
    }

    public void setBorderRadius(float f) {
        f00.c0(this, (ni) ni.v.get(0), Float.isNaN(f) ? null : new df1(jo0.b0(f), ef1.h));
    }

    public void setBorderStyle(String str) {
        pi k;
        if (str == null) {
            k = null;
        } else {
            pi.h.getClass();
            k = ks1.k(str);
        }
        f00.d0(this, k);
    }

    public void setContentOffset(ReadableMap readableMap) {
        ReadableMap readableMap2 = this.w0;
        if (readableMap2 == null || !readableMap2.equals(readableMap)) {
            this.w0 = readableMap;
            if (readableMap != null) {
                scrollTo((int) jo0.c0((float) (readableMap.hasKey("x") ? readableMap.getDouble("x") : 0.0d)), (int) jo0.c0((float) (readableMap.hasKey("y") ? readableMap.getDouble("y") : 0.0d)));
            } else {
                scrollTo(0, 0);
            }
        }
    }

    public void setDecelerationRate(float f) {
        getReactScrollViewScrollState().g = f;
        OverScroller overScroller = this.V;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f);
        }
    }

    public void setDisableIntervalMomentum(boolean z) {
        this.p0 = z;
    }

    public void setEndFillColor(int i) {
        if (i != this.o0) {
            this.o0 = i;
            this.n0 = new ColorDrawable(this.o0);
        }
    }

    public void setFadingEdgeLengthEnd(int i) {
        this.T = i;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i) {
        this.S = i;
        invalidate();
    }

    @Override // com.facebook.react.uimanager.HasChildPressedStateDelay
    public void setHasChildPressedStateDelay(Boolean bool) {
        this.Q = bool;
    }

    @Override // defpackage.gb2
    public void setLastScrollDispatchTime(long j) {
        this.P = j;
    }

    public void setMaintainVisibleContentPosition$ReactAndroid(ej1 ej1Var) {
        fj1 fj1Var;
        if (ej1Var != null && this.z0 == null) {
            fj1 fj1Var2 = new fj1(this, false);
            fj1Var2.c();
            this.z0 = fj1Var2;
        } else if (ej1Var == null && (fj1Var = this.z0) != null) {
            fj1Var.d();
            this.z0 = null;
        }
        fj1 fj1Var3 = this.z0;
        if (fj1Var3 != null) {
            fj1Var3.j = ej1Var;
        }
    }

    public void setOverflow(String str) {
        hv1 hv1Var = hv1.k;
        if (str != null) {
            if (ir0.d.enablePropsUpdateReconciliationAndroid()) {
                hv1Var = hv1.i;
            }
            hv1.h.getClass();
            hv1Var = ls1.C(str, hv1Var);
        }
        this.i0 = hv1Var;
        n20.e0(this, getPointerEvents(), this.i0);
        invalidate();
    }

    public void setPagingEnabled(boolean z) {
        this.k0 = z;
    }

    public void setPointerEvents(ay1 ay1Var) {
        ay1Var.getClass();
        this.R = ay1Var;
        n20.e0(this, ay1Var, this.i0);
    }

    @Override // defpackage.hb2
    public void setReactScrollViewScrollState(lb2 lb2Var) {
        lb2Var.getClass();
        this.f0 = lb2Var;
        v92 v92Var = ir0.d;
        if (v92Var.enableViewCulling() || v92Var.useTraitHiddenOnAndroid()) {
            int i = lb2Var.b;
            int i2 = lb2Var.c;
            int childCount = getChildCount();
            if (childCount > 1) {
                w82.r("React Native NestedScrollView should not have more than one child, it should have exactly 1 child; a content View");
                return;
            }
            if (childCount > 0) {
                for (int i3 = 0; i3 < childCount; i3++) {
                    getChildAt(i3).setTranslationY(i);
                }
                setPadding(0, 0, 0, i + i2);
            }
            setRemoveClippedSubviews(this.e0);
            Point point = lb2Var.d;
            scrollTo(point.x, point.y);
        }
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (ir0.d.disableSubviewClippingAndroid()) {
            return;
        }
        if (z && this.h0 == null) {
            this.h0 = new Rect();
        }
        this.e0 = z;
        f(null);
    }

    public void setScrollEnabled(boolean z) {
        this.M = z;
    }

    public void setScrollEventThrottle(int i) {
        this.O = i;
    }

    public void setScrollPerfTag(String str) {
    }

    public void setScrollsChildToFocus(boolean z) {
        this.B0 = z;
    }

    public void setSendMomentumEvents(boolean z) {
        this.m0 = z;
    }

    public void setSnapInterval(int i) {
        this.q0 = i;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.r0 = list;
    }

    public void setSnapToAlignment(int i) {
        this.u0 = i;
    }

    public void setSnapToEnd(boolean z) {
        this.t0 = z;
    }

    public void setSnapToStart(boolean z) {
        this.s0 = z;
    }

    public void setStateWrapper(mx2 mx2Var) {
        this.N = mx2Var;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        Boolean hasChildPressedStateDelay = getHasChildPressedStateDelay();
        if (hasChildPressedStateDelay != null) {
            return hasChildPressedStateDelay.booleanValue();
        }
        return true;
    }
}
