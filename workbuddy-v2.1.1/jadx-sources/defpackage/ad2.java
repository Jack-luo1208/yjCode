package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.config.ReactFeatureFlags;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ad2 extends ViewGroup implements x62, oa2, ga2 {
    public static final ViewGroup.LayoutParams C = new ViewGroup.LayoutParams(0, 0);
    public ReadableMap A;
    public hv1 B;
    public final Rect h;
    public int i;
    public boolean j;
    public volatile boolean k;
    public View[] l;
    public int m;
    public Rect n;
    public Rect o;
    public ay1 p;
    public List q;
    public qi r;
    public nu1 s;
    public boolean t;
    public float u;
    public boolean v;
    public LinkedHashSet w;
    public zc2 x;
    public boolean y;
    public ReadableMap z;

    public ad2(Context context) {
        super(context);
        this.h = new Rect();
        this.p = ay1.l;
        h();
        this.B = hv1.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.accessibility.AccessibilityManager$AccessibilityStateChangeListener, zc2] */
    @Override // android.view.ViewGroup, android.view.View
    public final void addChildrenForAccessibility(ArrayList arrayList) {
        arrayList.getClass();
        Object tag = getTag(R.id.accessibility_order_parent);
        List list = tag instanceof ad2 ? ((ad2) tag).q : null;
        List list2 = this.q;
        int i = 0;
        if (list2 == null) {
            if (list == null) {
                m(arrayList);
                return;
            }
            if (!isFocusable()) {
                m(arrayList);
                return;
            }
            if (!isFocusable() || (getContentDescription() != null && !a21.h(getContentDescription(), ""))) {
                if (!isFocusable() || getContentDescription() == null) {
                    return;
                }
                a21.h(getContentDescription(), "");
                return;
            }
            m(arrayList);
            int childCount = getChildCount();
            while (i < childCount) {
                View childAt = getChildAt(i);
                childAt.getClass();
                bq1.o(childAt, list);
                i++;
            }
            return;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (this.x == null && accessibilityManager != 0) {
            ?? r3 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: zc2
                @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                public final void onAccessibilityStateChanged(boolean z) {
                    if (z) {
                        return;
                    }
                    ad2 ad2Var = ad2.this;
                    int childCount2 = ad2Var.getChildCount();
                    for (int i2 = 0; i2 < childCount2; i2++) {
                        View childAt2 = ad2Var.getChildAt(i2);
                        childAt2.getClass();
                        bq1.M(childAt2);
                    }
                }
            };
            accessibilityManager.addAccessibilityStateChangeListener(r3);
            this.x = r3;
        }
        int size = list2.size();
        View[] viewArr = new View[size];
        int childCount2 = getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt2 = getChildAt(i2);
            childAt2.getClass();
            bq1.c(childAt2, this, list2, viewArr);
        }
        while (i < size) {
            View view = viewArr[i];
            if (view != null) {
                if (view.isFocusable()) {
                    arrayList.add(view);
                } else {
                    view.addChildrenForAccessibility(arrayList);
                }
            }
            i++;
        }
    }

    public final void d(View view, boolean z) {
        if (this.k) {
            Object tag = view.getTag(R.id.view_clipped);
            if (!Boolean.valueOf(z).equals(tag)) {
                ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_ON_VIEW_REMOVED, new ReactNoCrashSoftException("View clipping tag mismatch: tag=" + tag + " expected=" + z));
            }
        }
        if (this.j) {
            view.setTag(R.id.view_clipped, Boolean.valueOf(z));
        } else {
            view.setTag(R.id.view_clipped, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.B != hv1.i || getTag(R.id.filter) != null) {
            f00.o(this, canvas, null);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        ay1 pointerEvents = getPointerEvents();
        ay1.h.getClass();
        if (ls1.r(pointerEvents)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        viewStructure.getClass();
        try {
            super.dispatchProvideStructure(viewStructure);
        } catch (NullPointerException e) {
            wg0.h("ReactNative", "NullPointerException when executing dispatchProvideStructure", e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (Build.VERSION.SDK_INT < 29 || !a21.Q(this)) {
            super.draw(canvas);
            return;
        }
        Rect overflowInset = getOverflowInset();
        canvas.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), null);
        super.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        /*
            r11 = this;
            r12.getClass()
            r13.getClass()
            float r0 = r13.getElevation()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L13
            r0 = r2
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 == 0) goto L19
            defpackage.bq1.q(r12, r2)
        L19:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            r4 = 0
            if (r2 < r3) goto L62
            boolean r2 = defpackage.a21.Q(r11)
            if (r2 == 0) goto L62
            r2 = 2131296573(0x7f09013d, float:1.8211066E38)
            java.lang.Object r2 = r13.getTag(r2)
            boolean r3 = defpackage.sa2.x(r2)
            if (r3 == 0) goto L37
            android.graphics.BlendMode r4 = defpackage.sa2.d(r2)
        L37:
            if (r4 == 0) goto L62
            android.graphics.Paint r10 = new android.graphics.Paint
            r10.<init>()
            defpackage.sa2.p(r10, r4)
            android.graphics.Rect r2 = r11.getOverflowInset()
            int r3 = r2.left
            float r6 = (float) r3
            int r3 = r2.top
            float r7 = (float) r3
            int r3 = r11.getWidth()
            int r5 = r2.right
            int r5 = -r5
            int r3 = r3 + r5
            float r8 = (float) r3
            int r3 = r11.getHeight()
            int r2 = r2.bottom
            int r2 = -r2
            int r3 = r3 + r2
            float r9 = (float) r3
            r5 = r12
            r5.saveLayer(r6, r7, r8, r9, r10)
            goto L63
        L62:
            r5 = r12
        L63:
            boolean r11 = super.drawChild(r5, r13, r14)
            if (r4 == 0) goto L6c
            r5.restore()
        L6c:
            if (r0 == 0) goto L71
            defpackage.bq1.q(r5, r1)
        L71:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad2.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override // defpackage.ga2
    public final void e(int i, int i2, int i3, int i4) {
        if (a21.Q(this) && (getOverflowInset().left != i || getOverflowInset().top != i2 || getOverflowInset().right != i3 || getOverflowInset().bottom != i4)) {
            invalidate();
        }
        getOverflowInset().set(i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        super.endViewTransition(view);
        LinkedHashSet linkedHashSet = this.w;
        if (linkedHashSet != null) {
            linkedHashSet.remove(Integer.valueOf(view.getId()));
        }
    }

    @Override // defpackage.x62
    public void f(Set set) {
        if (this.j) {
            Rect rect = this.n;
            if (rect == null) {
                w82.r("Required value was null.");
            } else {
                y62.a(this, rect);
                o(rect, set);
            }
        }
    }

    public final void g() {
        this.y = false;
        super.clearFocus();
    }

    public final int getAllChildrenCount$ReactAndroid() {
        return this.m;
    }

    public final List<String> getAxOrderList() {
        return this.q;
    }

    @Override // android.view.View
    public Rect getClipBounds() {
        if (!ir0.d.syncAndroidClipBoundsWithOverflow() || this.B == hv1.i) {
            return super.getClipBounds();
        }
        Rect rect = new Rect();
        f00.K(this, rect);
        return rect;
    }

    @Override // android.view.View
    public final boolean getClipBounds(Rect rect) {
        rect.getClass();
        if (!ir0.d.syncAndroidClipBoundsWithOverflow() || this.B == hv1.i) {
            return super.getClipBounds(rect);
        }
        f00.K(this, rect);
        return true;
    }

    public final Rect getClippingRect$ReactAndroid() {
        return this.n;
    }

    public Rect getHitSlopRect() {
        return this.o;
    }

    public final ReadableMap getNativeBackgroundMap$ReactAndroid() {
        return this.z;
    }

    public final ReadableMap getNativeForegroundMap$ReactAndroid() {
        return this.A;
    }

    @Override // defpackage.ga2
    public String getOverflow() {
        int ordinal = this.B.ordinal();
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
        return this.h;
    }

    @Override // defpackage.oa2
    public ay1 getPointerEvents() {
        return this.p;
    }

    @Override // defpackage.x62
    public boolean getRemoveClippedSubviews() {
        if (ir0.d.disableSubviewClippingAndroid()) {
            return false;
        }
        return this.j;
    }

    public final boolean get_removeClippedSubviews$ReactAndroid() {
        return this.j;
    }

    public final void h() {
        setClipChildren(false);
        this.j = false;
        this.k = false;
        this.l = null;
        this.m = 0;
        this.n = null;
        setHitSlopRect(null);
        this.B = hv1.i;
        setPointerEvents(ay1.l);
        this.r = null;
        this.s = null;
        this.t = false;
        this.u = 1.0f;
        this.v = true;
        this.w = null;
        this.z = null;
        this.A = null;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.t;
    }

    public final boolean i(View view, Integer num) {
        if (view == null) {
            w82.r("Required value was null.");
            return false;
        }
        Object tag = view.getTag(R.id.view_clipped);
        if (tag != null) {
            return ((Boolean) tag).booleanValue();
        }
        ViewParent parent = view.getParent();
        LinkedHashSet linkedHashSet = this.w;
        boolean z = linkedHashSet != null && linkedHashSet.contains(Integer.valueOf(view.getId()));
        if (num != null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_IS_VIEW_CLIPPED, new ReactNoCrashSoftException("View missing clipping tag: index=" + num + " parentNull=" + (parent == null) + " parentThis=" + (parent == this) + " transitioning=" + z));
        }
        if (parent == null || z) {
            return true;
        }
        if (parent == this) {
            return false;
        }
        w82.r("Check failed.");
        return false;
    }

    public void j() {
        qi qiVar;
        this.i++;
        View[] viewArr = this.l;
        if (viewArr != null && (qiVar = this.r) != null) {
            if (qiVar != null) {
                qiVar.i = null;
            }
            int i = this.m;
            for (int i2 = 0; i2 < i; i2++) {
                View view = viewArr[i2];
                if (view != null) {
                    view.removeOnLayoutChangeListener(this.r);
                }
            }
        }
        h();
        getOverflowInset().setEmpty();
        removeAllViews();
        if (getParent() != null) {
            ViewParent parent = getParent();
            parent.getClass();
            ((ViewGroup) parent).removeView(this);
        }
        super.setBackground(null);
        setPointerEvents(ay1.l);
        this.y = false;
    }

    @Override // defpackage.x62
    public final void k(Rect rect) {
        rect.getClass();
        Rect rect2 = this.n;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            w82.r("Required value was null.");
        }
    }

    public final void l() {
        if (isAttachedToWindow()) {
            super.requestFocus(130, null);
        } else {
            this.y = true;
        }
    }

    public final void m(ArrayList arrayList) {
        try {
            super.addChildrenForAccessibility(arrayList);
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            if (message == null || !yx2.F0(message, "descendant of this view")) {
                throw e;
            }
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_ADD_CHILDREN_FOR_ACCESSIBILITY, e);
        }
    }

    public final void n() {
        if (this.v) {
            setAlpha(this.u);
            return;
        }
        float rotationX = getRotationX();
        float rotationY = getRotationY();
        if (rotationX < -90.0f || rotationX >= 90.0f || rotationY < -90.0f || rotationY >= 90.0f) {
            setAlpha(0.0f);
        } else {
            setAlpha(this.u);
        }
    }

    public final void o(Rect rect, Set set) {
        rect.getClass();
        View[] viewArr = this.l;
        if (viewArr == null) {
            w82.r("Required value was null.");
            return;
        }
        this.k = true;
        int i = this.m;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            try {
                p(rect, i3, i2, set);
                if (i(viewArr[i3], Integer.valueOf(i3))) {
                    i2++;
                }
                if (i3 - i2 > getChildCount()) {
                    int childCount = getChildCount();
                    int i4 = this.m;
                    int i5 = this.i;
                    int size = set != null ? set.size() : 0;
                    StringBuilder p = st2.p("Invalid clipping state. i=", i3, " clippedSoFar=", i2, " count=");
                    p.append(childCount);
                    p.append(" allChildrenCount=");
                    p.append(i4);
                    p.append(" recycleCount=");
                    p.append(i5);
                    p.append("  excludedViews=");
                    p.append(size);
                    throw new IllegalStateException(p.toString());
                }
            } catch (IndexOutOfBoundsException e) {
                HashSet hashSet = new HashSet();
                int i6 = 0;
                for (int i7 = 0; i7 < i3; i7++) {
                    i6 += i(viewArr[i7], Integer.valueOf(i7)) ? 1 : 0;
                    hashSet.add(viewArr[i7]);
                }
                int childCount2 = getChildCount();
                int i8 = this.m;
                int i9 = this.i;
                int size2 = hashSet.size();
                int size3 = set != null ? set.size() : 0;
                StringBuilder p2 = st2.p("Invalid clipping state. i=", i3, " clippedSoFar=", i2, " count=");
                p2.append(childCount2);
                p2.append(" allChildrenCount=");
                p2.append(i8);
                p2.append(" recycleCount=");
                p2.append(i9);
                p2.append(" realClippedSoFar=");
                p2.append(i6);
                p2.append(" uniqueViewsCount=");
                p2.append(size2);
                p2.append(" excludedViews=");
                p2.append(size3);
                throw new IllegalStateException(p2.toString(), e);
            }
        }
        this.k = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.j) {
            f(null);
        }
        if (this.y) {
            l();
            this.y = false;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        ReadableMap readableMap = this.z;
        if (readableMap != null) {
            this.z = readableMap;
            Context context = getContext();
            context.getClass();
            f00.g0(this, i72.a(context, readableMap));
        }
        ReadableMap readableMap2 = this.A;
        if (readableMap2 != null) {
            this.A = readableMap2;
            Context context2 = getContext();
            context2.getClass();
            setForeground(i72.a(context2, readableMap2));
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!ReactFeatureFlags.dispatchPointerEvents) {
            return super.onHoverEvent(motionEvent);
        }
        ay1 pointerEvents = getPointerEvents();
        ay1.h.getClass();
        return ls1.q(pointerEvents);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int i;
        motionEvent.getClass();
        nu1 nu1Var = this.s;
        if (nu1Var == null || (i = ((x21) nu1Var).a) == -1 || motionEvent.getAction() == 1 || getId() != i) {
            ls1 ls1Var = ay1.h;
            ay1 pointerEvents = getPointerEvents();
            ls1Var.getClass();
            if (ls1.r(pointerEvents)) {
                return super.onInterceptTouchEvent(motionEvent);
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        a21.i(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.j) {
            f(null);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        ay1 pointerEvents = getPointerEvents();
        ay1.h.getClass();
        return ls1.q(pointerEvents);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        view.getClass();
        UiThreadUtil.assertOnUiThread();
        d(view, false);
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        view.getClass();
        UiThreadUtil.assertOnUiThread();
        d(view, true);
        if (view.getParent() != null) {
            int id = view.getId();
            if (this.w == null) {
                this.w = new LinkedHashSet();
            }
            LinkedHashSet linkedHashSet = this.w;
            if (linkedHashSet != null) {
                linkedHashSet.add(Integer.valueOf(id));
            }
        }
        super.onViewRemoved(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        if (r9 != false) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [ad2, android.view.View, android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(android.graphics.Rect r9, int r10, int r11, java.util.Set r12) {
        /*
            r8 = this;
            com.facebook.react.bridge.UiThreadUtil.assertOnUiThread()
            android.view.View[] r0 = r8.l
            r1 = 0
            if (r0 == 0) goto Lb
            r0 = r0[r10]
            goto Lc
        Lb:
            r0 = r1
        Lc:
            if (r0 == 0) goto Lab
            int r2 = r0.getLeft()
            int r3 = r0.getTop()
            int r4 = r0.getRight()
            int r5 = r0.getBottom()
            boolean r9 = r9.intersects(r2, r3, r4, r5)
            android.view.animation.Animation r2 = r0.getAnimation()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            boolean r2 = r2.hasEnded()
            if (r2 != 0) goto L32
            r2 = r4
            goto L33
        L32:
            r2 = r3
        L33:
            if (r12 == 0) goto L45
            int r5 = r0.getId()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r5 = r12.contains(r5)
            if (r5 != r4) goto L45
            r5 = r4
            goto L46
        L45:
            r5 = r3
        L46:
            if (r12 == 0) goto L49
            r3 = r4
        L49:
            r6 = 2131296816(0x7f090230, float:1.821156E38)
            if (r9 != 0) goto L6c
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            boolean r7 = r8.i(r0, r7)
            if (r7 != 0) goto L6c
            if (r2 != 0) goto L6c
            android.view.View r2 = r8.getFocusedChild()
            if (r0 == r2) goto L6c
            if (r5 != 0) goto L6c
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            r0.setTag(r6, r9)
            r8.removeViewInLayout(r0)
        L6a:
            r3 = r4
            goto L94
        L6c:
            if (r5 != 0) goto L70
            if (r9 == 0) goto L91
        L70:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            boolean r2 = r8.i(r0, r2)
            if (r2 == 0) goto L91
            int r10 = r10 - r11
            if (r10 < 0) goto L8b
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r0.setTag(r6, r9)
            android.view.ViewGroup$LayoutParams r9 = defpackage.ad2.C
            r8.addViewInLayout(r0, r10, r9, r4)
            r8.invalidate()
            goto L6a
        L8b:
            java.lang.String r8 = "Check failed."
            defpackage.w82.r(r8)
            return
        L91:
            if (r9 == 0) goto L94
            goto L6a
        L94:
            if (r3 == 0) goto Laa
            boolean r8 = r0 instanceof defpackage.x62
            if (r8 == 0) goto L9d
            r1 = r0
            x62 r1 = (defpackage.x62) r1
        L9d:
            if (r1 == 0) goto Laa
            boolean r8 = r1.getRemoveClippedSubviews()
            if (r8 != r4) goto Laa
            x62 r0 = (defpackage.x62) r0
            r0.f(r12)
        Laa:
            return
        Lab:
            java.lang.String r8 = "Required value was null."
            defpackage.w82.r(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad2.p(android.graphics.Rect, int, int, java.util.Set):void");
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }

    public final void setAxOrderList(List<String> list) {
        this.q = list;
    }

    public final void setBackfaceVisibility(String str) {
        str.getClass();
        this.v = "visible".equals(str);
        n();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        f00.a0(this, Integer.valueOf(i));
    }

    public final void setBorderRadius(float f) {
        f00.c0(this, ni.h, Float.isNaN(f) ? null : new df1(f, ef1.h));
    }

    public final void setBorderStyle(String str) {
        pi piVar;
        if (str != null) {
            pi.h.getClass();
            piVar = ks1.k(str);
        } else {
            piVar = null;
        }
        f00.d0(this, piVar);
    }

    public final void setClippingRect$ReactAndroid(Rect rect) {
        this.n = rect;
    }

    public void setHitSlopRect(Rect rect) {
        this.o = rect;
    }

    public final void setNativeBackgroundMap$ReactAndroid(ReadableMap readableMap) {
        this.z = readableMap;
    }

    public final void setNativeForegroundMap$ReactAndroid(ReadableMap readableMap) {
        this.A = readableMap;
    }

    public final void setNeedsOffscreenAlphaCompositing(boolean z) {
        this.t = z;
    }

    public void setOnInterceptTouchEventListener(nu1 nu1Var) {
        nu1Var.getClass();
        this.s = nu1Var;
    }

    public final void setOpacityIfPossible(float f) {
        this.u = f;
        n();
    }

    public void setOverflow(String str) {
        this.B = ls1.D(hv1.h, str);
        n20.e0(this, getPointerEvents(), this.B);
        invalidate();
    }

    public void setPointerEvents(ay1 ay1Var) {
        ay1Var.getClass();
        this.p = ay1Var;
        n20.e0(this, ay1Var, this.B);
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (ir0.d.disableSubviewClippingAndroid() || z == this.j) {
            return;
        }
        this.j = z;
        this.w = null;
        if (z) {
            Rect rect = new Rect();
            y62.a(this, rect);
            this.n = rect;
            int childCount = getChildCount();
            this.m = childCount;
            View[] viewArr = new View[Math.max(12, childCount)];
            qi qiVar = new qi();
            qiVar.i = this;
            this.r = qiVar;
            int i = this.m;
            for (int i2 = 0; i2 < i; i2++) {
                View childAt = getChildAt(i2);
                viewArr[i2] = childAt;
                childAt.addOnLayoutChangeListener(this.r);
                childAt.setTag(R.id.view_clipped, Boolean.FALSE);
            }
            this.l = viewArr;
            f(null);
            return;
        }
        View[] viewArr2 = this.l;
        if (viewArr2 == null) {
            w82.r("Required value was null.");
            return;
        }
        if (this.r == null) {
            w82.r("Required value was null.");
            return;
        }
        int i3 = this.m;
        for (int i4 = 0; i4 < i3; i4++) {
            View view = viewArr2[i4];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.r);
            }
        }
        Rect rect2 = this.n;
        if (rect2 == null) {
            w82.r("Required value was null.");
            return;
        }
        getDrawingRect(rect2);
        o(rect2, null);
        this.l = null;
        this.n = null;
        this.m = 0;
        this.r = null;
    }

    public final void setTranslucentBackgroundDrawable(Drawable drawable) {
        f00.g0(this, drawable);
    }

    public final void set_removeClippedSubviews$ReactAndroid(boolean z) {
        this.j = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
