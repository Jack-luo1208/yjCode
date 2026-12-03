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
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import com.facebook.react.uimanager.HasChildPressedStateDelay;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b82 extends HorizontalScrollView implements x62, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, b62, ga2, hb2, jb2, fb2, gb2, ib2, ze3, HasChildPressedStateDelay {
    public static Field V;
    public static boolean W;
    public boolean A;
    public int B;
    public List C;
    public boolean D;
    public boolean E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public ay1 J;
    public View K;
    public fj1 L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public mx2 R;
    public int S;
    public long T;
    public Boolean U;
    public int h;
    public final su1 i;
    public final OverScroller j;
    public final vb3 k;
    public final Rect l;
    public final ObjectAnimator m;
    public Rect n;
    public af3 o;
    public boolean p;
    public lb2 q;
    public boolean r;
    public Rect s;
    public hv1 t;
    public boolean u;
    public boolean v;
    public Runnable w;
    public boolean x;
    public ColorDrawable y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b82(v23 v23Var) {
        super(v23Var);
        v23Var.getClass();
        this.h = Integer.MIN_VALUE;
        this.i = new su1();
        this.j = getOverScrollerFromParent();
        this.k = new vb3();
        this.l = new Rect();
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "scrollX", 0, 0);
        ofInt.getClass();
        this.m = ofInt;
        this.n = new Rect();
        this.q = new lb2();
        this.t = ir0.d.enablePropsUpdateReconciliationAndroid() ? hv1.i : hv1.k;
        this.D = true;
        this.E = true;
        this.H = -1;
        this.I = -1;
        this.J = ay1.l;
        this.P = true;
        this.Q = true;
        tc3.p(this, new bb2());
        setOnHierarchyChangeListener(this);
        setClipChildren(false);
        m();
    }

    private final View getContentView() {
        return getChildAt(0);
    }

    private final OverScroller getOverScrollerFromParent() {
        if (!W) {
            W = true;
            try {
                Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
                V = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
            } catch (NoSuchFieldException unused) {
                wg0.t("b82", "Failed to get mScroller field for HorizontalScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = V;
        if (field == null) {
            return null;
        }
        try {
            Object obj = field.get(this);
            if (obj instanceof OverScroller) {
                return (OverScroller) obj;
            }
            wg0.t("b82", "Failed to cast mScroller field in HorizontalScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
            return null;
        } catch (IllegalAccessException e) {
            w82.l("Failed to get mScroller from HorizontalScrollView!", e);
            return null;
        }
    }

    private final int getSnapInterval() {
        int i = this.B;
        return i != 0 ? i : getWidth();
    }

    public final void a() {
        awakenScrollBars();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        arrayList.getClass();
        if (!this.v || this.G) {
            super.addFocusables(arrayList, i, i2);
            return;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        super.addFocusables(arrayList2, i, i2);
        Iterator<View> it = arrayList2.iterator();
        it.getClass();
        while (it.hasNext()) {
            View next = it.next();
            next.getClass();
            View view = next;
            if (j(view) == 0 || h(view) || view.isFocused()) {
                arrayList.add(view);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean arrowScroll(int i) {
        if (!this.v) {
            return super.arrowScroll(i);
        }
        boolean z = true;
        this.G = true;
        if (getChildCount() != 0) {
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus(), i);
            View contentView = getContentView();
            if (findNextFocus != null && contentView != null) {
                for (ViewParent parent = findNextFocus.getParent(); parent != null && parent.getParent() != null; parent = parent.getParent()) {
                    if (parent == contentView) {
                        if (j(findNextFocus) != 0) {
                            int j = j(findNextFocus);
                            Rect rect = this.l;
                            findNextFocus.getDrawingRect(rect);
                            if (j == 0 || Math.abs(j) >= rect.width() / 2) {
                                p(i);
                            }
                        }
                        findNextFocus.requestFocus();
                    }
                }
            }
            p(i);
        } else {
            z = false;
        }
        this.G = false;
        return z;
    }

    public final void b(int i) {
        int floor;
        int min;
        int i2;
        int i3;
        OverScroller overScroller;
        int i4 = i;
        if (getChildCount() == 0) {
            return;
        }
        if (this.B == 0 && this.C == null && this.F == 0) {
            double snapInterval = getSnapInterval();
            double g = nb2.g(this, getScrollX(), getReactScrollViewScrollState().a.x, i4);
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
            this.r = true;
            i((int) d2, getScrollY());
            return;
        }
        boolean z = getFlingAnimator() != this.m;
        int max = Math.max(0, computeHorizontalScrollRange() - getWidth());
        int n2 = n(i);
        if (this.A) {
            n2 = getScrollX();
        }
        int width = (getWidth() - getPaddingStart()) - getPaddingEnd();
        if (getLayoutDirection() == 1) {
            n2 = max - n2;
            i4 = -i4;
        }
        List list = this.C;
        if (list == null || list.isEmpty()) {
            int i5 = this.F;
            if (i5 != 0) {
                int i6 = this.B;
                if (i6 > 0) {
                    double d3 = n2 / i6;
                    double floor3 = Math.floor(d3);
                    int i7 = this.B;
                    floor = Math.max(c(i5, (int) (floor3 * i7), i7, width), 0);
                    int i8 = this.F;
                    double ceil2 = Math.ceil(d3);
                    int i9 = this.B;
                    min = Math.min(c(i8, (int) (ceil2 * i9), i9, width), max);
                } else {
                    View contentView = getContentView();
                    ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
                    if (viewGroup == null) {
                        return;
                    }
                    int childCount = viewGroup.getChildCount();
                    int i10 = max;
                    int i11 = i10;
                    int i12 = 0;
                    int i13 = 0;
                    for (int i14 = 0; i14 < childCount; i14++) {
                        View childAt = viewGroup.getChildAt(i14);
                        int c = c(this.F, childAt.getLeft(), childAt.getWidth(), width);
                        if (c <= n2 && n2 - c < n2 - i12) {
                            i12 = c;
                        }
                        if (c >= n2 && c - n2 < i11 - n2) {
                            i11 = c;
                        }
                        i10 = Math.min(i10, c);
                        i13 = Math.max(i13, c);
                    }
                    floor = Math.max(i12, i10);
                    min = Math.min(i11, i13);
                }
            } else {
                double snapInterval2 = getSnapInterval();
                double d4 = n2 / snapInterval2;
                floor = (int) (Math.floor(d4) * snapInterval2);
                min = Math.min((int) (Math.ceil(d4) * snapInterval2), max);
            }
            i2 = max;
            i3 = 0;
        } else {
            i3 = ((Number) list.get(0)).intValue();
            i2 = ((Number) list.get(list.size() - 1)).intValue();
            int size = list.size();
            min = max;
            floor = 0;
            for (int i15 = 0; i15 < size; i15++) {
                int intValue = ((Number) list.get(i15)).intValue();
                if (intValue <= n2 && n2 - intValue < n2 - floor) {
                    floor = intValue;
                }
                if (intValue >= n2 && intValue - n2 < min - n2) {
                    min = intValue;
                }
            }
        }
        int i16 = n2 - floor;
        int i17 = min - n2;
        int i18 = Math.abs(i16) < Math.abs(i17) ? floor : min;
        int scrollX = getScrollX();
        if (getLayoutDirection() == 1) {
            scrollX = max - scrollX;
        }
        if (this.E || n2 < i2) {
            if (this.D || n2 > i3) {
                if (i4 > 0) {
                    if (!z) {
                        i4 += (int) (i17 * 10.0d);
                    }
                    n2 = min;
                } else if (i4 < 0) {
                    if (!z) {
                        i4 -= (int) (i16 * 10.0d);
                    }
                    n2 = floor;
                } else {
                    n2 = i18;
                }
            } else if (scrollX > i3) {
                n2 = i3;
            }
        } else if (scrollX < i2) {
            n2 = i2;
        }
        int min2 = Math.min(Math.max(0, n2), max);
        if (getLayoutDirection() == 1) {
            min2 = max - min2;
            i4 = -i4;
        }
        if (z || (overScroller = this.j) == null) {
            i(min2, getScrollY());
            return;
        }
        this.r = true;
        int scrollX2 = getScrollX();
        int scrollY = getScrollY();
        if (i4 == 0) {
            i4 = min2 - getScrollX();
        }
        overScroller.fling(scrollX2, scrollY, i4, 0, min2, min2, 0, 0, (min2 == 0 || min2 == max) ? width / 2 : 0, 0);
        postInvalidateOnAnimation();
    }

    public final int c(int i, int i2, int i3, int i4) {
        int i5;
        if (i == 1) {
            return i2;
        }
        if (i == 2) {
            i5 = (i4 - i3) / 2;
        } else {
            if (i != 3) {
                w82.r(jv1.d(this.F, "Invalid SnapToAlignment value: "));
                return 0;
            }
            i5 = i4 - i3;
        }
        return i2 - i5;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return getScrollEnabled() && super.canScrollHorizontally(i);
    }

    @Override // defpackage.fb2
    public final void d(int i, int i2) {
        ObjectAnimator objectAnimator = this.m;
        objectAnimator.cancel();
        int f = nb2.f(getContext());
        objectAnimator.setDuration(f).setIntValues(i, i2);
        objectAnimator.start();
        if (this.x) {
            nb2.d(this, f > 0 ? (i2 - i) / f : 0, 0);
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
                    float axisValue = motionEvent.getAxisValue(10);
                    if (axisValue != 0.0f) {
                        boolean dispatchGenericMotionEvent = super.dispatchGenericMotionEvent(motionEvent);
                        if (!dispatchGenericMotionEvent || (!this.v && this.B == 0 && this.C == null && this.F == 0)) {
                            l(0, 0);
                            return dispatchGenericMotionEvent;
                        }
                        Runnable runnable = this.w;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                            this.w = null;
                        }
                        z72 z72Var = new z72(this, axisValue, 0);
                        this.w = z72Var;
                        postOnAnimationDelayed(z72Var, 20L);
                        return dispatchGenericMotionEvent;
                    }
                }
                return super.dispatchGenericMotionEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.z != 0) {
            View contentView = getContentView();
            ColorDrawable colorDrawable = this.y;
            if (colorDrawable != null && contentView != null && contentView.getRight() < getWidth()) {
                colorDrawable.setBounds(contentView.getRight(), 0, getWidth(), getHeight());
                colorDrawable.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // defpackage.ga2
    public final void e(int i, int i2, int i3, int i4) {
        this.n.set(i, i2, i3, i4);
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        int keyCode = keyEvent.getKeyCode();
        if (getScrollEnabled() || !(keyCode == 21 || keyCode == 22)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // defpackage.x62
    public final void f(Set set) {
        if (this.p) {
            Trace.beginSection(f00.p0("ReactHorizontalScrollView.updateClippingRect"));
            try {
                Rect rect = this.s;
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

    @Override // android.widget.HorizontalScrollView
    public final void fling(int i) {
        if (Build.VERSION.SDK_INT == 28) {
            i = (int) (Math.signum(this.i.c) * Math.abs(i));
        }
        int i2 = i;
        if (this.v) {
            b(i2);
        } else if (this.j != null) {
            this.j.fling(getScrollX(), getScrollY(), i2, 0, 0, Integer.MAX_VALUE, 0, 0, ((getWidth() - getPaddingStart()) - getPaddingEnd()) / 2, 0);
            postInvalidateOnAnimation();
        } else {
            super.fling(i2);
        }
        l(i2, 0);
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
        o(i, Integer.MAX_VALUE);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean getChildVisibleRect(View view, Rect rect, Point point) {
        view.getClass();
        rect.getClass();
        return super.getChildVisibleRect(view, rect, point);
    }

    public int getFadingEdgeLengthEnd() {
        return this.N;
    }

    public int getFadingEdgeLengthStart() {
        return this.M;
    }

    @Override // defpackage.fb2
    public ValueAnimator getFlingAnimator() {
        return this.m;
    }

    public Boolean getHasChildPressedStateDelay() {
        return this.U;
    }

    @Override // defpackage.gb2
    public long getLastScrollDispatchTime() {
        return this.T;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getLeftFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? getFadingEdgeLengthEnd() : getFadingEdgeLengthStart()) / Math.max(getFadingEdgeLengthStart(), getFadingEdgeLengthEnd());
    }

    @Override // defpackage.ga2
    public String getOverflow() {
        int ordinal = this.t.ordinal();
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
        return this.n;
    }

    public ay1 getPointerEvents() {
        return this.J;
    }

    @Override // defpackage.hb2
    public lb2 getReactScrollViewScrollState() {
        return this.q;
    }

    @Override // defpackage.x62
    public boolean getRemoveClippedSubviews() {
        return this.p;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getRightFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? getFadingEdgeLengthStart() : getFadingEdgeLengthEnd()) / Math.max(getFadingEdgeLengthStart(), getFadingEdgeLengthEnd());
    }

    @Override // defpackage.b62
    public boolean getScrollEnabled() {
        return this.Q;
    }

    @Override // defpackage.gb2
    public int getScrollEventThrottle() {
        return this.S;
    }

    @Override // defpackage.jb2
    public mx2 getStateWrapper() {
        return this.R;
    }

    @Override // defpackage.ze3
    public af3 getVirtualViewContainerState() {
        af3 af3Var = this.o;
        if (af3Var == null) {
            af3Var = ir0.d.enableVirtualViewContainerStateExperimental() ? new cf3(this) : new bf3(this);
            this.o = af3Var;
        }
        return af3Var;
    }

    @Override // defpackage.b62
    public final boolean h(View view) {
        int j = j(view);
        Rect rect = this.l;
        view.getDrawingRect(rect);
        return j != 0 && Math.abs(j) < rect.width();
    }

    @Override // defpackage.ib2
    public final void i(int i, int i2) {
        nb2.m(this, i, i2);
        View contentView = getContentView();
        if (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) {
            this.H = i;
            this.I = i2;
        } else {
            this.H = -1;
            this.I = -1;
        }
    }

    public final int j(View view) {
        Rect rect = this.l;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return computeScrollDeltaToGetChildRectOnScreen(rect);
    }

    @Override // defpackage.x62
    public final void k(Rect rect) {
        rect.getClass();
        Rect rect2 = this.s;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            w82.r("Required value was null.");
        }
    }

    public final void l(int i, int i2) {
        if (this.w != null) {
            return;
        }
        if (this.x) {
            nb2.d(this, i, i2);
        }
        this.r = false;
        a82 a82Var = new a82(this, 0);
        this.w = a82Var;
        postOnAnimationDelayed(a82Var, 20L);
    }

    public final void m() {
        this.n = new Rect();
        this.o = null;
        this.r = false;
        this.s = null;
        this.t = ir0.d.enablePropsUpdateReconciliationAndroid() ? hv1.i : hv1.k;
        this.u = false;
        this.v = false;
        this.w = null;
        this.p = false;
        setScrollEnabled(true);
        this.x = false;
        this.y = null;
        this.z = 0;
        this.A = false;
        this.B = 0;
        this.C = null;
        this.D = true;
        this.E = true;
        this.F = 0;
        this.G = false;
        this.H = -1;
        this.I = -1;
        setStateWrapper(null);
        this.q = new lb2();
        setPointerEvents(ay1.l);
        setLastScrollDispatchTime(0L);
        setScrollEventThrottle(0);
        this.K = null;
        this.L = null;
        setFadingEdgeLengthStart(0);
        setFadingEdgeLengthEnd(0);
        this.O = false;
        this.P = true;
    }

    public final int n(int i) {
        return getFlingAnimator() == this.m ? nb2.l(this, i, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x : nb2.g(this, getScrollX(), getReactScrollViewScrollState().a.x, i) + nb2.l(this, i, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x;
    }

    public final void o(int i, int i2) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.j;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currX = overScroller.getCurrX();
        boolean computeScrollOffset = overScroller.computeScrollOffset();
        overScroller.forceFinished(true);
        if (!computeScrollOffset) {
            scrollTo((overScroller.getCurrX() - currX) + i, getScrollY());
            return;
        }
        this.j.fling(i, getScrollY(), (int) (overScroller.getCurrVelocity() * Math.signum(overScroller.getFinalX() - overScroller.getStartX())), 0, 0, i2, 0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.p) {
            f(null);
        }
        fj1 fj1Var = this.L;
        if (fj1Var != null) {
            fj1Var.c();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        view.getClass();
        view2.getClass();
        this.K = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        view.getClass();
        view2.getClass();
        View view3 = this.K;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
        }
        this.K = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fj1 fj1Var = this.L;
        if (fj1Var != null) {
            fj1Var.d();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        if (this.t != hv1.i) {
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

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (getScrollEnabled() && (motionEvent.getAction() != 0 || wa2.s(this, motionEvent, true) == null)) {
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
                    this.u = true;
                    this.O = false;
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

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        OverScroller overScroller;
        int i5 = this.h;
        if (i5 != Integer.MIN_VALUE && (overScroller = this.j) != null && i5 != overScroller.getFinalX() && !overScroller.isFinished()) {
            overScroller.startScroll(this.h, overScroller.getFinalY(), 0, 0);
            overScroller.forceFinished(true);
            this.h = Integer.MIN_VALUE;
        }
        View contentView = getContentView();
        if (contentView != null && contentView.getWidth() != 0 && contentView.getHeight() != 0) {
            int i6 = this.H;
            if (i6 == -1) {
                i6 = getScrollX();
            }
            int i7 = this.I;
            if (i7 == -1) {
                i7 = getScrollY();
            }
            scrollTo(i6, i7);
        }
        nb2.b(this);
        af3 af3Var = this.o;
        if (af3Var != null) {
            af3Var.d(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.getClass();
        if (this.K == null) {
            return;
        }
        if (view.getLayoutDirection() == 1) {
            if (getFlingAnimator().isRunning()) {
                getFlingAnimator().end();
            }
            int i9 = i3 - i;
            int scrollX = i9 - (i7 - getScrollX());
            scrollTo(scrollX, getScrollY());
            o(scrollX, i9 - getWidth());
        }
        nb2.a(this);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        OverScroller overScroller;
        a21.i(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = getMeasuredHeight() != size2;
        setMeasuredDimension(size, size2);
        if (!z || (overScroller = this.j) == null) {
            return;
        }
        this.h = overScroller.getCurrX();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        int max;
        OverScroller overScroller = this.j;
        if (overScroller != null && !overScroller.isFinished() && overScroller.getCurrX() != overScroller.getFinalX() && i >= (max = Math.max(computeHorizontalScrollRange() - getWidth(), 0))) {
            overScroller.abortAnimation();
            i = max;
        }
        if (ir0.d.shouldTriggerResponderTransferOnScrollAndroid() && z && !this.O) {
            nb2.c(this, co2.k, 0.0f, 0.0f, false);
            this.O = true;
        }
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        su1 su1Var = this.i;
        Trace.beginSection(f00.p0("ReactHorizontalScrollView.onScrollChanged"));
        try {
            super.onScrollChanged(i, i2, i3, i4);
            this.r = true;
            if (su1Var.a(i, i2)) {
                if (this.p) {
                    f(null);
                }
                float f = su1Var.c;
                float f2 = su1Var.d;
                CopyOnWriteArrayList copyOnWriteArrayList = nb2.a;
                nb2.o(this, getScrollX(), getScrollY());
                nb2.c(this, co2.k, f, f2, false);
                af3 af3Var = this.o;
                if (af3Var != null) {
                    af3Var.d(null);
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.p) {
            f(null);
        }
        af3 af3Var = this.o;
        if (af3Var != null) {
            af3Var.d(null);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        motionEvent.getClass();
        if (getScrollEnabled()) {
            ay1 pointerEvents = getPointerEvents();
            ay1.h.getClass();
            if (ls1.q(pointerEvents)) {
                vb3 vb3Var = this.k;
                vb3Var.a(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 1 && this.u) {
                    nb2.n(this);
                    float f = vb3Var.b;
                    float f2 = vb3Var.c;
                    nb2.c(this, co2.j, f, f2, false);
                    if (!ir0.d.shouldTriggerResponderTransferOnScrollAndroid()) {
                        ir0.l0(this, motionEvent);
                    }
                    this.u = false;
                    l(Math.round(f), Math.round(f2));
                }
                if (actionMasked == 0 && (runnable = this.w) != null) {
                    removeCallbacks(runnable);
                    this.w = null;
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

    public final void p(int i) {
        int width = getWidth();
        int scrollX = getScrollX();
        int i2 = scrollX / width;
        if (scrollX % width != 0) {
            i2++;
        }
        int i3 = i == 17 ? i2 - 1 : i2 + 1;
        if (i3 < 0) {
            i3 = 0;
        }
        i(i3 * width, getScrollY());
        l(0, 0);
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean pageScroll(int i) {
        boolean pageScroll = super.pageScroll(i);
        if (this.v && pageScroll) {
            l(0, 0);
        }
        return pageScroll;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        int j;
        view.getClass();
        if (view2 != null && !this.v && this.P && (j = j(view2)) != 0) {
            scrollBy(j, 0);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        view.getClass();
        rect.getClass();
        if (this.P) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        nb2.n(this);
        View contentView = getContentView();
        if (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) {
            this.H = i;
            this.I = i2;
        } else {
            this.H = -1;
            this.I = -1;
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

    public void setDecelerationRate(float f) {
        getReactScrollViewScrollState().g = f;
        OverScroller overScroller = this.j;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f);
        }
    }

    public void setDisableIntervalMomentum(boolean z) {
        this.A = z;
    }

    public void setEndFillColor(int i) {
        if (i != this.z) {
            this.z = i;
            this.y = new ColorDrawable(i);
        }
    }

    public void setFadingEdgeLengthEnd(int i) {
        this.N = i;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i) {
        this.M = i;
        invalidate();
    }

    @Override // com.facebook.react.uimanager.HasChildPressedStateDelay
    public void setHasChildPressedStateDelay(Boolean bool) {
        this.U = bool;
    }

    @Override // defpackage.gb2
    public void setLastScrollDispatchTime(long j) {
        this.T = j;
    }

    public void setMaintainVisibleContentPosition$ReactAndroid(ej1 ej1Var) {
        if (ej1Var != null && this.L == null) {
            fj1 fj1Var = new fj1(this, true);
            this.L = fj1Var;
            fj1Var.c();
        } else if (ej1Var == null) {
            fj1 fj1Var2 = this.L;
            if (fj1Var2 != null) {
                fj1Var2.d();
            }
            this.L = null;
        }
        fj1 fj1Var3 = this.L;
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
        this.t = hv1Var;
        n20.e0(this, getPointerEvents(), this.t);
        invalidate();
    }

    public void setPagingEnabled(boolean z) {
        this.v = z;
    }

    public void setPointerEvents(ay1 ay1Var) {
        ay1Var.getClass();
        this.J = ay1Var;
        n20.e0(this, ay1Var, this.t);
    }

    @Override // defpackage.hb2
    public void setReactScrollViewScrollState(lb2 lb2Var) {
        lb2Var.getClass();
        this.q = lb2Var;
        v92 v92Var = ir0.d;
        if (v92Var.enableViewCulling() || v92Var.useTraitHiddenOnAndroid()) {
            Point point = lb2Var.d;
            scrollTo(point.x, point.y);
        }
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (ir0.d.disableSubviewClippingAndroid()) {
            return;
        }
        if (z && this.s == null) {
            this.s = new Rect();
        }
        this.p = z;
        f(null);
    }

    public void setScrollEnabled(boolean z) {
        this.Q = z;
    }

    public void setScrollEventThrottle(int i) {
        this.S = i;
    }

    public void setScrollPerfTag(String str) {
    }

    public void setScrollsChildToFocus(boolean z) {
        this.P = z;
    }

    public void setSendMomentumEvents(boolean z) {
        this.x = z;
    }

    public void setSnapInterval(int i) {
        this.B = i;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.C = list;
    }

    public void setSnapToAlignment(int i) {
        this.F = i;
    }

    public void setSnapToEnd(boolean z) {
        this.E = z;
    }

    public void setSnapToStart(boolean z) {
        this.D = z;
    }

    public void setStateWrapper(mx2 mx2Var) {
        this.R = mx2Var;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        Boolean hasChildPressedStateDelay = getHasChildPressedStateDelay();
        return hasChildPressedStateDelay != null ? hasChildPressedStateDelay.booleanValue() : super.shouldDelayChildPressedState();
    }
}
