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
import android.widget.ScrollView;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.HasChildPressedStateDelay;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ab2 extends ScrollView implements x62, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, b62, ga2, hb2, jb2, fb2, gb2, ib2, ze3, HasChildPressedStateDelay {
    public static Field U;
    public static boolean V;
    public hv1 A;
    public boolean B;
    public boolean C;
    public Runnable D;
    public boolean E;
    public ColorDrawable F;
    public int G;
    public boolean H;
    public int I;
    public List J;
    public boolean K;
    public boolean L;
    public int M;
    public View N;
    public ReadableMap O;
    public int P;
    public int Q;
    public fj1 R;
    public boolean S;
    public boolean T;
    public boolean h;
    public mx2 i;
    public int j;
    public long k;
    public Boolean l;
    public ay1 m;
    public int n;
    public int o;
    public final su1 p;
    public final OverScroller q;
    public final vb3 r;
    public final Rect s;
    public final ObjectAnimator t;
    public Rect u;
    public af3 v;
    public boolean w;
    public lb2 x;
    public boolean y;
    public Rect z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab2(v23 v23Var) {
        super(v23Var);
        v23Var.getClass();
        this.h = true;
        this.m = ay1.l;
        this.p = new su1();
        this.q = getOverScrollerFromParent();
        this.r = new vb3();
        this.s = new Rect();
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "scrollY", 0, 0);
        ofInt.getClass();
        this.t = ofInt;
        this.u = new Rect();
        this.x = new lb2();
        this.A = ir0.d.enablePropsUpdateReconciliationAndroid() ? hv1.i : hv1.k;
        this.K = true;
        this.L = true;
        this.P = -1;
        this.Q = -1;
        this.T = true;
        setOnHierarchyChangeListener(this);
        setScrollBarStyle(33554432);
        setClipChildren(false);
        tc3.p(this, new bb2());
        l();
    }

    public static int c(int i, int i2, int i3, int i4) {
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
        View view = this.N;
        return Math.max(0, (view != null ? view.getHeight() : 0) - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
    }

    private final int getSnapInterval() {
        int i = this.I;
        return i != 0 ? i : getHeight();
    }

    public final void a() {
        awakenScrollBars();
    }

    public final void b(int i) {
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
        if (this.I == 0 && this.J == null && this.M == 0) {
            double snapInterval = getSnapInterval();
            double g = nb2.g(this, getScrollY(), getReactScrollViewScrollState().a.y, i4);
            double n = n(i);
            double d = g / snapInterval;
            int floor2 = (int) Math.floor(d);
            int ceil = (int) Math.ceil(d);
            int rint = (int) Math.rint(d);
            int rint2 = (int) Math.rint(n / snapInterval);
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
            this.y = true;
            i(getScrollX(), (int) d2);
            return;
        }
        boolean z = getFlingAnimator() != this.t;
        int maxScrollY = getMaxScrollY();
        int n2 = n(i);
        if (this.H) {
            n2 = getScrollY();
        }
        int height2 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        List list = this.J;
        if (list != null) {
            i3 = ((Number) list.get(0)).intValue();
            i2 = ((Number) list.get(list.size() - 1)).intValue();
            int size = list.size();
            min = maxScrollY;
            floor = 0;
            for (int i5 = 0; i5 < size; i5++) {
                int intValue = ((Number) list.get(i5)).intValue();
                if (intValue <= n2 && n2 - intValue < n2 - floor) {
                    floor = intValue;
                }
                if (intValue >= n2 && intValue - n2 < min - n2) {
                    min = intValue;
                }
            }
        } else {
            int i6 = this.M;
            if (i6 != 0) {
                int i7 = this.I;
                if (i7 > 0) {
                    double d3 = n2 / i7;
                    double floor3 = Math.floor(d3);
                    int i8 = this.I;
                    floor = Math.max(c(i6, (int) (floor3 * i8), i8, height2), 0);
                    int i9 = this.M;
                    double ceil2 = Math.ceil(d3);
                    int i10 = this.I;
                    min = Math.min(c(i9, (int) (ceil2 * i10), i10, height2), maxScrollY);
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
                        int i16 = this.M;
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
                        if (top <= n2 && n2 - top < n2 - i13) {
                            i13 = top;
                        }
                        if (top >= n2 && top - n2 < i12 - n2) {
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
                double d4 = n2 / snapInterval2;
                floor = (int) (Math.floor(d4) * snapInterval2);
                min = Math.min((int) (Math.ceil(d4) * snapInterval2), maxScrollY);
            }
            i2 = maxScrollY;
            i3 = 0;
        }
        int i17 = n2 - floor;
        int i18 = min - n2;
        int i19 = Math.abs(i17) < Math.abs(i18) ? floor : min;
        if (this.L || n2 < i2) {
            if (this.K || n2 > i3) {
                if (i4 > 0) {
                    if (!z) {
                        i4 += (int) (i18 * 10.0d);
                    }
                    n2 = min;
                } else if (i4 < 0) {
                    if (!z) {
                        i4 -= (int) (i17 * 10.0d);
                    }
                    n2 = floor;
                } else {
                    n2 = i19;
                }
            } else if (getScrollY() > i3) {
                n2 = i3;
            }
        } else if (getScrollY() < i2) {
            n2 = i2;
        }
        int min2 = Math.min(Math.max(0, n2), maxScrollY);
        if (z || (overScroller = this.q) == null) {
            i(getScrollX(), min2);
            return;
        }
        this.y = true;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        if (i4 == 0) {
            i4 = min2 - getScrollY();
        }
        overScroller.fling(scrollX, scrollY, 0, i4, 0, 0, min2, min2, 0, (min2 == 0 || min2 == maxScrollY) ? height2 / 2 : 0);
        postInvalidateOnAnimation();
    }

    @Override // defpackage.fb2
    public final void d(int i, int i2) {
        ObjectAnimator objectAnimator = this.t;
        objectAnimator.cancel();
        int f = nb2.f(getContext());
        objectAnimator.setDuration(f).setIntValues(i, i2);
        objectAnimator.start();
        if (this.E) {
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
                        if (!dispatchGenericMotionEvent || (!this.C && this.I == 0 && this.J == null && this.M == 0)) {
                            j(0, 0);
                            return dispatchGenericMotionEvent;
                        }
                        Runnable runnable = this.D;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                            this.D = null;
                        }
                        z72 z72Var = new z72(this, axisValue, 2);
                        this.D = z72Var;
                        postOnAnimationDelayed(z72Var, 20L);
                        return dispatchGenericMotionEvent;
                    }
                }
                return super.dispatchGenericMotionEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.G != 0) {
            View contentView = getContentView();
            ColorDrawable colorDrawable = this.F;
            if (colorDrawable != null && contentView != null && contentView.getBottom() < getHeight()) {
                colorDrawable.setBounds(0, contentView.getBottom(), getWidth(), getHeight());
                colorDrawable.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // defpackage.ga2
    public final void e(int i, int i2, int i3, int i4) {
        this.u.set(i, i2, i3, i4);
    }

    @Override // android.widget.ScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        int keyCode = keyEvent.getKeyCode();
        if (getScrollEnabled() || !(keyCode == 19 || keyCode == 20)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // defpackage.x62
    public final void f(Set set) {
        if (this.w) {
            Trace.beginSection(f00.p0("ReactScrollView.updateClippingRect"));
            try {
                Rect rect = this.z;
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

    @Override // android.widget.ScrollView
    public final void fling(int i) {
        if (Build.VERSION.SDK_INT == 28) {
            float signum = Math.signum(this.p.d);
            if (signum == 0.0f) {
                signum = Math.signum(i);
            }
            i = (int) (Math.abs(i) * signum);
        }
        int i2 = i;
        if (this.C) {
            b(i2);
        } else if (this.q != null) {
            this.q.fling(getScrollX(), getScrollY(), 0, i2, 0, 0, 0, Integer.MAX_VALUE, 0, ((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
            postInvalidateOnAnimation();
        } else {
            super.fling(i2);
        }
        j(0, i2);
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
        OverScroller overScroller = this.q;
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
        this.q.fling(getScrollX(), i2, 0, (int) (overScroller.getCurrVelocity() * Math.signum(overScroller.getFinalY() - overScroller.getStartY())), 0, 0, 0, Integer.MAX_VALUE);
    }

    @Override // android.widget.ScrollView, android.view.View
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
        return this.o;
    }

    public int getFadingEdgeLengthStart() {
        return this.n;
    }

    @Override // defpackage.fb2
    public ValueAnimator getFlingAnimator() {
        return this.t;
    }

    public Boolean getHasChildPressedStateDelay() {
        return this.l;
    }

    @Override // defpackage.gb2
    public long getLastScrollDispatchTime() {
        return this.k;
    }

    public OverScroller getOverScrollerFromParent() {
        if (!V) {
            V = true;
            try {
                Field declaredField = ScrollView.class.getDeclaredField("mScroller");
                U = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
            } catch (NoSuchFieldException unused) {
                wg0.t("ReactNative", "Failed to get mScroller field for ScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = U;
        if (field == null) {
            return null;
        }
        try {
            Object obj = field.get(this);
            if (obj instanceof OverScroller) {
                return (OverScroller) obj;
            }
            wg0.t("ReactNative", "Failed to cast mScroller field in ScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
            return null;
        } catch (IllegalAccessException e) {
            w82.l("Failed to get mScroller from ScrollView!", e);
            return null;
        }
    }

    @Override // defpackage.ga2
    public String getOverflow() {
        int ordinal = this.A.ordinal();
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
        return this.u;
    }

    public ay1 getPointerEvents() {
        return this.m;
    }

    @Override // defpackage.hb2
    public lb2 getReactScrollViewScrollState() {
        return this.x;
    }

    @Override // defpackage.x62
    public boolean getRemoveClippedSubviews() {
        return this.w;
    }

    @Override // defpackage.b62
    public boolean getScrollEnabled() {
        return this.h;
    }

    @Override // defpackage.gb2
    public int getScrollEventThrottle() {
        return this.j;
    }

    @Override // defpackage.jb2
    public mx2 getStateWrapper() {
        return this.i;
    }

    @Override // android.widget.ScrollView, android.view.View
    public float getTopFadingEdgeStrength() {
        return getFadingEdgeLengthStart() / Math.max(getFadingEdgeLengthStart(), getFadingEdgeLengthEnd());
    }

    @Override // defpackage.ze3
    public af3 getVirtualViewContainerState() {
        af3 af3Var = this.v;
        if (af3Var == null) {
            af3Var = ir0.d.enableVirtualViewContainerStateExperimental() ? new cf3(this) : new bf3(this);
            this.v = af3Var;
        }
        return af3Var;
    }

    @Override // defpackage.b62
    public final boolean h(View view) {
        Rect rect = this.s;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        int computeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        view.getDrawingRect(rect);
        return computeScrollDeltaToGetChildRectOnScreen != 0 && Math.abs(computeScrollDeltaToGetChildRectOnScreen) < rect.width();
    }

    @Override // defpackage.ib2
    public final void i(int i, int i2) {
        nb2.m(this, i, i2);
        if (m()) {
            this.P = -1;
            this.Q = -1;
        } else {
            this.P = i;
            this.Q = i2;
        }
    }

    public final void j(int i, int i2) {
        if (this.D != null) {
            return;
        }
        if (this.E) {
            nb2.d(this, i, i2);
        }
        this.y = false;
        a82 a82Var = new a82(this, 2);
        this.D = a82Var;
        postOnAnimationDelayed(a82Var, 20L);
    }

    @Override // defpackage.x62
    public final void k(Rect rect) {
        rect.getClass();
        Rect rect2 = this.z;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            w82.r("Required value was null.");
        }
    }

    public final void l() {
        this.u = new Rect();
        this.v = null;
        this.y = false;
        this.z = null;
        this.A = ir0.d.enablePropsUpdateReconciliationAndroid() ? hv1.i : hv1.k;
        this.B = false;
        this.C = false;
        this.D = null;
        this.w = false;
        setScrollEnabled(true);
        this.E = false;
        this.F = null;
        this.G = 0;
        this.H = false;
        this.I = 0;
        this.J = null;
        this.K = true;
        this.L = true;
        this.M = 0;
        this.N = null;
        this.O = null;
        this.P = -1;
        this.Q = -1;
        setStateWrapper(null);
        this.x = new lb2();
        setPointerEvents(ay1.l);
        setLastScrollDispatchTime(0L);
        setScrollEventThrottle(0);
        this.R = null;
        setFadingEdgeLengthStart(0);
        setFadingEdgeLengthEnd(0);
        this.S = false;
        this.T = true;
    }

    public final boolean m() {
        View contentView = getContentView();
        return (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) ? false : true;
    }

    public final int n(int i) {
        return getFlingAnimator() == this.t ? nb2.l(this, 0, i, 0, getMaxScrollY()).y : nb2.g(this, getScrollY(), getReactScrollViewScrollState().a.y, i) + nb2.l(this, 0, i, 0, getMaxScrollY()).y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.w) {
            f(null);
        }
        fj1 fj1Var = this.R;
        if (fj1Var != null) {
            fj1Var.c();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        view.getClass();
        view2.getClass();
        this.N = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        view.getClass();
        view2.getClass();
        View view3 = this.N;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
        }
        this.N = null;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fj1 fj1Var = this.R;
        if (fj1Var != null) {
            fj1Var.d();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.A != hv1.i) {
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

    @Override // android.widget.ScrollView, android.view.ViewGroup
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
                    this.B = true;
                    this.S = false;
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

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (m()) {
            int i5 = this.P;
            if (i5 == -1) {
                i5 = getScrollX();
            }
            int i6 = this.Q;
            if (i6 == -1) {
                i6 = getScrollY();
            }
            scrollTo(i5, i6);
        }
        nb2.b(this);
        af3 af3Var = this.v;
        if (af3Var != null) {
            af3Var.d(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.getClass();
        if (this.N == null) {
            return;
        }
        if (isShown() && m()) {
            int scrollY = getScrollY();
            int maxScrollY = getMaxScrollY();
            if (scrollY > maxScrollY) {
                scrollTo(getScrollX(), maxScrollY);
            }
        }
        nb2.a(this);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a21.i(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        int maxScrollY;
        OverScroller overScroller = this.q;
        if (overScroller != null && this.N != null && !overScroller.isFinished() && overScroller.getCurrY() != overScroller.getFinalY() && i2 >= (maxScrollY = getMaxScrollY())) {
            overScroller.abortAnimation();
            i2 = maxScrollY;
        }
        if (ir0.d.shouldTriggerResponderTransferOnScrollAndroid() && z2 && !this.S) {
            nb2.c(this, co2.k, 0.0f, 0.0f, false);
            this.S = true;
        }
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        su1 su1Var = this.p;
        Trace.beginSection(f00.p0("ReactScrollView.onScrollChanged"));
        try {
            super.onScrollChanged(i, i2, i3, i4);
            this.y = true;
            if (su1Var.a(i, i2)) {
                if (this.w) {
                    f(null);
                }
                float f = su1Var.c;
                float f2 = su1Var.d;
                CopyOnWriteArrayList copyOnWriteArrayList = nb2.a;
                nb2.o(this, getScrollX(), getScrollY());
                nb2.c(this, co2.k, f, f2, false);
                af3 af3Var = this.v;
                if (af3Var != null) {
                    af3Var.d(null);
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.w) {
            f(null);
        }
        af3 af3Var = this.v;
        if (af3Var != null) {
            af3Var.d(null);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        motionEvent.getClass();
        if (getScrollEnabled()) {
            ay1 pointerEvents = getPointerEvents();
            ay1.h.getClass();
            if (ls1.q(pointerEvents)) {
                vb3 vb3Var = this.r;
                vb3Var.a(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 1 && this.B) {
                    nb2.n(this);
                    float f = vb3Var.b;
                    float f2 = vb3Var.c;
                    nb2.c(this, co2.j, f, f2, false);
                    if (!ir0.d.shouldTriggerResponderTransferOnScrollAndroid()) {
                        ir0.l0(this, motionEvent);
                    }
                    this.B = false;
                    j(Math.round(f), Math.round(f2));
                }
                if (actionMasked == 0 && (runnable = this.D) != null) {
                    removeCallbacks(runnable);
                    this.D = null;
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

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        view.getClass();
        if (view2 != null && this.T) {
            View view3 = view2;
            View view4 = null;
            while (view3 != null && view3 != this) {
                if (view3 instanceof ab2) {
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
            int computeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
            if (computeScrollDeltaToGetChildRectOnScreen != 0) {
                scrollBy(0, computeScrollDeltaToGetChildRectOnScreen);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        view.getClass();
        rect.getClass();
        if (this.T) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        nb2.n(this);
        if (m()) {
            this.P = -1;
            this.Q = -1;
        } else {
            this.P = i;
            this.Q = i2;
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
        ReadableMap readableMap2 = this.O;
        if (readableMap2 == null || !readableMap2.equals(readableMap)) {
            this.O = readableMap;
            if (readableMap != null) {
                scrollTo((int) jo0.c0((float) (readableMap.hasKey("x") ? readableMap.getDouble("x") : 0.0d)), (int) jo0.c0((float) (readableMap.hasKey("y") ? readableMap.getDouble("y") : 0.0d)));
            } else {
                scrollTo(0, 0);
            }
        }
    }

    public void setDecelerationRate(float f) {
        getReactScrollViewScrollState().g = f;
        OverScroller overScroller = this.q;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f);
        }
    }

    public void setDisableIntervalMomentum(boolean z) {
        this.H = z;
    }

    public void setEndFillColor(int i) {
        if (i != this.G) {
            this.G = i;
            this.F = new ColorDrawable(this.G);
        }
    }

    public void setFadingEdgeLengthEnd(int i) {
        this.o = i;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i) {
        this.n = i;
        invalidate();
    }

    @Override // com.facebook.react.uimanager.HasChildPressedStateDelay
    public void setHasChildPressedStateDelay(Boolean bool) {
        this.l = bool;
    }

    @Override // defpackage.gb2
    public void setLastScrollDispatchTime(long j) {
        this.k = j;
    }

    public void setMaintainVisibleContentPosition$ReactAndroid(ej1 ej1Var) {
        fj1 fj1Var;
        if (ej1Var != null && this.R == null) {
            fj1 fj1Var2 = new fj1(this, false);
            fj1Var2.c();
            this.R = fj1Var2;
        } else if (ej1Var == null && (fj1Var = this.R) != null) {
            fj1Var.d();
            this.R = null;
        }
        fj1 fj1Var3 = this.R;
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
        this.A = hv1Var;
        n20.e0(this, getPointerEvents(), this.A);
        invalidate();
    }

    public void setPagingEnabled(boolean z) {
        this.C = z;
    }

    public void setPointerEvents(ay1 ay1Var) {
        ay1Var.getClass();
        this.m = ay1Var;
        n20.e0(this, ay1Var, this.A);
    }

    @Override // defpackage.hb2
    public void setReactScrollViewScrollState(lb2 lb2Var) {
        lb2Var.getClass();
        this.x = lb2Var;
        v92 v92Var = ir0.d;
        if (v92Var.enableViewCulling() || v92Var.useTraitHiddenOnAndroid()) {
            int i = lb2Var.b;
            int i2 = lb2Var.c;
            int childCount = getChildCount();
            if (childCount > 1) {
                w82.r("React Native ScrollView should not have more than one child, it should have exactly 1 child; a content View");
                return;
            }
            if (childCount > 0) {
                for (int i3 = 0; i3 < childCount; i3++) {
                    getChildAt(i3).setTranslationY(i);
                }
                setPadding(0, 0, 0, i + i2);
            }
            setRemoveClippedSubviews(this.w);
            Point point = lb2Var.d;
            scrollTo(point.x, point.y);
        }
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (ir0.d.disableSubviewClippingAndroid()) {
            return;
        }
        if (z && this.z == null) {
            this.z = new Rect();
        }
        this.w = z;
        f(null);
    }

    public void setScrollEnabled(boolean z) {
        this.h = z;
    }

    public void setScrollEventThrottle(int i) {
        this.j = i;
    }

    public void setScrollPerfTag(String str) {
    }

    public void setScrollsChildToFocus(boolean z) {
        this.T = z;
    }

    public void setSendMomentumEvents(boolean z) {
        this.E = z;
    }

    public void setSnapInterval(int i) {
        this.I = i;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.J = list;
    }

    public void setSnapToAlignment(int i) {
        this.M = i;
    }

    public void setSnapToEnd(boolean z) {
        this.L = z;
    }

    public void setSnapToStart(boolean z) {
        this.K = z;
    }

    public void setStateWrapper(mx2 mx2Var) {
        this.i = mx2Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        Boolean hasChildPressedStateDelay = getHasChildPressedStateDelay();
        return hasChildPressedStateDelay != null ? hasChildPressedStateDelay.booleanValue() : super.shouldDelayChildPressedState();
    }
}
