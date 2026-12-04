package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.bx;
import defpackage.c6;
import defpackage.cs2;
import defpackage.fe3;
import defpackage.fr0;
import defpackage.ge3;
import defpackage.h;
import defpackage.m9;
import defpackage.or1;
import defpackage.p7;
import defpackage.q7;
import defpackage.r7;
import defpackage.s7;
import defpackage.tc3;
import defpackage.u7;
import defpackage.uu0;
import defpackage.yw;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class AppBarLayout$BaseBehavior<T extends u7> extends fe3 {
    public uu0 c;
    public OverScroller d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public VelocityTracker i;
    public int j;
    public int k;
    public ValueAnimator l;
    public r7 m;
    public WeakReference n;

    public AppBarLayout$BaseBehavior() {
        this.f = -1;
        this.h = -1;
    }

    public AppBarLayout$BaseBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        this.f = -1;
        this.h = -1;
    }

    public static View A(CoordinatorLayout coordinatorLayout) {
        int childCount = coordinatorLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if ((childAt instanceof or1) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                return childAt;
            }
        }
        return null;
    }

    public static void H(CoordinatorLayout coordinatorLayout, u7 u7Var, int i, int i2, boolean z) {
        View view;
        boolean z2;
        int abs = Math.abs(i);
        int childCount = u7Var.getChildCount();
        int i3 = 0;
        while (true) {
            if (i3 >= childCount) {
                view = null;
                break;
            }
            view = u7Var.getChildAt(i3);
            if (abs >= view.getTop() && abs <= view.getBottom()) {
                break;
            } else {
                i3++;
            }
        }
        if (view != null) {
            int i4 = ((s7) view.getLayoutParams()).a;
            if ((i4 & 1) != 0) {
                int minimumHeight = view.getMinimumHeight();
                z2 = true;
                if (i2 > 0) {
                }
            }
        }
        z2 = false;
        if (u7Var.s) {
            z2 = u7Var.h(A(coordinatorLayout));
        }
        boolean g = u7Var.g(z2);
        if (!z) {
            if (g) {
                ArrayList arrayList = (ArrayList) ((cs2) coordinatorLayout.i.k).get(u7Var);
                List arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
                if (arrayList2 == null) {
                    arrayList2 = Collections.EMPTY_LIST;
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    yw ywVar = ((bx) ((View) arrayList2.get(i5)).getLayoutParams()).a;
                    if (ywVar instanceof AppBarLayout$ScrollingViewBehavior) {
                        if (((AppBarLayout$ScrollingViewBehavior) ywVar).f == 0) {
                            return;
                        }
                    }
                }
                return;
            }
            return;
        }
        if (u7Var.getBackground() != null) {
            u7Var.getBackground().jumpToCurrentState();
        }
        if (u7Var.getForeground() != null) {
            u7Var.getForeground().jumpToCurrentState();
        }
        if (u7Var.getStateListAnimator() != null) {
            u7Var.getStateListAnimator().jumpToCurrentState();
        }
    }

    public static View y(AppBarLayout$BaseBehavior appBarLayout$BaseBehavior, CoordinatorLayout coordinatorLayout) {
        int childCount = coordinatorLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if (((bx) childAt.getLayoutParams()).a instanceof AppBarLayout$ScrollingViewBehavior) {
                return childAt;
            }
        }
        return null;
    }

    public final int B() {
        return w() + this.j;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @Override // defpackage.yw
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void o(androidx.coordinatorlayout.widget.CoordinatorLayout r7, defpackage.u7 r8, android.view.View r9, int r10, int r11, int[] r12, int r13) {
        /*
            r6 = this;
            if (r11 == 0) goto L2b
            if (r11 >= 0) goto L11
            int r10 = r8.getTotalScrollRange()
            int r10 = -r10
            int r13 = r8.getDownNestedPreScrollRange()
            int r13 = r13 + r10
        Le:
            r4 = r10
            r5 = r13
            goto L18
        L11:
            int r10 = r8.getUpNestedPreScrollRange()
            int r10 = -r10
            r13 = 0
            goto Le
        L18:
            if (r4 == r5) goto L2b
            int r10 = r6.B()
            int r3 = r10 - r11
            r0 = r6
            r1 = r7
            r2 = r8
            int r6 = r0.E(r1, r2, r3, r4, r5)
            r7 = 1
            r12[r7] = r6
            goto L2c
        L2b:
            r2 = r8
        L2c:
            boolean r6 = r2.s
            if (r6 == 0) goto L37
            boolean r6 = r2.h(r9)
            r2.g(r6)
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout$BaseBehavior.o(androidx.coordinatorlayout.widget.CoordinatorLayout, u7, android.view.View, int, int, int[], int):void");
    }

    public final r7 D(Parcelable parcelable, u7 u7Var) {
        int w = w();
        int childCount = u7Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = u7Var.getChildAt(i);
            int bottom = childAt.getBottom() + w;
            if (childAt.getTop() + w <= 0 && bottom >= 0) {
                if (parcelable == null) {
                    parcelable = h.i;
                }
                r7 r7Var = new r7(parcelable);
                boolean z = w == 0;
                r7Var.k = z;
                r7Var.j = !z && (-w) >= u7Var.getTotalScrollRange();
                r7Var.l = i;
                r7Var.n = bottom == u7Var.getTopInset() + childAt.getMinimumHeight();
                r7Var.m = bottom / childAt.getHeight();
                return r7Var;
            }
        }
        return null;
    }

    public final int E(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        int i4;
        boolean z;
        ArrayList arrayList;
        int i5;
        u7 u7Var = (u7) view;
        int B = B();
        int i6 = 0;
        if (i2 == 0 || B < i2 || B > i3) {
            this.j = 0;
        } else {
            int c = fr0.c(i, i2, i3);
            if (B != c) {
                if (u7Var.l) {
                    int abs = Math.abs(c);
                    int childCount = u7Var.getChildCount();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= childCount) {
                            break;
                        }
                        View childAt = u7Var.getChildAt(i7);
                        s7 s7Var = (s7) childAt.getLayoutParams();
                        Interpolator interpolator = s7Var.c;
                        if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                            i7++;
                        } else if (interpolator != null) {
                            int i8 = s7Var.a;
                            if ((i8 & 1) != 0) {
                                i5 = childAt.getHeight() + ((LinearLayout.LayoutParams) s7Var).topMargin + ((LinearLayout.LayoutParams) s7Var).bottomMargin;
                                if ((i8 & 2) != 0) {
                                    i5 -= childAt.getMinimumHeight();
                                }
                            } else {
                                i5 = 0;
                            }
                            if (childAt.getFitsSystemWindows()) {
                                i5 -= u7Var.getTopInset();
                            }
                            if (i5 > 0) {
                                float f = i5;
                                i4 = (childAt.getTop() + Math.round(interpolator.getInterpolation((abs - childAt.getTop()) / f) * f)) * Integer.signum(c);
                            }
                        }
                    }
                }
                i4 = c;
                ge3 ge3Var = this.a;
                if (ge3Var != null) {
                    z = ge3Var.b(i4);
                } else {
                    this.b = i4;
                    z = false;
                }
                int i9 = B - c;
                this.j = c - i4;
                int i10 = 1;
                if (z) {
                    int i11 = 0;
                    while (i11 < u7Var.getChildCount()) {
                        s7 s7Var2 = (s7) u7Var.getChildAt(i11).getLayoutParams();
                        m9 m9Var = s7Var2.b;
                        if (m9Var != null && (s7Var2.a & i10) != 0) {
                            View childAt2 = u7Var.getChildAt(i11);
                            float w = w();
                            Rect rect = (Rect) m9Var.j;
                            Rect rect2 = (Rect) m9Var.i;
                            childAt2.getDrawingRect(rect2);
                            u7Var.offsetDescendantRectToMyCoords(childAt2, rect2);
                            rect2.offset(0, -u7Var.getTopInset());
                            float abs2 = rect2.top - Math.abs(w);
                            if (abs2 <= 0.0f) {
                                float abs3 = Math.abs(abs2 / rect2.height());
                                if (abs3 < 0.0f) {
                                    abs3 = 0.0f;
                                } else if (abs3 > 1.0f) {
                                    abs3 = 1.0f;
                                }
                                float f2 = 1.0f - abs3;
                                float height = (-abs2) - ((rect2.height() * 0.3f) * (1.0f - (f2 * f2)));
                                childAt2.setTranslationY(height);
                                childAt2.getDrawingRect(rect);
                                rect.offset(0, (int) (-height));
                                if (height >= rect.height()) {
                                    childAt2.setAlpha(0.0f);
                                } else {
                                    childAt2.setAlpha(1.0f);
                                }
                                childAt2.setClipBounds(rect);
                            } else {
                                childAt2.setClipBounds(null);
                                childAt2.setTranslationY(0.0f);
                                childAt2.setAlpha(1.0f);
                            }
                        }
                        i11++;
                        i10 = 1;
                    }
                }
                if (!z && u7Var.l && (arrayList = (ArrayList) ((cs2) coordinatorLayout.i.k).get(u7Var)) != null && !arrayList.isEmpty()) {
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        View view2 = (View) arrayList.get(i12);
                        yw ywVar = ((bx) view2.getLayoutParams()).a;
                        if (ywVar != null) {
                            ywVar.h(coordinatorLayout, view2, u7Var);
                        }
                    }
                }
                u7Var.e(w());
                H(coordinatorLayout, u7Var, c, c < B ? -1 : 1, false);
                i6 = i9;
            }
        }
        if (tc3.f(coordinatorLayout) != null) {
            return i6;
        }
        tc3.p(coordinatorLayout, new q7(u7Var, coordinatorLayout, this));
        return i6;
    }

    public final void F(CoordinatorLayout coordinatorLayout, View view, int i) {
        E(coordinatorLayout, view, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public final void G(CoordinatorLayout coordinatorLayout, u7 u7Var) {
        int paddingTop = u7Var.getPaddingTop() + u7Var.getTopInset();
        int B = B() - paddingTop;
        int childCount = u7Var.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                i = -1;
                break;
            }
            View childAt = u7Var.getChildAt(i);
            int top = childAt.getTop();
            int bottom = childAt.getBottom();
            s7 s7Var = (s7) childAt.getLayoutParams();
            if ((s7Var.a & 32) == 32) {
                top -= ((LinearLayout.LayoutParams) s7Var).topMargin;
                bottom += ((LinearLayout.LayoutParams) s7Var).bottomMargin;
            }
            int i2 = -B;
            if (top <= i2 && bottom >= i2) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            View childAt2 = u7Var.getChildAt(i);
            s7 s7Var2 = (s7) childAt2.getLayoutParams();
            int i3 = s7Var2.a;
            if ((i3 & 17) == 17) {
                int i4 = -childAt2.getTop();
                int i5 = -childAt2.getBottom();
                if (i == 0 && u7Var.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                    i4 -= u7Var.getTopInset();
                }
                if ((i3 & 2) == 2) {
                    i5 += childAt2.getMinimumHeight();
                } else if ((i3 & 5) == 5) {
                    int minimumHeight = childAt2.getMinimumHeight() + i5;
                    if (B < minimumHeight) {
                        i4 = minimumHeight;
                    } else {
                        i5 = minimumHeight;
                    }
                }
                if ((i3 & 32) == 32) {
                    i4 += ((LinearLayout.LayoutParams) s7Var2).topMargin;
                    i5 -= ((LinearLayout.LayoutParams) s7Var2).bottomMargin;
                }
                if (B < (i5 + i4) / 2) {
                    i4 = i5;
                }
                z(coordinatorLayout, u7Var, fr0.c(i4 + paddingTop, -u7Var.getTotalScrollRange(), 0));
            }
        }
    }

    @Override // defpackage.yw
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        View view2;
        int findPointerIndex;
        if (this.h < 0) {
            this.h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.e) {
            int i = this.f;
            if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                int y = (int) motionEvent.getY(findPointerIndex);
                if (Math.abs(y - this.g) > this.h) {
                    this.g = y;
                    return true;
                }
            }
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            WeakReference weakReference = this.n;
            boolean z = (weakReference == null || !((view2 = (View) weakReference.get()) == null || !view2.isShown() || view2.canScrollVertically(-1))) && coordinatorLayout.o(view, x, y2);
            this.e = z;
            if (z) {
                this.g = y2;
                this.f = motionEvent.getPointerId(0);
                if (this.i == null) {
                    this.i = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.i;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    @Override // defpackage.fe3, defpackage.yw
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        u7 u7Var = (u7) view;
        super.l(coordinatorLayout, u7Var, i);
        int pendingAction = u7Var.getPendingAction();
        r7 r7Var = this.m;
        if (r7Var == null || (pendingAction & 8) != 0) {
            if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i2 = -u7Var.getUpNestedPreScrollRange();
                    if (z) {
                        z(coordinatorLayout, u7Var, i2);
                    } else {
                        F(coordinatorLayout, u7Var, i2);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        z(coordinatorLayout, u7Var, 0);
                    } else {
                        F(coordinatorLayout, u7Var, 0);
                    }
                }
            }
        } else if (r7Var.j) {
            F(coordinatorLayout, u7Var, -u7Var.getTotalScrollRange());
        } else if (r7Var.k) {
            F(coordinatorLayout, u7Var, 0);
        } else {
            View childAt = u7Var.getChildAt(r7Var.l);
            int i3 = -childAt.getBottom();
            F(coordinatorLayout, u7Var, this.m.n ? u7Var.getTopInset() + childAt.getMinimumHeight() + i3 : Math.round(childAt.getHeight() * this.m.m) + i3);
        }
        u7Var.m = 0;
        this.m = null;
        int c = fr0.c(w(), -u7Var.getTotalScrollRange(), 0);
        ge3 ge3Var = this.a;
        if (ge3Var != null) {
            ge3Var.b(c);
        } else {
            this.b = c;
        }
        H(coordinatorLayout, u7Var, w(), 0, true);
        u7Var.e(w());
        if (tc3.f(coordinatorLayout) != null) {
            return true;
        }
        tc3.p(coordinatorLayout, new q7(u7Var, coordinatorLayout, this));
        return true;
    }

    @Override // defpackage.yw
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        u7 u7Var = (u7) view;
        if (((ViewGroup.MarginLayoutParams) ((bx) u7Var.getLayoutParams())).height != -2) {
            return false;
        }
        coordinatorLayout.r(i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), u7Var);
        return true;
    }

    @Override // defpackage.yw
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        AppBarLayout$BaseBehavior<T> appBarLayout$BaseBehavior;
        CoordinatorLayout coordinatorLayout2;
        u7 u7Var = (u7) view;
        if (i3 < 0) {
            appBarLayout$BaseBehavior = this;
            coordinatorLayout2 = coordinatorLayout;
            iArr[1] = appBarLayout$BaseBehavior.E(coordinatorLayout2, u7Var, B() - i3, -u7Var.getDownNestedScrollRange(), 0);
        } else {
            appBarLayout$BaseBehavior = this;
            coordinatorLayout2 = coordinatorLayout;
        }
        if (i3 == 0 && tc3.f(coordinatorLayout2) == null) {
            tc3.p(coordinatorLayout2, new q7(u7Var, coordinatorLayout2, appBarLayout$BaseBehavior));
        }
    }

    @Override // defpackage.yw
    public final void r(View view, Parcelable parcelable) {
        if (parcelable instanceof r7) {
            this.m = (r7) parcelable;
        } else {
            this.m = null;
        }
    }

    @Override // defpackage.yw
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        r7 D = D(absSavedState, (u7) view);
        return D == null ? absSavedState : D;
    }

    @Override // defpackage.yw
    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        ValueAnimator valueAnimator;
        u7 u7Var = (u7) view;
        boolean z = (i & 2) != 0 && (u7Var.s || u7Var.r || (u7Var.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= u7Var.getHeight()));
        if (z && (valueAnimator = this.l) != null) {
            valueAnimator.cancel();
        }
        this.n = null;
        this.k = i2;
        return z;
    }

    @Override // defpackage.yw
    public final void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        u7 u7Var = (u7) view;
        if (this.k == 0 || i == 1) {
            G(coordinatorLayout, u7Var);
            if (u7Var.s) {
                u7Var.g(u7Var.h(view2));
            }
        }
        this.n = new WeakReference(view2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e7  */
    @Override // defpackage.yw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean v(androidx.coordinatorlayout.widget.CoordinatorLayout r21, android.view.View r22, android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout$BaseBehavior.v(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public final void z(CoordinatorLayout coordinatorLayout, u7 u7Var, int i) {
        int abs = Math.abs(B() - i);
        float abs2 = Math.abs(0.0f);
        int round = abs2 > 0.0f ? Math.round((abs / abs2) * 1000.0f) * 3 : (int) (((abs / u7Var.getHeight()) + 1.0f) * 150.0f);
        int B = B();
        ValueAnimator valueAnimator = this.l;
        if (B == i) {
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.l.cancel();
            return;
        }
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.l = valueAnimator2;
            valueAnimator2.setInterpolator(c6.e);
            this.l.addUpdateListener(new p7(u7Var, coordinatorLayout, this));
        } else {
            valueAnimator.cancel();
        }
        this.l.setDuration(Math.min(round, 600));
        this.l.setIntValues(B, i);
        this.l.start();
    }
}
