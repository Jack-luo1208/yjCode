package androidx.coordinatorlayout.widget;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import defpackage.ax;
import defpackage.bd3;
import defpackage.bx;
import defpackage.cs2;
import defpackage.cx;
import defpackage.dx;
import defpackage.hl1;
import defpackage.l;
import defpackage.lc3;
import defpackage.my1;
import defpackage.o7;
import defpackage.qr1;
import defpackage.rr1;
import defpackage.tc3;
import defpackage.u32;
import defpackage.u7;
import defpackage.uc;
import defpackage.w82;
import defpackage.wh3;
import defpackage.yw;
import defpackage.zw;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements qr1, rr1 {
    public static final Class[] A;
    public static final ThreadLocal B;
    public static final hl1 C;
    public static final my1 D;
    public static final String z;
    public final ArrayList h;
    public final l i;
    public final ArrayList j;
    public final int[] k;
    public final int[] l;
    public boolean m;
    public boolean n;
    public final int[] o;
    public View p;
    public View q;
    public cx r;
    public boolean s;
    public wh3 t;
    public boolean u;
    public Drawable v;
    public ViewGroup.OnHierarchyChangeListener w;
    public o7 x;
    public final uc y;

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        z = r0 != null ? r0.getName() : null;
        C = new hl1(3);
        A = new Class[]{Context.class, AttributeSet.class};
        B = new ThreadLocal();
        D = new my1(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.h = new ArrayList();
        this.i = new l(8, (byte) 0);
        this.j = new ArrayList();
        this.k = new int[2];
        this.l = new int[2];
        this.y = new uc();
        int[] iArr = u32.a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        tc3.o(this, context, iArr, attributeSet, obtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.o = intArray;
            float f = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i = 0; i < length; i++) {
                this.o[i] = (int) (r10[i] * f);
            }
        }
        this.v = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        y();
        super.setOnHierarchyChangeListener(new ax(this));
        WeakHashMap weakHashMap = tc3.a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect d() {
        Rect rect = (Rect) D.b();
        return rect == null ? new Rect() : rect;
    }

    public static void i(int i, Rect rect, Rect rect2, bx bxVar, int i2, int i3) {
        int i4 = bxVar.c;
        if (i4 == 0) {
            i4 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = bxVar.d;
        if ((i5 & 7) == 0) {
            i5 |= 8388611;
        }
        if ((i5 & WorkletsWebSocket.RSV_BITS) == 0) {
            i5 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & WorkletsWebSocket.RSV_BITS;
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & WorkletsWebSocket.RSV_BITS;
        int width = i8 != 1 ? i8 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i9 != 16 ? i9 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i6 == 1) {
            width -= i2 / 2;
        } else if (i6 != 5) {
            width -= i2;
        }
        if (i7 == 16) {
            height -= i3 / 2;
        } else if (i7 != 80) {
            height -= i3;
        }
        rect2.set(width, height, i2 + width, i3 + height);
    }

    public static bx n(View view) {
        bx bxVar = (bx) view.getLayoutParams();
        if (!bxVar.b) {
            if (view instanceof u7) {
                yw behavior = ((u7) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                bxVar.b(behavior);
                bxVar.b = true;
                return bxVar;
            }
            zw zwVar = null;
            for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                zwVar = (zw) cls.getAnnotation(zw.class);
                if (zwVar != null) {
                    break;
                }
            }
            if (zwVar != null) {
                try {
                    bxVar.b((yw) zwVar.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e) {
                    Log.e("CoordinatorLayout", "Default behavior class " + zwVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                }
            }
            bxVar.b = true;
        }
        return bxVar;
    }

    public static void w(View view, int i) {
        bx bxVar = (bx) view.getLayoutParams();
        int i2 = bxVar.i;
        if (i2 != i) {
            WeakHashMap weakHashMap = tc3.a;
            view.offsetLeftAndRight(i - i2);
            bxVar.i = i;
        }
    }

    public static void x(View view, int i) {
        bx bxVar = (bx) view.getLayoutParams();
        int i2 = bxVar.j;
        if (i2 != i) {
            WeakHashMap weakHashMap = tc3.a;
            view.offsetTopAndBottom(i - i2);
            bxVar.j = i;
        }
    }

    @Override // defpackage.qr1
    public final void a(View view, View view2, int i, int i2) {
        uc ucVar = this.y;
        if (i2 == 1) {
            ucVar.b = i;
        } else {
            ucVar.a = i;
        }
        this.q = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ((bx) getChildAt(i3).getLayoutParams()).getClass();
        }
    }

    @Override // defpackage.qr1
    public final void b(View view, int i) {
        uc ucVar = this.y;
        if (i == 1) {
            ucVar.b = 0;
        } else {
            ucVar.a = 0;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            bx bxVar = (bx) childAt.getLayoutParams();
            if (bxVar.a(i)) {
                yw ywVar = bxVar.a;
                if (ywVar != null) {
                    ywVar.u(this, childAt, view, i);
                }
                if (i == 0) {
                    bxVar.m = false;
                } else if (i == 1) {
                    bxVar.n = false;
                }
                bxVar.o = false;
            }
        }
        this.q = null;
    }

    @Override // defpackage.qr1
    public final void c(View view, int i, int i2, int[] iArr, int i3) {
        yw ywVar;
        int childCount = getChildCount();
        boolean z2 = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                bx bxVar = (bx) childAt.getLayoutParams();
                if (bxVar.a(i3) && (ywVar = bxVar.a) != null) {
                    int[] iArr2 = this.k;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    ywVar.o(this, childAt, view, i, i2, iArr2, i3);
                    i4 = i > 0 ? Math.max(i4, iArr2[0]) : Math.min(i4, iArr2[0]);
                    i5 = i2 > 0 ? Math.max(i5, iArr2[1]) : Math.min(i5, iArr2[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
        if (z2) {
            p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof bx) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yw ywVar = ((bx) view.getLayoutParams()).a;
        if (ywVar != null) {
            ywVar.getClass();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.v;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public final void e(bx bxVar, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) bxVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) bxVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) bxVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) bxVar).bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    public final void f(View view, Rect rect, boolean z2) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z2) {
            h(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final List g(View view) {
        cs2 cs2Var = (cs2) this.i.k;
        int i = cs2Var.j;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = (ArrayList) cs2Var.i(i2);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cs2Var.f(i2));
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new bx(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new bx(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof bx ? new bx((bx) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new bx((ViewGroup.MarginLayoutParams) layoutParams) : new bx(layoutParams);
    }

    public final List<View> getDependencySortedChildren() {
        u();
        return Collections.unmodifiableList(this.h);
    }

    public final wh3 getLastWindowInsets() {
        return this.t;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        uc ucVar = this.y;
        return ucVar.b | ucVar.a;
    }

    public Drawable getStatusBarBackground() {
        return this.v;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(View view, Rect rect) {
        ThreadLocal threadLocal = bd3.a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = bd3.a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        bd3.a(this, view, matrix);
        ThreadLocal threadLocal3 = bd3.b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    @Override // defpackage.rr1
    public final void j(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        yw ywVar;
        int childCount = getChildCount();
        int i6 = 0;
        int i7 = 0;
        boolean z2 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                bx bxVar = (bx) childAt.getLayoutParams();
                if (bxVar.a(i5) && (ywVar = bxVar.a) != null) {
                    int[] iArr2 = this.k;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    ywVar.p(this, childAt, i2, i3, i4, iArr2);
                    i6 = i3 > 0 ? Math.max(i6, iArr2[0]) : Math.min(i6, iArr2[0]);
                    i7 = i4 > 0 ? Math.max(i7, iArr2[1]) : Math.min(i7, iArr2[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i6;
        iArr[1] = iArr[1] + i7;
        if (z2) {
            p(1);
        }
    }

    public final int k(int i) {
        int[] iArr = this.o;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        }
        if (i >= 0 && i < iArr.length) {
            return iArr[i];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
        return 0;
    }

    @Override // defpackage.qr1
    public final void l(View view, int i, int i2, int i3, int i4, int i5) {
        j(view, i, i2, i3, i4, 0, this.l);
    }

    @Override // defpackage.qr1
    public final boolean m(View view, View view2, int i, int i2) {
        CoordinatorLayout coordinatorLayout;
        View view3;
        int i3;
        int i4;
        int childCount = getChildCount();
        int i5 = 0;
        boolean z2 = false;
        while (i5 < childCount) {
            View childAt = this.getChildAt(i5);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view3 = view;
                i3 = i;
                i4 = i2;
            } else {
                bx bxVar = (bx) childAt.getLayoutParams();
                yw ywVar = bxVar.a;
                if (ywVar != null) {
                    coordinatorLayout = this;
                    view3 = view;
                    i3 = i;
                    i4 = i2;
                    boolean t = ywVar.t(coordinatorLayout, childAt, view3, i3, i4);
                    z2 |= t;
                    if (i4 == 0) {
                        bxVar.m = t;
                    } else if (i4 == 1) {
                        bxVar.n = t;
                    }
                } else {
                    coordinatorLayout = this;
                    view3 = view;
                    i3 = i;
                    i4 = i2;
                    if (i4 == 0) {
                        bxVar.m = false;
                    } else if (i4 == 1) {
                        bxVar.n = false;
                    }
                }
            }
            i5++;
            this = coordinatorLayout;
            view = view3;
            i = i3;
            i2 = i4;
        }
        return z2;
    }

    public final boolean o(View view, int i, int i2) {
        my1 my1Var = D;
        Rect d = d();
        h(view, d);
        try {
            return d.contains(i, i2);
        } finally {
            d.setEmpty();
            my1Var.a(d);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
        if (this.s) {
            if (this.r == null) {
                this.r = new cx(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.r);
        }
        if (this.t == null) {
            WeakHashMap weakHashMap = tc3.a;
            if (getFitsSystemWindows()) {
                requestApplyInsets();
            }
        }
        this.n = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v();
        if (this.s && this.r != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.r);
        }
        View view = this.q;
        if (view != null) {
            b(view, 0);
        }
        this.n = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.u || this.v == null) {
            return;
        }
        wh3 wh3Var = this.t;
        int d = wh3Var != null ? wh3Var.d() : 0;
        if (d > 0) {
            this.v.setBounds(0, 0, getWidth(), d);
            this.v.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v();
        }
        boolean t = t(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return t;
        }
        this.p = null;
        v();
        return t;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        yw ywVar;
        WeakHashMap weakHashMap = tc3.a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = (View) arrayList.get(i5);
            if (view.getVisibility() != 8 && ((ywVar = ((bx) view.getLayoutParams()).a) == null || !ywVar.l(this, view, layoutDirection))) {
                q(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0189  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r27, int r28) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z2) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                bx bxVar = (bx) childAt.getLayoutParams();
                if (bxVar.a(0)) {
                    yw ywVar = bxVar.a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        yw ywVar;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                bx bxVar = (bx) childAt.getLayoutParams();
                if (bxVar.a(0) && (ywVar = bxVar.a) != null) {
                    z2 |= ywVar.n(view);
                }
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        c(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        l(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        a(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof dx)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        dx dxVar = (dx) parcelable;
        super.onRestoreInstanceState(dxVar.h);
        SparseArray sparseArray = dxVar.j;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            yw ywVar = n(childAt).a;
            if (id != -1 && ywVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                ywVar.r(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable s;
        dx dxVar = new dx(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            yw ywVar = ((bx) childAt.getLayoutParams()).a;
            if (id != -1 && ywVar != null && (s = ywVar.s(childAt)) != null) {
                sparseArray.append(id, s);
            }
        }
        dxVar.j = sparseArray;
        return dxVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return m(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean t;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.p;
        boolean z2 = false;
        if (view != null) {
            yw ywVar = ((bx) view.getLayoutParams()).a;
            t = ywVar != null ? ywVar.v(this, this.p, motionEvent) : false;
        } else {
            t = t(motionEvent, 1);
            if (actionMasked != 0 && t) {
                z2 = true;
            }
        }
        if (this.p == null || actionMasked == 3) {
            t |= super.onTouchEvent(motionEvent);
        } else if (z2) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.onTouchEvent(obtain);
            obtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return t;
        }
        this.p = null;
        v();
        return t;
    }

    public final void p(int i) {
        int i2;
        Rect rect;
        int i3;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        boolean z4;
        int width;
        int i4;
        int i5;
        int i6;
        int height;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList2;
        bx bxVar;
        int i10;
        int i11;
        Rect rect2;
        int i12;
        View view;
        yw ywVar;
        WeakHashMap weakHashMap = tc3.a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList3 = this.h;
        int size = arrayList3.size();
        Rect d = d();
        Rect d2 = d();
        Rect d3 = d();
        int i13 = 0;
        while (true) {
            my1 my1Var = D;
            if (i13 >= size) {
                Rect rect3 = d3;
                d.setEmpty();
                my1Var.a(d);
                d2.setEmpty();
                my1Var.a(d2);
                rect3.setEmpty();
                my1Var.a(rect3);
                return;
            }
            View view2 = (View) arrayList3.get(i13);
            bx bxVar2 = (bx) view2.getLayoutParams();
            if (i != 0 || view2.getVisibility() != 8) {
                int i14 = 0;
                while (i14 < i13) {
                    if (bxVar2.l == ((View) arrayList3.get(i14))) {
                        bx bxVar3 = (bx) view2.getLayoutParams();
                        if (bxVar3.k != null) {
                            Rect d4 = d();
                            Rect d5 = d();
                            bx bxVar4 = bxVar2;
                            Rect d6 = d();
                            h(bxVar3.k, d4);
                            f(view2, d5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            View view3 = view2;
                            int measuredHeight = view3.getMeasuredHeight();
                            arrayList2 = arrayList3;
                            bxVar = bxVar4;
                            i10 = i14;
                            layoutDirection = layoutDirection;
                            i12 = i13;
                            view = view3;
                            i(layoutDirection, d4, d6, bxVar3, measuredWidth, measuredHeight);
                            i11 = size;
                            rect2 = d3;
                            boolean z5 = (d6.left == d5.left && d6.top == d5.top) ? false : true;
                            e(bxVar3, d6, measuredWidth, measuredHeight);
                            int i15 = d6.left - d5.left;
                            int i16 = d6.top - d5.top;
                            if (i15 != 0) {
                                WeakHashMap weakHashMap2 = tc3.a;
                                view.offsetLeftAndRight(i15);
                            }
                            if (i16 != 0) {
                                WeakHashMap weakHashMap3 = tc3.a;
                                view.offsetTopAndBottom(i16);
                            }
                            if (z5 && (ywVar = bxVar3.a) != null) {
                                ywVar.h(this, view, bxVar3.k);
                            }
                            d4.setEmpty();
                            my1Var.a(d4);
                            d5.setEmpty();
                            my1Var.a(d5);
                            d6.setEmpty();
                            my1Var.a(d6);
                            i14 = i10 + 1;
                            bxVar2 = bxVar;
                            view2 = view;
                            arrayList3 = arrayList2;
                            size = i11;
                            i13 = i12;
                            d3 = rect2;
                        }
                    }
                    arrayList2 = arrayList3;
                    bxVar = bxVar2;
                    i10 = i14;
                    i11 = size;
                    rect2 = d3;
                    i12 = i13;
                    view = view2;
                    i14 = i10 + 1;
                    bxVar2 = bxVar;
                    view2 = view;
                    arrayList3 = arrayList2;
                    size = i11;
                    i13 = i12;
                    d3 = rect2;
                }
                ArrayList arrayList4 = arrayList3;
                bx bxVar5 = bxVar2;
                int i17 = size;
                Rect rect4 = d3;
                i2 = i13;
                View view4 = view2;
                f(view4, d2, true);
                if (bxVar5.g != 0 && !d2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(bxVar5.g, layoutDirection);
                    int i18 = absoluteGravity & WorkletsWebSocket.RSV_BITS;
                    if (i18 == 48) {
                        d.top = Math.max(d.top, d2.bottom);
                    } else if (i18 == 80) {
                        d.bottom = Math.max(d.bottom, getHeight() - d2.top);
                    }
                    int i19 = absoluteGravity & 7;
                    if (i19 == 3) {
                        d.left = Math.max(d.left, d2.right);
                    } else if (i19 == 5) {
                        d.right = Math.max(d.right, getWidth() - d2.left);
                    }
                }
                if (bxVar5.h != 0 && view4.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = tc3.a;
                    if (view4.isLaidOut() && view4.getWidth() > 0 && view4.getHeight() > 0) {
                        bx bxVar6 = (bx) view4.getLayoutParams();
                        yw ywVar2 = bxVar6.a;
                        Rect d7 = d();
                        Rect d8 = d();
                        d8.set(view4.getLeft(), view4.getTop(), view4.getRight(), view4.getBottom());
                        if (ywVar2 == null || !ywVar2.e(view4)) {
                            d7.set(d8);
                        } else if (!d8.contains(d7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + d7.toShortString() + " | Bounds:" + d8.toShortString());
                        }
                        d8.setEmpty();
                        my1Var.a(d8);
                        if (d7.isEmpty()) {
                            d7.setEmpty();
                            my1Var.a(d7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(bxVar6.h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i8 = (d7.top - ((ViewGroup.MarginLayoutParams) bxVar6).topMargin) - bxVar6.j) >= (i9 = d.top)) {
                                z3 = false;
                            } else {
                                x(view4, i9 - i8);
                                z3 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - d7.bottom) - ((ViewGroup.MarginLayoutParams) bxVar6).bottomMargin) + bxVar6.j) < (i7 = d.bottom)) {
                                x(view4, height - i7);
                                z3 = true;
                            }
                            if (!z3) {
                                x(view4, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i5 = (d7.left - ((ViewGroup.MarginLayoutParams) bxVar6).leftMargin) - bxVar6.i) >= (i6 = d.left)) {
                                z4 = false;
                            } else {
                                w(view4, i6 - i5);
                                z4 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - d7.right) - ((ViewGroup.MarginLayoutParams) bxVar6).rightMargin) + bxVar6.i) < (i4 = d.right)) {
                                w(view4, width - i4);
                                z4 = true;
                            }
                            if (!z4) {
                                w(view4, 0);
                            }
                            d7.setEmpty();
                            my1Var.a(d7);
                        }
                    }
                }
                if (i != 2) {
                    rect = rect4;
                    rect.set(((bx) view4.getLayoutParams()).p);
                    if (rect.equals(d2)) {
                        arrayList = arrayList4;
                        i3 = i17;
                    } else {
                        ((bx) view4.getLayoutParams()).p.set(d2);
                    }
                } else {
                    rect = rect4;
                }
                int i20 = i2 + 1;
                i3 = i17;
                while (true) {
                    arrayList = arrayList4;
                    if (i20 >= i3) {
                        break;
                    }
                    View view5 = (View) arrayList.get(i20);
                    bx bxVar7 = (bx) view5.getLayoutParams();
                    yw ywVar3 = bxVar7.a;
                    if (ywVar3 != null && ywVar3.f(view5, view4)) {
                        if (i == 0 && bxVar7.o) {
                            bxVar7.o = false;
                        } else {
                            if (i != 2) {
                                z2 = ywVar3.h(this, view5, view4);
                            } else {
                                ywVar3.i(this, view4);
                                z2 = true;
                            }
                            if (i == 1) {
                                bxVar7.o = z2;
                            }
                        }
                    }
                    i20++;
                    arrayList4 = arrayList;
                }
            } else {
                arrayList = arrayList3;
                i3 = size;
                rect = d3;
                i2 = i13;
            }
            i13 = i2 + 1;
            d3 = rect;
            size = i3;
            arrayList3 = arrayList;
        }
    }

    public final void q(View view, int i) {
        Rect d;
        Rect d2;
        bx bxVar = (bx) view.getLayoutParams();
        View view2 = bxVar.k;
        if (view2 == null && bxVar.f != -1) {
            w82.r("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
            return;
        }
        my1 my1Var = D;
        if (view2 != null) {
            d = d();
            d2 = d();
            try {
                h(view2, d);
                bx bxVar2 = (bx) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                i(i, d, d2, bxVar2, measuredWidth, measuredHeight);
                e(bxVar2, d2, measuredWidth, measuredHeight);
                view.layout(d2.left, d2.top, d2.right, d2.bottom);
                return;
            } finally {
                d.setEmpty();
                my1Var.a(d);
                d2.setEmpty();
                my1Var.a(d2);
            }
        }
        int i2 = bxVar.e;
        if (i2 < 0) {
            bx bxVar3 = (bx) view.getLayoutParams();
            d = d();
            d.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) bxVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) bxVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) bxVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) bxVar3).bottomMargin);
            if (this.t != null) {
                WeakHashMap weakHashMap = tc3.a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    d.left = this.t.b() + d.left;
                    d.top = this.t.d() + d.top;
                    d.right -= this.t.c();
                    d.bottom -= this.t.a();
                }
            }
            d2 = d();
            int i3 = bxVar3.c;
            if ((i3 & 7) == 0) {
                i3 |= 8388611;
            }
            if ((i3 & WorkletsWebSocket.RSV_BITS) == 0) {
                i3 |= 48;
            }
            Gravity.apply(i3, view.getMeasuredWidth(), view.getMeasuredHeight(), d, d2, i);
            view.layout(d2.left, d2.top, d2.right, d2.bottom);
            return;
        }
        bx bxVar4 = (bx) view.getLayoutParams();
        int i4 = bxVar4.c;
        if (i4 == 0) {
            i4 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = absoluteGravity & 7;
        int i6 = absoluteGravity & WorkletsWebSocket.RSV_BITS;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i == 1) {
            i2 = width - i2;
        }
        int k = k(i2) - measuredWidth2;
        if (i5 == 1) {
            k += measuredWidth2 / 2;
        } else if (i5 == 5) {
            k += measuredWidth2;
        }
        int i7 = i6 != 16 ? i6 != 80 ? 0 : measuredHeight2 : measuredHeight2 / 2;
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) bxVar4).leftMargin, Math.min(k, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) bxVar4).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) bxVar4).topMargin, Math.min(i7, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) bxVar4).bottomMargin));
        view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
    }

    public final void r(int i, int i2, int i3, View view) {
        measureChildWithMargins(view, i, i2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        yw ywVar = ((bx) view.getLayoutParams()).a;
        if (ywVar == null || !ywVar.q(this, view, rect, z2)) {
            return super.requestChildRectangleOnScreen(view, rect, z2);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        super.requestDisallowInterceptTouchEvent(z2);
        if (!z2 || this.m) {
            return;
        }
        if (this.p == null) {
            int childCount = getChildCount();
            MotionEvent motionEvent = null;
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                yw ywVar = ((bx) childAt.getLayoutParams()).a;
                if (ywVar != null) {
                    if (motionEvent == null) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        motionEvent = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    ywVar.k(this, childAt, motionEvent);
                }
            }
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        }
        v();
        this.m = true;
    }

    public final boolean s(yw ywVar, View view, MotionEvent motionEvent, int i) {
        if (i == 0) {
            return ywVar.k(this, view, motionEvent);
        }
        if (i == 1) {
            return ywVar.v(this, view, motionEvent);
        }
        w82.a();
        return false;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z2) {
        super.setFitsSystemWindows(z2);
        y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.w = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.v;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.v = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.v.setState(getDrawableState());
                }
                Drawable drawable3 = this.v;
                WeakHashMap weakHashMap = tc3.a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.v.setVisible(getVisibility() == 0, false);
                this.v.setCallback(this);
            }
            WeakHashMap weakHashMap2 = tc3.a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? getContext().getDrawable(i) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z2 = i == 0;
        Drawable drawable = this.v;
        if (drawable == null || drawable.isVisible() == z2) {
            return;
        }
        this.v.setVisible(z2, false);
    }

    public final boolean t(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.j;
        arrayList.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i2 = childCount - 1; i2 >= 0; i2--) {
            arrayList.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i2) : i2));
        }
        hl1 hl1Var = C;
        if (hl1Var != null) {
            Collections.sort(arrayList, hl1Var);
        }
        int size = arrayList.size();
        MotionEvent motionEvent2 = null;
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) arrayList.get(i3);
            yw ywVar = ((bx) view.getLayoutParams()).a;
            if (z2 && actionMasked != 0) {
                if (ywVar != null) {
                    if (motionEvent2 == null) {
                        motionEvent2 = MotionEvent.obtain(motionEvent);
                        motionEvent2.setAction(3);
                    }
                    s(ywVar, view, motionEvent2, i);
                }
            } else if (!z2 && ywVar != null && (z2 = s(ywVar, view, motionEvent, i))) {
                this.p = view;
                if (actionMasked != 3 && actionMasked != 1) {
                    for (int i4 = 0; i4 < i3; i4++) {
                        View view2 = (View) arrayList.get(i4);
                        yw ywVar2 = ((bx) view2.getLayoutParams()).a;
                        if (ywVar2 != null) {
                            if (motionEvent2 == null) {
                                motionEvent2 = MotionEvent.obtain(motionEvent);
                                motionEvent2.setAction(3);
                            }
                            s(ywVar2, view2, motionEvent2, i);
                        }
                    }
                }
            }
        }
        arrayList.clear();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00f5, code lost:
    
        if ((android.view.Gravity.getAbsoluteGravity(r8.h, r12) & r13) == r13) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u() {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.u():void");
    }

    public final void v() {
        View view = this.p;
        if (view != null) {
            yw ywVar = ((bx) view.getLayoutParams()).a;
            if (ywVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                ywVar.v(this, this.p, obtain);
                obtain.recycle();
            }
            this.p = null;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((bx) getChildAt(i).getLayoutParams()).getClass();
        }
        this.m = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.v;
    }

    public final void y() {
        WeakHashMap weakHashMap = tc3.a;
        if (!getFitsSystemWindows()) {
            lc3.c(this, null);
            return;
        }
        if (this.x == null) {
            this.x = new o7(5, this);
        }
        lc3.c(this, this.x);
        setSystemUiVisibility(1280);
    }
}
