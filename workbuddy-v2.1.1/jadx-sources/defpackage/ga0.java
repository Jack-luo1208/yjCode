package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ga0 extends ViewGroup {
    public static final int[] J = {R.attr.colorPrimaryDark};
    public static final int[] K = {R.attr.layout_gravity};
    public static final boolean L;
    public float A;
    public float B;
    public Drawable C;
    public WindowInsets D;
    public boolean E;
    public final ArrayList F;
    public Rect G;
    public Matrix H;
    public final tw2 I;
    public float h;
    public final int i;
    public int j;
    public float k;
    public final Paint l;
    public final xc3 m;
    public final xc3 n;
    public final fa0 o;
    public final fa0 p;
    public int q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public int v;
    public int w;
    public boolean x;
    public ca0 y;
    public ArrayList z;

    static {
        L = Build.VERSION.SDK_INT >= 29;
    }

    public ga0(v23 v23Var) {
        super(v23Var, null, ai.workbuddy.mobile.R.attr.drawerLayoutStyle);
        new ba0(0);
        this.j = -1728053248;
        this.l = new Paint();
        this.s = true;
        this.t = 3;
        this.u = 3;
        this.v = 3;
        this.w = 3;
        this.I = new tw2(28, this);
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.i = (int) ((64.0f * f) + 0.5f);
        float f2 = f * 400.0f;
        fa0 fa0Var = new fa0(this, 3);
        this.o = fa0Var;
        fa0 fa0Var2 = new fa0(this, 5);
        this.p = fa0Var2;
        xc3 xc3Var = new xc3(getContext(), this, fa0Var);
        xc3Var.b = (int) (xc3Var.b * 1.0f);
        this.m = xc3Var;
        xc3Var.q = 1;
        xc3Var.n = f2;
        fa0Var.l = xc3Var;
        xc3 xc3Var2 = new xc3(getContext(), this, fa0Var2);
        xc3Var2.b = (int) (1.0f * xc3Var2.b);
        this.n = xc3Var2;
        xc3Var2.q = 2;
        xc3Var2.n = f2;
        fa0Var2.l = xc3Var2;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = tc3.a;
        setImportantForAccessibility(1);
        tc3.p(this, new bb2(this));
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new aa0());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = v23Var.obtainStyledAttributes(J);
            try {
                this.C = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = v23Var.obtainStyledAttributes(null, w32.a, ai.workbuddy.mobile.R.attr.drawerLayoutStyle, 0);
        try {
            if (obtainStyledAttributes2.hasValue(0)) {
                this.h = obtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.h = getResources().getDimension(ai.workbuddy.mobile.R.dimen.def_drawer_elevation);
            }
            obtainStyledAttributes2.recycle();
            this.F = new ArrayList();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public static String h(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    public static boolean i(View view) {
        return ((da0) view.getLayoutParams()).a == 0;
    }

    public static boolean j(View view) {
        if (k(view)) {
            return (((da0) view.getLayoutParams()).d & 1) == 1;
        }
        wc3.a(view, " is not a drawer", "View ");
        return false;
    }

    public static boolean k(View view) {
        int i = ((da0) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = tc3.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final boolean a(View view, int i) {
        return (g(view) & i) == i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ArrayList arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i3 = 0;
        boolean z = false;
        while (true) {
            arrayList2 = this.F;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (!k(childAt)) {
                arrayList2.add(childAt);
            } else if (j(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
            i3++;
        }
        if (!z) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) arrayList2.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        View view2;
        super.addView(view, i, layoutParams);
        int childCount = getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                view2 = null;
                break;
            }
            view2 = getChildAt(i2);
            if ((((da0) view2.getLayoutParams()).d & 1) == 1) {
                break;
            } else {
                i2++;
            }
        }
        if (view2 != null || k(view)) {
            WeakHashMap weakHashMap = tc3.a;
            view.setImportantForAccessibility(4);
        } else {
            WeakHashMap weakHashMap2 = tc3.a;
            view.setImportantForAccessibility(1);
        }
    }

    public final void b(View view) {
        if (!k(view)) {
            wc3.a(view, " is not a sliding drawer", "View ");
            return;
        }
        da0 da0Var = (da0) view.getLayoutParams();
        if (this.s) {
            da0Var.b = 0.0f;
            da0Var.d = 0;
        } else {
            da0Var.d |= 4;
            if (a(view, 3)) {
                this.m.s(view, -view.getWidth(), view.getTop());
            } else {
                this.n.s(view, getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void c(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            da0 da0Var = (da0) childAt.getLayoutParams();
            if (k(childAt) && (!z || da0Var.c)) {
                z2 |= a(childAt, 3) ? this.m.s(childAt, -childAt.getWidth(), childAt.getTop()) : this.n.s(childAt, getWidth(), childAt.getTop());
                da0Var.c = false;
            }
        }
        fa0 fa0Var = this.o;
        fa0Var.n.removeCallbacks(fa0Var.m);
        fa0 fa0Var2 = this.p;
        fa0Var2.n.removeCallbacks(fa0Var2.m);
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof da0) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f = Math.max(f, ((da0) getChildAt(i).getLayoutParams()).b);
        }
        this.k = f;
        boolean g = this.m.g();
        boolean g2 = this.n.g();
        if (g || g2) {
            WeakHashMap weakHashMap = tc3.a;
            postInvalidateOnAnimation();
        }
    }

    public final View d(int i) {
        WeakHashMap weakHashMap = tc3.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((g(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean dispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.k <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (this.G == null) {
                this.G = new Rect();
            }
            childAt.getHitRect(this.G);
            if (this.G.contains((int) x, (int) y) && !i(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    dispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.H == null) {
                            this.H = new Matrix();
                        }
                        matrix.invert(this.H);
                        obtain.transform(this.H);
                    }
                    dispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(obtain);
                    obtain.recycle();
                }
                if (dispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Drawable background;
        int height = getHeight();
        boolean i = i(view);
        int width = getWidth();
        int save = canvas.save();
        int i2 = 0;
        if (i) {
            int childCount = getChildCount();
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && k(childAt) && childAt.getHeight() >= height) {
                    if (a(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i3) {
                            i3 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i3, 0, width, getHeight());
            i2 = i3;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f = this.k;
        if (f > 0.0f && i) {
            int i5 = this.j;
            Paint paint = this.l;
            paint.setColor((((int) ((((-16777216) & i5) >>> 24) * f)) << 24) | (i5 & 16777215));
            canvas.drawRect(i2, 0.0f, width, getHeight(), paint);
        }
        return drawChild;
    }

    public final View e() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (k(childAt)) {
                if (!k(childAt)) {
                    wc3.a(childAt, " is not a drawer", "View ");
                    return null;
                }
                if (((da0) childAt.getLayoutParams()).b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public final int f(View view) {
        if (!k(view)) {
            wc3.a(view, " is not a drawer", "View ");
            return 0;
        }
        int i = ((da0) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = tc3.a;
        int layoutDirection = getLayoutDirection();
        if (i == 3) {
            int i2 = this.t;
            if (i2 != 3) {
                return i2;
            }
            int i3 = layoutDirection == 0 ? this.v : this.w;
            if (i3 != 3) {
                return i3;
            }
        } else if (i == 5) {
            int i4 = this.u;
            if (i4 != 3) {
                return i4;
            }
            int i5 = layoutDirection == 0 ? this.w : this.v;
            if (i5 != 3) {
                return i5;
            }
        } else if (i == 8388611) {
            int i6 = this.v;
            if (i6 != 3) {
                return i6;
            }
            int i7 = layoutDirection == 0 ? this.t : this.u;
            if (i7 != 3) {
                return i7;
            }
        } else if (i == 8388613) {
            int i8 = this.w;
            if (i8 != 3) {
                return i8;
            }
            int i9 = layoutDirection == 0 ? this.u : this.t;
            if (i9 != 3) {
                return i9;
            }
        }
        return 0;
    }

    public final int g(View view) {
        int i = ((da0) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = tc3.a;
        return Gravity.getAbsoluteGravity(i, getLayoutDirection());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        da0 da0Var = new da0(-1, -1);
        da0Var.a = 0;
        return da0Var;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        da0 da0Var = new da0(context, attributeSet);
        da0Var.a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, K);
        da0Var.a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        return da0Var;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof da0) {
            da0 da0Var = (da0) layoutParams;
            da0 da0Var2 = new da0(da0Var);
            da0Var2.a = 0;
            da0Var2.a = da0Var.a;
            return da0Var2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            da0 da0Var3 = new da0((ViewGroup.MarginLayoutParams) layoutParams);
            da0Var3.a = 0;
            return da0Var3;
        }
        da0 da0Var4 = new da0(layoutParams);
        da0Var4.a = 0;
        return da0Var4;
    }

    public float getDrawerElevation() {
        return this.h;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.C;
    }

    public final void l(View view) {
        if (!k(view)) {
            wc3.a(view, " is not a sliding drawer", "View ");
            return;
        }
        da0 da0Var = (da0) view.getLayoutParams();
        if (this.s) {
            da0Var.b = 1.0f;
            da0Var.d = 1;
            p(view, true);
            o(view);
        } else {
            da0Var.d |= 2;
            if (a(view, 3)) {
                this.m.s(view, 0, view.getTop());
            } else {
                this.n.s(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void m(int i, int i2) {
        View d;
        WeakHashMap weakHashMap = tc3.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        if (i2 == 3) {
            this.t = i;
        } else if (i2 == 5) {
            this.u = i;
        } else if (i2 == 8388611) {
            this.v = i;
        } else if (i2 == 8388613) {
            this.w = i;
        }
        if (i != 0) {
            (absoluteGravity == 3 ? this.m : this.n).a();
        }
        if (i != 1) {
            if (i == 2 && (d = d(absoluteGravity)) != null) {
                l(d);
                return;
            }
            return;
        }
        View d2 = d(absoluteGravity);
        if (d2 != null) {
            b(d2);
        }
    }

    public final void n(View view, float f) {
        da0 da0Var = (da0) view.getLayoutParams();
        if (f == da0Var.b) {
            return;
        }
        da0Var.b = f;
        ArrayList arrayList = this.z;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                l72 l72Var = (l72) ((ca0) this.z.get(size));
                l72Var.getClass();
                EventDispatcher eventDispatcher = l72Var.b;
                ga0 ga0Var = l72Var.a;
                eventDispatcher.a(new ha0(a21.D(ga0Var), ga0Var.getId(), f));
            }
        }
    }

    public final void o(View view) {
        u1 u1Var = u1.m;
        tc3.m(view, u1Var.a());
        tc3.j(view, 0);
        if (!j(view) || f(view) == 2) {
            return;
        }
        tc3.n(view, u1Var, null, this.I);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.s = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.E || this.C == null) {
            return;
        }
        WindowInsets windowInsets = this.D;
        int systemWindowInsetTop = windowInsets != null ? windowInsets.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.C.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.C.draw(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r0 != 3) goto L19;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            int r0 = r9.getActionMasked()
            xc3 r1 = r8.m
            boolean r2 = r1.r(r9)
            xc3 r3 = r8.n
            boolean r3 = r3.r(r9)
            r2 = r2 | r3
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L65
            if (r0 == r3) goto L5e
            r9 = 2
            if (r0 == r9) goto L1e
            r9 = 3
            if (r0 == r9) goto L5e
            goto L63
        L1e:
            float[] r9 = r1.d
            int r9 = r9.length
            r0 = r4
        L22:
            if (r0 >= r9) goto L63
            int r5 = r1.k
            int r6 = r3 << r0
            r5 = r5 & r6
            if (r5 == 0) goto L5b
            float[] r5 = r1.f
            r5 = r5[r0]
            float[] r6 = r1.d
            r6 = r6[r0]
            float r5 = r5 - r6
            float[] r6 = r1.g
            r6 = r6[r0]
            float[] r7 = r1.e
            r7 = r7[r0]
            float r6 = r6 - r7
            float r5 = r5 * r5
            float r6 = r6 * r6
            float r6 = r6 + r5
            int r5 = r1.b
            int r5 = r5 * r5
            float r5 = (float) r5
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L5b
            fa0 r9 = r8.o
            ga0 r0 = r9.n
            a5 r9 = r9.m
            r0.removeCallbacks(r9)
            fa0 r9 = r8.p
            ga0 r0 = r9.n
            a5 r9 = r9.m
            r0.removeCallbacks(r9)
            goto L63
        L5b:
            int r0 = r0 + 1
            goto L22
        L5e:
            r8.c(r3)
            r8.x = r4
        L63:
            r9 = r4
            goto L8b
        L65:
            float r0 = r9.getX()
            float r9 = r9.getY()
            r8.A = r0
            r8.B = r9
            float r5 = r8.k
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L88
            int r0 = (int) r0
            int r9 = (int) r9
            android.view.View r9 = r1.h(r0, r9)
            if (r9 == 0) goto L88
            boolean r9 = i(r9)
            if (r9 == 0) goto L88
            r9 = r3
            goto L89
        L88:
            r9 = r4
        L89:
            r8.x = r4
        L8b:
            if (r2 != 0) goto Lae
            if (r9 != 0) goto Lae
            int r9 = r8.getChildCount()
            r0 = r4
        L94:
            if (r0 >= r9) goto La8
            android.view.View r1 = r8.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            da0 r1 = (defpackage.da0) r1
            boolean r1 = r1.c
            if (r1 == 0) goto La5
            goto Lae
        La5:
            int r0 = r0 + 1
            goto L94
        La8:
            boolean r8 = r8.x
            if (r8 == 0) goto Lad
            goto Lae
        Lad:
            return r4
        Lae:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga0.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || e() == null) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View e = e();
        if (e != null && f(e) == 0) {
            c(false);
        }
        return e != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        float f;
        int i5;
        boolean z2 = true;
        this.r = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                da0 da0Var = (da0) childAt.getLayoutParams();
                if (i(childAt)) {
                    int i8 = ((ViewGroup.MarginLayoutParams) da0Var).leftMargin;
                    childAt.layout(i8, ((ViewGroup.MarginLayoutParams) da0Var).topMargin, childAt.getMeasuredWidth() + i8, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) da0Var).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (da0Var.b * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i6 - r11) / f3;
                        i5 = i6 - ((int) (da0Var.b * f3));
                    }
                    boolean z3 = f != da0Var.b ? z2 : false;
                    int i9 = da0Var.a & WorkletsWebSocket.RSV_BITS;
                    if (i9 == 16) {
                        int i10 = i4 - i2;
                        int i11 = (i10 - measuredHeight) / 2;
                        int i12 = ((ViewGroup.MarginLayoutParams) da0Var).topMargin;
                        if (i11 < i12) {
                            i11 = i12;
                        } else {
                            int i13 = i11 + measuredHeight;
                            int i14 = i10 - ((ViewGroup.MarginLayoutParams) da0Var).bottomMargin;
                            if (i13 > i14) {
                                i11 = i14 - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i11, measuredWidth + i5, measuredHeight + i11);
                    } else if (i9 != 80) {
                        int i15 = ((ViewGroup.MarginLayoutParams) da0Var).topMargin;
                        childAt.layout(i5, i15, measuredWidth + i5, measuredHeight + i15);
                    } else {
                        int i16 = i4 - i2;
                        childAt.layout(i5, (i16 - ((ViewGroup.MarginLayoutParams) da0Var).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i16 - ((ViewGroup.MarginLayoutParams) da0Var).bottomMargin);
                    }
                    if (z3) {
                        n(childAt, f);
                    }
                    int i17 = da0Var.b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i17) {
                        childAt.setVisibility(i17);
                    }
                }
            }
            i7++;
            z2 = true;
        }
        if (L && (rootWindowInsets = getRootWindowInsets()) != null) {
            m01 k = wh3.g(null, rootWindowInsets).a.k();
            xc3 xc3Var = this.m;
            xc3Var.o = Math.max(xc3Var.p, k.a);
            xc3 xc3Var2 = this.n;
            xc3Var2.o = Math.max(xc3Var2.p, k.c);
        }
        this.r = false;
        this.s = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga0.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View d;
        if (!(parcelable instanceof ea0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ea0 ea0Var = (ea0) parcelable;
        super.onRestoreInstanceState(ea0Var.h);
        int i = ea0Var.j;
        if (i != 0 && (d = d(i)) != null) {
            l(d);
        }
        int i2 = ea0Var.k;
        if (i2 != 3) {
            m(i2, 3);
        }
        int i3 = ea0Var.l;
        if (i3 != 3) {
            m(i3, 5);
        }
        int i4 = ea0Var.m;
        if (i4 != 3) {
            m(i4, 8388611);
        }
        int i5 = ea0Var.n;
        if (i5 != 3) {
            m(i5, 8388613);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ea0 ea0Var = new ea0(super.onSaveInstanceState());
        ea0Var.j = 0;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            da0 da0Var = (da0) getChildAt(i).getLayoutParams();
            int i2 = da0Var.d;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                ea0Var.j = da0Var.a;
                break;
            }
        }
        ea0Var.k = this.t;
        ea0Var.l = this.u;
        ea0Var.m = this.v;
        ea0Var.n = this.w;
        return ea0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        if (f(r1) != 2) goto L27;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            xc3 r0 = r6.m
            r0.k(r7)
            xc3 r1 = r6.n
            r1.k(r7)
            int r1 = r7.getAction()
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L70
            if (r1 == r3) goto L20
            r7 = 3
            if (r1 == r7) goto L1a
            return r3
        L1a:
            r6.c(r3)
            r6.x = r2
            return r3
        L20:
            float r1 = r7.getX()
            float r7 = r7.getY()
            int r4 = (int) r1
            int r5 = (int) r7
            android.view.View r4 = r0.h(r4, r5)
            if (r4 == 0) goto L6b
            boolean r4 = i(r4)
            if (r4 == 0) goto L6b
            float r4 = r6.A
            float r1 = r1 - r4
            float r4 = r6.B
            float r7 = r7 - r4
            int r0 = r0.b
            float r1 = r1 * r1
            float r7 = r7 * r7
            float r7 = r7 + r1
            int r0 = r0 * r0
            float r0 = (float) r0
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L6b
            int r7 = r6.getChildCount()
            r0 = r2
        L4c:
            if (r0 >= r7) goto L61
            android.view.View r1 = r6.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
            da0 r4 = (defpackage.da0) r4
            int r4 = r4.d
            r4 = r4 & r3
            if (r4 != r3) goto L5e
            goto L62
        L5e:
            int r0 = r0 + 1
            goto L4c
        L61:
            r1 = 0
        L62:
            if (r1 == 0) goto L6b
            int r7 = r6.f(r1)
            r0 = 2
            if (r7 != r0) goto L6c
        L6b:
            r2 = r3
        L6c:
            r6.c(r2)
            return r3
        L70:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.A = r0
            r6.B = r7
            r6.x = r2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga0.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || k(childAt)) && !(z && childAt == view)) {
                WeakHashMap weakHashMap = tc3.a;
                childAt.setImportantForAccessibility(4);
            } else {
                WeakHashMap weakHashMap2 = tc3.a;
                childAt.setImportantForAccessibility(1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.r) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.h = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (k(childAt)) {
                float f2 = this.h;
                WeakHashMap weakHashMap = tc3.a;
                childAt.setElevation(f2);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(ca0 ca0Var) {
        ArrayList arrayList;
        ca0 ca0Var2 = this.y;
        if (ca0Var2 != null && (arrayList = this.z) != null) {
            arrayList.remove(ca0Var2);
        }
        if (ca0Var != null) {
            if (this.z == null) {
                this.z = new ArrayList();
            }
            this.z.add(ca0Var);
        }
        this.y = ca0Var;
    }

    public void setDrawerLockMode(int i) {
        m(i, 3);
        m(i, 5);
    }

    public void setScrimColor(int i) {
        this.j = i;
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        this.C = i != 0 ? getContext().getDrawable(i) : null;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.C = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.C = new ColorDrawable(i);
        invalidate();
    }
}
