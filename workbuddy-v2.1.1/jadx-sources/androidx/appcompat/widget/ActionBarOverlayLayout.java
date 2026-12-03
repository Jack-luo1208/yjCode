package androidx.appcompat.widget;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import defpackage.b3;
import defpackage.bh3;
import defpackage.bq1;
import defpackage.c43;
import defpackage.dh3;
import defpackage.eh3;
import defpackage.fh3;
import defpackage.gh3;
import defpackage.hh3;
import defpackage.hm1;
import defpackage.ih3;
import defpackage.jh3;
import defpackage.lc3;
import defpackage.m01;
import defpackage.ni0;
import defpackage.o2;
import defpackage.p2;
import defpackage.q2;
import defpackage.qr1;
import defpackage.r2;
import defpackage.rg3;
import defpackage.rr1;
import defpackage.s2;
import defpackage.sh3;
import defpackage.tc3;
import defpackage.uc;
import defpackage.v33;
import defpackage.w82;
import defpackage.wh3;
import defpackage.xm1;
import defpackage.z00;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements qr1, rr1 {
    public static final int[] J = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final wh3 K;
    public static final Rect L;
    public wh3 A;
    public q2 B;
    public OverScroller C;
    public ViewPropertyAnimator D;
    public final o2 E;
    public final p2 F;
    public final p2 G;
    public final uc H;
    public final s2 I;
    public int h;
    public int i;
    public ContentFrameLayout j;
    public ActionBarContainer k;
    public z00 l;
    public Drawable m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public final Rect t;
    public final Rect u;
    public final Rect v;
    public final Rect w;
    public wh3 x;
    public wh3 y;
    public wh3 z;

    static {
        int i = Build.VERSION.SDK_INT;
        jh3 ih3Var = i >= 36 ? new ih3() : i >= 35 ? new hh3() : i >= 34 ? new gh3() : i >= 31 ? new fh3() : i >= 30 ? new eh3() : i >= 29 ? new dh3() : new bh3();
        ih3Var.h(m01.b(0, 1, 0, 1));
        K = ih3Var.b();
        L = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = 0;
        this.t = new Rect();
        this.u = new Rect();
        this.v = new Rect();
        this.w = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        wh3 wh3Var = wh3.b;
        this.x = wh3Var;
        this.y = wh3Var;
        this.z = wh3Var;
        this.A = wh3Var;
        this.E = new o2(0, this);
        this.F = new p2(this, 0);
        this.G = new p2(this, 1);
        f(context);
        this.H = new uc();
        s2 s2Var = new s2(context);
        s2Var.setWillNotDraw(true);
        this.I = s2Var;
        addView(s2Var);
    }

    public static boolean d(View view, Rect rect, boolean z) {
        boolean z2;
        r2 r2Var = (r2) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) r2Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) r2Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) r2Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) r2Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) r2Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) r2Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) r2Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) r2Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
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
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof r2;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.m != null) {
            if (this.k.getVisibility() == 0) {
                i = (int) (this.k.getTranslationY() + this.k.getBottom() + 0.5f);
            } else {
                i = 0;
            }
            this.m.setBounds(0, i, getWidth(), this.m.getIntrinsicHeight() + i);
            this.m.draw(canvas);
        }
    }

    public final void e() {
        removeCallbacks(this.F);
        removeCallbacks(this.G);
        ViewPropertyAnimator viewPropertyAnimator = this.D;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void f(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(J);
        this.h = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.m = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.C = new OverScroller(context);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public final void g(int i) {
        h();
        if (i == 2) {
            ((c43) this.l).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((c43) this.l).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new r2(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new r2(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new r2(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.k;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        uc ucVar = this.H;
        return ucVar.b | ucVar.a;
    }

    public CharSequence getTitle() {
        h();
        return ((c43) this.l).a.getTitle();
    }

    public final void h() {
        z00 wrapper;
        if (this.j == null) {
            this.j = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.k = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof z00) {
                wrapper = (z00) findViewById;
            } else {
                if (!(findViewById instanceof Toolbar)) {
                    w82.r("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) findViewById).getWrapper();
            }
            this.l = wrapper;
        }
    }

    public final void i(Menu menu, xm1 xm1Var) {
        h();
        c43 c43Var = (c43) this.l;
        Toolbar toolbar = c43Var.a;
        if (c43Var.m == null) {
            b3 b3Var = new b3(toolbar.getContext());
            c43Var.m = b3Var;
            b3Var.p = R.id.action_menu_presenter;
        }
        b3 b3Var2 = c43Var.m;
        b3Var2.l = xm1Var;
        hm1 hm1Var = (hm1) menu;
        if (hm1Var == null && toolbar.h == null) {
            return;
        }
        toolbar.f();
        hm1 hm1Var2 = toolbar.h.w;
        if (hm1Var2 == hm1Var) {
            return;
        }
        if (hm1Var2 != null) {
            hm1Var2.r(toolbar.S);
            hm1Var2.r(toolbar.T);
        }
        if (toolbar.T == null) {
            toolbar.T = new v33(toolbar);
        }
        b3Var2.y = true;
        Context context = toolbar.q;
        if (hm1Var != null) {
            hm1Var.b(b3Var2, context);
            hm1Var.b(toolbar.T, toolbar.q);
        } else {
            b3Var2.i(context, null);
            toolbar.T.i(toolbar.q, null);
            b3Var2.j(true);
            toolbar.T.j(true);
        }
        toolbar.h.setPopupTheme(toolbar.r);
        toolbar.h.setPresenter(b3Var2);
        toolbar.S = b3Var2;
        toolbar.v();
    }

    @Override // defpackage.rr1
    public final void j(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        l(view, i, i2, i3, i4, i5);
    }

    @Override // defpackage.qr1
    public final void l(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // defpackage.qr1
    public final boolean m(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        h();
        wh3 g = wh3.g(this, windowInsets);
        boolean d = d(this.k, new Rect(g.b(), g.d(), g.c(), g.a()), false);
        WeakHashMap weakHashMap = tc3.a;
        Rect rect = this.t;
        lc3.b(this, g, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        sh3 sh3Var = g.a;
        wh3 p = sh3Var.p(i, i2, i3, i4);
        this.x = p;
        boolean z = true;
        if (!this.y.equals(p)) {
            this.y = this.x;
            d = true;
        }
        Rect rect2 = this.u;
        if (rect2.equals(rect)) {
            z = d;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return sh3Var.a().a.c().a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f(getContext());
        WeakHashMap weakHashMap = tc3.a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                r2 r2Var = (r2) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) r2Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) r2Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0125  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r13, int r14) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.p || !z) {
            return false;
        }
        this.C.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.C.getFinalY() > this.k.getHeight()) {
            e();
            this.G.run();
        } else {
            e();
            this.F.run();
        }
        this.q = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.r + i2;
        this.r = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        rg3 rg3Var;
        ni0 ni0Var;
        this.H.a = i;
        this.r = getActionBarHideOffset();
        e();
        q2 q2Var = this.B;
        if (q2Var == null || (ni0Var = (rg3Var = (rg3) q2Var).x) == null) {
            return;
        }
        ni0Var.a();
        rg3Var.x = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.k.getVisibility() != 0) {
            return false;
        }
        return this.p;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.p || this.q) {
            return;
        }
        if (this.r <= this.k.getHeight()) {
            e();
            postDelayed(this.F, 600L);
        } else {
            e();
            postDelayed(this.G, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        h();
        int i2 = this.s ^ i;
        this.s = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        q2 q2Var = this.B;
        if (q2Var != null) {
            rg3 rg3Var = (rg3) q2Var;
            rg3Var.t = !z2;
            if (z || !z2) {
                if (rg3Var.u) {
                    rg3Var.u = false;
                    rg3Var.I0(true);
                }
            } else if (!rg3Var.u) {
                rg3Var.u = true;
                rg3Var.I0(true);
            }
        }
        if ((i2 & 256) == 0 || this.B == null) {
            return;
        }
        WeakHashMap weakHashMap = tc3.a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.i = i;
        q2 q2Var = this.B;
        if (q2Var != null) {
            ((rg3) q2Var).s = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        e();
        this.k.setTranslationY(-Math.max(0, Math.min(i, this.k.getHeight())));
    }

    public void setActionBarVisibilityCallback(q2 q2Var) {
        this.B = q2Var;
        if (getWindowToken() != null) {
            ((rg3) this.B).s = this.i;
            int i = this.s;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = tc3.a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.o = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.p) {
            this.p = z;
            if (z) {
                return;
            }
            e();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        h();
        c43 c43Var = (c43) this.l;
        c43Var.d = i != 0 ? bq1.v(c43Var.a.getContext(), i) : null;
        c43Var.c();
    }

    public void setIcon(Drawable drawable) {
        h();
        c43 c43Var = (c43) this.l;
        c43Var.d = drawable;
        c43Var.c();
    }

    public void setLogo(int i) {
        h();
        c43 c43Var = (c43) this.l;
        c43Var.e = i != 0 ? bq1.v(c43Var.a.getContext(), i) : null;
        c43Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.n = z;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public void setWindowCallback(Window.Callback callback) {
        h();
        ((c43) this.l).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        h();
        c43 c43Var = (c43) this.l;
        if (c43Var.g) {
            return;
        }
        Toolbar toolbar = c43Var.a;
        c43Var.h = charSequence;
        if ((c43Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c43Var.g) {
                tc3.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
