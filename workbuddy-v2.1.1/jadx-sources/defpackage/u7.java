package defpackage;

import ai.workbuddy.mobile.R;
import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import com.google.android.material.appbar.AppBarLayout$Behavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class u7 extends LinearLayout {
    public final long A;
    public final TimeInterpolator B;
    public int[] C;
    public int D;
    public Drawable E;
    public Integer F;
    public final float G;
    public AppBarLayout$Behavior H;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;
    public int m;
    public wh3 n;
    public ArrayList o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public ColorStateList t;
    public int u;
    public WeakReference v;
    public ValueAnimator w;
    public ValueAnimator.AnimatorUpdateListener x;
    public final ArrayList y;
    public final LinkedHashSet z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(Context context) {
        super(zk2.L(context, null, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]), null, R.attr.appBarLayoutStyle);
        int i = 0;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.m = 0;
        this.y = new ArrayList();
        this.z = new LinkedHashSet();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray Y = pa3.Y(context3, null, jo0.f, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (Y.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, Y.getResourceId(0, 0)));
            }
            Y.recycle();
            TypedArray Y2 = pa3.Y(context2, null, a42.a, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
            this.t = f00.D(context2, Y2, 6);
            this.A = ij.V(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.B = ij.W(context2, R.attr.motionEasingStandardInterpolator, c6.a);
            if (Y2.hasValue(4)) {
                f(Y2.getBoolean(4, false), false, false);
            }
            if (Y2.hasValue(3)) {
                jo0.Z(this, Y2.getDimensionPixelSize(3, 0));
            }
            setBackground(Y2.getDrawable(0));
            if (Build.VERSION.SDK_INT >= 26) {
                if (Y2.hasValue(2)) {
                    setKeyboardNavigationCluster(Y2.getBoolean(2, false));
                }
                if (Y2.hasValue(1)) {
                    setTouchscreenBlocksFocus(Y2.getBoolean(1, false));
                }
            }
            this.G = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.s = Y2.getBoolean(5, false);
            this.u = Y2.getResourceId(7, -1);
            setStatusBarForeground(Y2.getDrawable(8));
            Y2.recycle();
            o7 o7Var = new o7(i, this);
            WeakHashMap weakHashMap = tc3.a;
            lc3.c(this, o7Var);
        } catch (Throwable th) {
            Y.recycle();
            throw th;
        }
    }

    public static s7 c(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            s7 s7Var = new s7((LinearLayout.LayoutParams) layoutParams);
            s7Var.a = 1;
            return s7Var;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            s7 s7Var2 = new s7((ViewGroup.MarginLayoutParams) layoutParams);
            s7Var2.a = 1;
            return s7Var2;
        }
        s7 s7Var3 = new s7(layoutParams);
        s7Var3.a = 1;
        return s7Var3;
    }

    public final void a(t7 t7Var) {
        if (this.o == null) {
            this.o = new ArrayList();
        }
        if (t7Var == null || this.o.contains(t7Var)) {
            return;
        }
        this.o.add(t7Var);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final s7 generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        s7 s7Var = new s7(context, attributeSet);
        s7Var.a = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a42.b);
        s7Var.a = obtainStyledAttributes.getInt(1, 0);
        s7Var.b = obtainStyledAttributes.getInt(0, 0) != 1 ? null : new m9(6);
        if (obtainStyledAttributes.hasValue(2)) {
            s7Var.c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(2, 0));
        }
        obtainStyledAttributes.recycle();
        return s7Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof s7;
    }

    public final void d() {
        AppBarLayout$Behavior appBarLayout$Behavior = this.H;
        r7 D = (appBarLayout$Behavior == null || this.i == -1 || this.m != 0) ? null : appBarLayout$Behavior.D(h.i, this);
        this.i = -1;
        this.j = -1;
        this.k = -1;
        if (D != null) {
            AppBarLayout$Behavior appBarLayout$Behavior2 = this.H;
            if (appBarLayout$Behavior2.m != null) {
                return;
            }
            appBarLayout$Behavior2.m = D;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.E == null || getTopInset() <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(0.0f, -this.h);
        this.E.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.E;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final void e(int i) {
        this.h = i;
        if (!willNotDraw()) {
            postInvalidateOnAnimation();
        }
        ArrayList arrayList = this.o;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                t7 t7Var = (t7) this.o.get(i2);
                if (t7Var != null) {
                    t7Var.a(i);
                }
            }
        }
    }

    public final void f(boolean z, boolean z2, boolean z3) {
        this.m = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    public final boolean g(boolean z) {
        if (this.p || this.r == z) {
            return false;
        }
        this.r = z;
        refreshDrawableState();
        if (!(getBackground() instanceof zk1)) {
            return true;
        }
        if (this.t != null) {
            i(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
            return true;
        }
        if (!this.s) {
            return true;
        }
        float f = this.G;
        i(z ? 0.0f : f, z ? f : 0.0f);
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new s7(-2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new s7(-2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return c(layoutParams);
    }

    public yw getBehavior() {
        AppBarLayout$Behavior appBarLayout$Behavior = new AppBarLayout$Behavior();
        this.H = appBarLayout$Behavior;
        return appBarLayout$Behavior;
    }

    public int getDownNestedPreScrollRange() {
        int i;
        int minimumHeight;
        int i2 = this.j;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                s7 s7Var = (s7) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i4 = s7Var.a;
                if ((i4 & 5) != 5) {
                    if (i3 > 0) {
                        break;
                    }
                } else {
                    int i5 = ((LinearLayout.LayoutParams) s7Var).topMargin + ((LinearLayout.LayoutParams) s7Var).bottomMargin;
                    if ((i4 & 8) != 0) {
                        minimumHeight = childAt.getMinimumHeight();
                    } else if ((i4 & 2) != 0) {
                        minimumHeight = measuredHeight - childAt.getMinimumHeight();
                    } else {
                        i = i5 + measuredHeight;
                        if (childCount == 0 && childAt.getFitsSystemWindows()) {
                            i = Math.min(i, measuredHeight - getTopInset());
                        }
                        i3 += i;
                    }
                    i = minimumHeight + i5;
                    if (childCount == 0) {
                        i = Math.min(i, measuredHeight - getTopInset());
                    }
                    i3 += i;
                }
            }
        }
        int max = Math.max(0, i3);
        this.j = max;
        return max;
    }

    public int getDownNestedScrollRange() {
        int i = this.k;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                s7 s7Var = (s7) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) s7Var).topMargin + ((LinearLayout.LayoutParams) s7Var).bottomMargin + childAt.getMeasuredHeight();
                int i4 = s7Var.a;
                if ((i4 & 1) == 0) {
                    break;
                }
                i3 += measuredHeight;
                if ((i4 & 2) != 0) {
                    i3 -= childAt.getMinimumHeight();
                    break;
                }
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.k = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.u;
    }

    public zk1 getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof zk1) {
            return (zk1) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int minimumHeight = getMinimumHeight();
        if (minimumHeight != 0) {
            int i = (minimumHeight * 2) + topInset;
            return i < getHeight() ? i : minimumHeight + topInset;
        }
        int childCount = getChildCount();
        int minimumHeight2 = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
        if (minimumHeight2 == 0) {
            return getHeight() / 3;
        }
        int i2 = (minimumHeight2 * 2) + topInset;
        return i2 < getHeight() ? i2 : minimumHeight2 + topInset;
    }

    public int getPendingAction() {
        return this.m;
    }

    public Drawable getStatusBarForeground() {
        return this.E;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        wh3 wh3Var = this.n;
        if (wh3Var != null) {
            return wh3Var.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.i;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                s7 s7Var = (s7) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i4 = s7Var.a;
                if ((i4 & 1) == 0) {
                    break;
                }
                int i5 = measuredHeight + ((LinearLayout.LayoutParams) s7Var).topMargin + ((LinearLayout.LayoutParams) s7Var).bottomMargin + i3;
                if (i2 == 0 && childAt.getFitsSystemWindows()) {
                    i5 -= getTopInset();
                }
                i3 = i5;
                if ((i4 & 2) != 0) {
                    i3 -= childAt.getMinimumHeight();
                    break;
                }
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.i = max;
        return max;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public final boolean h(View view) {
        int i;
        if (this.v == null && (i = this.u) != -1) {
            View findViewById = view != null ? view.findViewById(i) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.u);
            }
            if (findViewById != null) {
                this.v = new WeakReference(findViewById);
            }
        }
        WeakReference weakReference = this.v;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    public final void i(float f, float f2) {
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.w = ofFloat;
        ofFloat.setDuration(this.A);
        this.w.setInterpolator(this.B);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.x;
        if (animatorUpdateListener != null) {
            this.w.addUpdateListener(animatorUpdateListener);
        }
        this.w.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof zk1) {
            n20.f0(this, (zk1) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        if (this.C == null) {
            this.C = new int[4];
        }
        int[] iArr = this.C;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.q;
        iArr[0] = z ? R.attr.state_liftable : -2130969748;
        iArr[1] = (z && this.r) ? R.attr.state_lifted : -2130969749;
        iArr[2] = z ? R.attr.state_collapsible : -2130969744;
        iArr[3] = (z && this.r) ? R.attr.state_collapsed : -2130969743;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.v;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.v = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt2 = getChildAt(childCount);
                    WeakHashMap weakHashMap = tc3.a;
                    childAt2.offsetTopAndBottom(topInset);
                }
            }
        }
        d();
        this.l = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            }
            if (((s7) getChildAt(i5).getLayoutParams()).c != null) {
                this.l = true;
                break;
            }
            i5++;
        }
        Drawable drawable = this.E;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.p) {
            return;
        }
        if (!this.s) {
            int childCount3 = getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount3) {
                    z2 = false;
                    break;
                }
                int i7 = ((s7) getChildAt(i6).getLayoutParams()).a;
                if ((i7 & 1) == 1 && (i7 & 10) != 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        if (this.q != z2) {
            this.q = z2;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = fr0.c(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i2));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        d();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        final zk1 zk1Var;
        ColorStateList colorStateList;
        Context context = getContext();
        final Integer num = null;
        if (drawable instanceof zk1) {
            zk1Var = (zk1) drawable;
        } else {
            ColorStateList E = f00.E(drawable);
            if (E == null) {
                zk1Var = null;
            } else {
                zk1 zk1Var2 = new zk1();
                zk1Var2.o(E);
                zk1Var = zk1Var2;
            }
        }
        if (zk1Var != null && (colorStateList = zk1Var.i.d) != null) {
            this.D = colorStateList.getDefaultColor();
            final ColorStateList colorStateList2 = this.t;
            if (colorStateList2 != null) {
                Context context2 = getContext();
                TypedValue j0 = pa3.j0(context2, R.attr.colorSurface);
                if (j0 != null) {
                    int i = j0.resourceId;
                    num = Integer.valueOf(i != 0 ? context2.getColor(i) : j0.data);
                }
                this.x = new ValueAnimator.AnimatorUpdateListener() { // from class: m7
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Integer num2;
                        u7 u7Var = u7.this;
                        LinkedHashSet linkedHashSet = u7Var.z;
                        ArrayList arrayList = u7Var.y;
                        int B = ij.B(u7Var.D, colorStateList2.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
                        ColorStateList valueOf = ColorStateList.valueOf(B);
                        zk1 zk1Var3 = zk1Var;
                        zk1Var3.o(valueOf);
                        if (u7Var.E != null && (num2 = u7Var.F) != null && num2.equals(num)) {
                            u7Var.E.setTint(B);
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (it.next() != null) {
                                    ya.a();
                                    return;
                                } else if (zk1Var3.i.d != null) {
                                    throw null;
                                }
                            }
                        }
                        if (linkedHashSet.isEmpty()) {
                            return;
                        }
                        Iterator it2 = linkedHashSet.iterator();
                        if (it2.hasNext()) {
                            throw st2.d(it2);
                        }
                    }
                };
            } else {
                zk1Var.l(context);
                this.x = new n7(this, 0, zk1Var);
            }
            drawable = zk1Var;
        }
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof zk1) {
            ((zk1) background).n(f);
        }
    }

    public void setExpanded(boolean z) {
        f(z, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z) {
        this.s = z;
    }

    public void setLiftOnScrollColor(ColorStateList colorStateList) {
        if (this.t != colorStateList) {
            this.t = colorStateList;
            setBackground(getBackground());
        }
    }

    public void setLiftOnScrollTargetView(View view) {
        this.u = -1;
        if (view != null) {
            this.v = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.v;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.v = null;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.u = i;
        WeakReference weakReference = this.v;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.v = null;
    }

    public void setLiftableOverrideEnabled(boolean z) {
        this.p = z;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i == 1) {
            super.setOrientation(i);
        } else {
            ya.i("AppBarLayout is always vertical and does not support horizontal orientation");
        }
    }

    public void setPendingAction(int i) {
        this.m = i;
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.E;
        if (drawable2 != drawable) {
            Integer num = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.E = mutate;
            if (mutate instanceof zk1) {
                num = Integer.valueOf(((zk1) mutate).C);
            } else {
                ColorStateList E = f00.E(mutate);
                if (E != null) {
                    num = Integer.valueOf(E.getDefaultColor());
                }
            }
            this.F = num;
            Drawable drawable3 = this.E;
            boolean z = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.E.setState(getDrawableState());
                }
                this.E.setLayoutDirection(getLayoutDirection());
                this.E.setVisible(getVisibility() == 0, false);
                this.E.setCallback(this);
            }
            if (this.E != null && getTopInset() > 0) {
                z = true;
            }
            setWillNotDraw(!z);
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(bq1.v(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        jo0.Z(this, f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.E;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.E;
    }
}
