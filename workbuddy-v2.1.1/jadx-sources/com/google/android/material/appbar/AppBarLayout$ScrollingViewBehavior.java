package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.search.SearchBar$ScrollingViewBehavior;
import defpackage.a42;
import defpackage.bx;
import defpackage.fe3;
import defpackage.fr0;
import defpackage.tc3;
import defpackage.u7;
import defpackage.wh3;
import defpackage.yw;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class AppBarLayout$ScrollingViewBehavior extends fe3 {
    public final Rect c;
    public final Rect d;
    public int e;
    public final int f;

    public AppBarLayout$ScrollingViewBehavior() {
        this.c = new Rect();
        this.d = new Rect();
        this.e = 0;
    }

    public AppBarLayout$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        this.c = new Rect();
        this.d = new Rect();
        this.e = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a42.F);
        this.f = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
    }

    public static u7 y(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = (View) list.get(i);
            if (view instanceof u7) {
                return (u7) view;
            }
        }
        return null;
    }

    @Override // defpackage.yw
    public final boolean f(View view, View view2) {
        return view2 instanceof u7;
    }

    @Override // defpackage.yw
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        yw ywVar = ((bx) view2.getLayoutParams()).a;
        if (ywVar instanceof AppBarLayout$BaseBehavior) {
            int bottom = (((view2.getBottom() - view.getTop()) + ((AppBarLayout$BaseBehavior) ywVar).j) + this.e) - z(view2);
            WeakHashMap weakHashMap = tc3.a;
            view.offsetTopAndBottom(bottom);
        }
        if (!(view2 instanceof u7)) {
            return false;
        }
        u7 u7Var = (u7) view2;
        if (!u7Var.s) {
            return false;
        }
        u7Var.g(u7Var.h(view));
        return false;
    }

    @Override // defpackage.yw
    public final void i(CoordinatorLayout coordinatorLayout, View view) {
        if (view instanceof u7) {
            tc3.p(coordinatorLayout, null);
        }
    }

    @Override // defpackage.yw
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        u7 y;
        wh3 lastWindowInsets;
        int i4 = view.getLayoutParams().height;
        if ((i4 != -1 && i4 != -2) || (y = y(coordinatorLayout.g(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (y.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.a() + lastWindowInsets.d();
        }
        int totalScrollRange = y.getTotalScrollRange() + size;
        int measuredHeight = y.getMeasuredHeight();
        if (this instanceof SearchBar$ScrollingViewBehavior) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            totalScrollRange -= measuredHeight;
        }
        coordinatorLayout.r(i, i2, View.MeasureSpec.makeMeasureSpec(totalScrollRange, i4 == -1 ? 1073741824 : Integer.MIN_VALUE), view);
        return true;
    }

    @Override // defpackage.yw
    public final boolean q(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
        u7 y = y(coordinatorLayout.g(view));
        if (y != null) {
            Rect rect2 = new Rect(rect);
            rect2.offset(view.getLeft(), view.getTop());
            int width = coordinatorLayout.getWidth();
            int height = coordinatorLayout.getHeight();
            Rect rect3 = this.c;
            rect3.set(0, 0, width, height);
            if (!rect3.contains(rect2)) {
                y.f(false, !z, true);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.fe3
    public final void x(CoordinatorLayout coordinatorLayout, View view, int i) {
        u7 y = y(coordinatorLayout.g(view));
        if (y == null) {
            coordinatorLayout.q(view, i);
            this.e = 0;
            return;
        }
        bx bxVar = (bx) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) bxVar).leftMargin;
        int bottom = y.getBottom() + ((ViewGroup.MarginLayoutParams) bxVar).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) bxVar).rightMargin;
        int bottom2 = ((y.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) bxVar).bottomMargin;
        Rect rect = this.c;
        rect.set(paddingLeft, bottom, width, bottom2);
        wh3 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            rect.left = lastWindowInsets.b() + rect.left;
            rect.right -= lastWindowInsets.c();
        }
        int i2 = bxVar.c;
        if (i2 == 0) {
            i2 = 8388659;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.d;
        Gravity.apply(i2, measuredWidth, measuredHeight, rect, rect2, i);
        int z = z(y);
        view.layout(rect2.left, rect2.top - z, rect2.right, rect2.bottom - z);
        this.e = rect2.top - y.getBottom();
    }

    public final int z(View view) {
        int i;
        int i2 = this.f;
        if (i2 == 0) {
            return 0;
        }
        float f = 0.0f;
        if (view instanceof u7) {
            u7 u7Var = (u7) view;
            int totalScrollRange = u7Var.getTotalScrollRange();
            int downNestedPreScrollRange = u7Var.getDownNestedPreScrollRange();
            yw ywVar = ((bx) u7Var.getLayoutParams()).a;
            int B = ywVar instanceof AppBarLayout$BaseBehavior ? ((AppBarLayout$BaseBehavior) ywVar).B() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + B > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                f = (B / i) + 1.0f;
            }
        }
        return fr0.c((int) (f * i2), 0, i2);
    }
}
