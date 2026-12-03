package defpackage;

import ai.workbuddy.mobile.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ts extends FrameLayout {
    public int A;
    public boolean B;
    public ValueAnimator C;
    public long D;
    public final TimeInterpolator E;
    public final TimeInterpolator F;
    public int G;
    public rs H;
    public int I;
    public int J;
    public int K;
    public wh3 L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public boolean Q;
    public int R;
    public boolean h;
    public final int i;
    public ViewGroup j;
    public View k;
    public View l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public final Rect r;
    public final ps s;
    public final ps t;
    public final sb0 u;
    public boolean v;
    public boolean w;
    public final int x;
    public Drawable y;
    public Drawable z;

    public ts(Context context, int i) {
        super(zk2.L(context, null, i, R.style.Widget_Design_CollapsingToolbar, new int[0]), null, i);
        ColorStateList D;
        ColorStateList D2;
        this.h = true;
        this.r = new Rect();
        this.G = -1;
        this.M = 0;
        this.O = 0;
        this.P = 0;
        this.R = 0;
        Context context2 = getContext();
        this.J = getResources().getConfiguration().orientation;
        ps psVar = new ps(this);
        this.s = psVar;
        DecelerateInterpolator decelerateInterpolator = c6.e;
        psVar.X = decelerateInterpolator;
        psVar.l(false);
        psVar.K = false;
        this.u = new sb0(context2);
        pa3.b(context2, null, i, R.style.Widget_Design_CollapsingToolbar);
        int[] iArr = a42.j;
        pa3.e(context2, null, iArr, i, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(null, iArr, i, R.style.Widget_Design_CollapsingToolbar);
        int i2 = obtainStyledAttributes.getInt(9, 8388691);
        int i3 = obtainStyledAttributes.getInt(2, 8388627);
        this.x = obtainStyledAttributes.getInt(3, 1);
        psVar.x(i2);
        psVar.s(i3);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(10, 0);
        this.p = dimensionPixelSize;
        this.o = dimensionPixelSize;
        this.n = dimensionPixelSize;
        this.m = dimensionPixelSize;
        if (obtainStyledAttributes.hasValue(13)) {
            this.m = obtainStyledAttributes.getDimensionPixelSize(13, 0);
        }
        if (obtainStyledAttributes.hasValue(12)) {
            this.o = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        }
        if (obtainStyledAttributes.hasValue(14)) {
            this.n = obtainStyledAttributes.getDimensionPixelSize(14, 0);
        }
        if (obtainStyledAttributes.hasValue(11)) {
            this.p = obtainStyledAttributes.getDimensionPixelSize(11, 0);
        }
        if (obtainStyledAttributes.hasValue(15)) {
            this.q = obtainStyledAttributes.getDimensionPixelSize(15, 0);
        }
        this.v = obtainStyledAttributes.getBoolean(28, true);
        setTitle(obtainStyledAttributes.getText(26));
        psVar.w(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        psVar.q(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (obtainStyledAttributes.hasValue(16)) {
            psVar.w(obtainStyledAttributes.getResourceId(16, 0));
        }
        int i4 = 4;
        if (obtainStyledAttributes.hasValue(4)) {
            psVar.q(obtainStyledAttributes.getResourceId(4, 0));
        }
        if (obtainStyledAttributes.hasValue(31)) {
            int i5 = obtainStyledAttributes.getInt(31, -1);
            setTitleEllipsize(i5 != 0 ? i5 != 1 ? i5 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.MIDDLE : TextUtils.TruncateAt.START);
        }
        if (obtainStyledAttributes.hasValue(17) && psVar.o != (D2 = f00.D(context2, obtainStyledAttributes, 17))) {
            psVar.o = D2;
            psVar.l(false);
        }
        if (obtainStyledAttributes.hasValue(5)) {
            psVar.r(f00.D(context2, obtainStyledAttributes, 5));
        }
        this.G = obtainStyledAttributes.getDimensionPixelSize(22, -1);
        if (obtainStyledAttributes.hasValue(29)) {
            psVar.v(obtainStyledAttributes.getInt(29, 1));
        } else if (obtainStyledAttributes.hasValue(20)) {
            psVar.v(obtainStyledAttributes.getInt(20, 1));
        }
        if (obtainStyledAttributes.hasValue(30)) {
            psVar.W = AnimationUtils.loadInterpolator(context2, obtainStyledAttributes.getResourceId(30, 0));
            psVar.l(false);
        }
        ps psVar2 = new ps(this);
        this.t = psVar2;
        psVar2.X = decelerateInterpolator;
        psVar2.l(false);
        psVar2.K = false;
        if (obtainStyledAttributes.hasValue(24)) {
            setSubtitle(obtainStyledAttributes.getText(24));
        }
        psVar2.x(i2);
        psVar2.s(i3);
        psVar2.w(R.style.TextAppearance_AppCompat_Headline);
        psVar2.q(R.style.TextAppearance_AppCompat_Widget_ActionBar_Subtitle);
        if (obtainStyledAttributes.hasValue(7)) {
            psVar2.w(obtainStyledAttributes.getResourceId(7, 0));
        }
        if (obtainStyledAttributes.hasValue(0)) {
            psVar2.q(obtainStyledAttributes.getResourceId(0, 0));
        }
        if (obtainStyledAttributes.hasValue(8) && psVar2.o != (D = f00.D(context2, obtainStyledAttributes, 8))) {
            psVar2.o = D;
            psVar2.l(false);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            psVar2.r(f00.D(context2, obtainStyledAttributes, 1));
        }
        if (obtainStyledAttributes.hasValue(25)) {
            psVar2.v(obtainStyledAttributes.getInt(25, 1));
        }
        if (obtainStyledAttributes.hasValue(30)) {
            psVar2.W = AnimationUtils.loadInterpolator(context2, obtainStyledAttributes.getResourceId(30, 0));
            psVar2.l(false);
        }
        this.D = obtainStyledAttributes.getInt(21, 600);
        this.E = ij.W(context2, R.attr.motionEasingStandardInterpolator, c6.c);
        this.F = ij.W(context2, R.attr.motionEasingStandardInterpolator, c6.d);
        setContentScrim(obtainStyledAttributes.getDrawable(6));
        setStatusBarScrim(obtainStyledAttributes.getDrawable(23));
        setTitleCollapseMode(obtainStyledAttributes.getInt(27, 0));
        this.i = obtainStyledAttributes.getResourceId(32, -1);
        this.N = obtainStyledAttributes.getBoolean(19, false);
        this.Q = obtainStyledAttributes.getBoolean(18, false);
        obtainStyledAttributes.recycle();
        setWillNotDraw(false);
        o7 o7Var = new o7(i4, this);
        WeakHashMap weakHashMap = tc3.a;
        lc3.c(this, o7Var);
    }

    public static ge3 b(View view) {
        ge3 ge3Var = (ge3) view.getTag(R.id.view_offset_helper);
        if (ge3Var != null) {
            return ge3Var;
        }
        ge3 ge3Var2 = new ge3(view);
        view.setTag(R.id.view_offset_helper, ge3Var2);
        return ge3Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        /*
            r3 = this;
            android.content.Context r0 = r3.getContext()
            r1 = 2130968892(0x7f04013c, float:1.754645E38)
            android.util.TypedValue r1 = defpackage.pa3.j0(r0, r1)
            if (r1 != 0) goto Le
            goto L20
        Le:
            int r2 = r1.resourceId
            if (r2 == 0) goto L17
            android.content.res.ColorStateList r0 = defpackage.ij.r(r0, r2)
            goto L21
        L17:
            int r0 = r1.data
            if (r0 == 0) goto L20
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 == 0) goto L28
            int r3 = r0.getDefaultColor()
            return r3
        L28:
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131165281(0x7f070061, float:1.7944775E38)
            float r0 = r0.getDimension(r1)
            sb0 r3 = r3.u
            int r1 = r3.d
            int r3 = r3.a(r1, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts.getDefaultContentScrimColorForTitleCollapseFadeMode():int");
    }

    public final void a() {
        if (this.h) {
            ViewGroup viewGroup = null;
            this.j = null;
            this.k = null;
            int i = this.i;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.j = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.k = view;
                }
            }
            if (this.j == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.j = viewGroup;
            }
            c();
            this.h = false;
        }
    }

    public final void c() {
        View view;
        if (!this.v && (view = this.l) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.l);
            }
        }
        if (!this.v || this.j == null) {
            return;
        }
        if (this.l == null) {
            this.l = new View(getContext());
        }
        if (this.l.getParent() == null) {
            this.j.addView(this.l, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof qs;
    }

    public final void d() {
        if (this.y == null && this.z == null) {
            return;
        }
        setScrimsShown(getHeight() + this.I < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.j == null && (drawable = this.y) != null && this.A > 0) {
            drawable.mutate().setAlpha(this.A);
            this.y.draw(canvas);
        }
        if (this.v && this.w) {
            ViewGroup viewGroup = this.j;
            ps psVar = this.t;
            ps psVar2 = this.s;
            if (viewGroup == null || this.y == null || this.A <= 0 || this.K != 1 || psVar2.b >= psVar2.e) {
                psVar2.f(canvas);
                psVar.f(canvas);
            } else {
                int save = canvas.save();
                canvas.clipRect(this.y.getBounds(), Region.Op.DIFFERENCE);
                psVar2.f(canvas);
                psVar.f(canvas);
                canvas.restoreToCount(save);
            }
        }
        if (this.z == null || this.A <= 0) {
            return;
        }
        wh3 wh3Var = this.L;
        int d = wh3Var != null ? wh3Var.d() : 0;
        if (d > 0) {
            this.z.setBounds(0, -this.I, getWidth(), d - this.I);
            this.z.mutate().setAlpha(this.A);
            this.z.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        View view2;
        Drawable drawable = this.y;
        if (drawable == null || this.A <= 0 || ((view2 = this.k) == null || view2 == this ? view != this.j : view != view2)) {
            z = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.K == 1 && view != null && this.v) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.y.mutate().setAlpha(this.A);
            this.y.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.z;
        boolean z = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.y;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        ps psVar = this.s;
        if (psVar != null) {
            psVar.S = drawableState;
            ColorStateList colorStateList2 = psVar.p;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = psVar.o) != null && colorStateList.isStateful())) {
                psVar.l(false);
                z = true;
            }
            state |= z;
        }
        if (state) {
            invalidate();
        }
    }

    public final void e(boolean z, int i, int i2, int i3, int i4) {
        View view;
        int i5;
        int i6;
        int i7;
        if (!this.v || (view = this.l) == null) {
            return;
        }
        int i8 = 0;
        boolean z2 = view.isAttachedToWindow() && this.l.getVisibility() == 0;
        this.w = z2;
        if (z2 || z) {
            boolean z3 = getLayoutDirection() == 1;
            View view2 = this.k;
            if (view2 == null) {
                view2 = this.j;
            }
            int height = ((getHeight() - b(view2).b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((qs) view2.getLayoutParams())).bottomMargin;
            View view3 = this.l;
            Rect rect = this.r;
            d40.a(this, view3, rect);
            ViewGroup viewGroup = this.j;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                i8 = toolbar.getTitleMarginStart();
                i6 = toolbar.getTitleMarginEnd();
                i7 = toolbar.getTitleMarginTop();
                i5 = toolbar.getTitleMarginBottom();
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                i8 = toolbar2.getTitleMarginStart();
                i6 = toolbar2.getTitleMarginEnd();
                i7 = toolbar2.getTitleMarginTop();
                i5 = toolbar2.getTitleMarginBottom();
            } else {
                i5 = 0;
                i6 = 0;
                i7 = 0;
            }
            int i9 = rect.left + (z3 ? i6 : i8);
            int i10 = rect.right - (z3 ? i8 : i6);
            int i11 = rect.top + height + i7;
            int i12 = (rect.bottom + height) - i5;
            ps psVar = this.t;
            TextPaint textPaint = psVar.V;
            textPaint.setTextSize(psVar.n);
            textPaint.setTypeface(psVar.x);
            textPaint.setLetterSpacing(psVar.g0);
            int descent = (int) (i12 - (textPaint.descent() + (-textPaint.ascent())));
            ps psVar2 = this.s;
            TextPaint textPaint2 = psVar2.V;
            textPaint2.setTextSize(psVar2.n);
            textPaint2.setTypeface(psVar2.x);
            textPaint2.setLetterSpacing(psVar2.g0);
            int descent2 = (int) (textPaint2.descent() + (-textPaint2.ascent()) + i11);
            if (TextUtils.isEmpty(psVar.H)) {
                psVar2.o(i9, i11, i10, i12);
            } else {
                psVar2.o(i9, i11, i10, descent);
                psVar.o(i9, descent2, i10, i12);
            }
            if (this.x == 0) {
                d40.a(this, this, rect);
                int i13 = rect.left + (z3 ? i6 : i8);
                int i14 = rect.right;
                if (!z3) {
                    i8 = i6;
                }
                int i15 = i14 - i8;
                if (TextUtils.isEmpty(psVar.H)) {
                    psVar2.p(i13, i11, i15, i12);
                } else {
                    psVar2.p(i13, i11, i15, descent);
                    psVar.p(i13, descent2, i15, i12);
                }
            }
            int i16 = z3 ? this.o : this.m;
            int i17 = rect.top + this.n;
            int i18 = (i3 - i) - (z3 ? this.m : this.o);
            int i19 = (i4 - i2) - this.p;
            boolean isEmpty = TextUtils.isEmpty(psVar.H);
            ps psVar3 = this.s;
            if (isEmpty) {
                psVar3.u(true, i16, i17, i18, i19);
                psVar2.l(z);
            } else {
                psVar3.u(false, i16, i17, i18, (int) ((i19 - (psVar.i() + this.P)) - this.q));
                this.t.u(false, i16, (int) (psVar2.i() + this.O + i17 + this.q), i18, i19);
                psVar2.l(z);
                psVar.l(z);
            }
        }
    }

    public final void f() {
        ViewGroup viewGroup = this.j;
        if (viewGroup == null || !this.v) {
            return;
        }
        CharSequence charSequence = null;
        CharSequence title = viewGroup instanceof Toolbar ? ((Toolbar) viewGroup).getTitle() : viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null;
        if (TextUtils.isEmpty(this.s.H) && !TextUtils.isEmpty(title)) {
            setTitle(title);
        }
        ViewGroup viewGroup2 = this.j;
        if (viewGroup2 instanceof Toolbar) {
            charSequence = ((Toolbar) viewGroup2).getSubtitle();
        } else if (viewGroup2 instanceof android.widget.Toolbar) {
            charSequence = ((android.widget.Toolbar) viewGroup2).getSubtitle();
        }
        if (!TextUtils.isEmpty(this.t.H) || TextUtils.isEmpty(charSequence)) {
            return;
        }
        setSubtitle(charSequence);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new qs(-1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new qs(-1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        qs qsVar = new qs(layoutParams);
        qsVar.a = 0;
        qsVar.b = 0.5f;
        return qsVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        qs qsVar = new qs(context, attributeSet);
        qsVar.a = 0;
        qsVar.b = 0.5f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a42.k);
        qsVar.a = obtainStyledAttributes.getInt(0, 0);
        qsVar.b = obtainStyledAttributes.getFloat(1, 0.5f);
        obtainStyledAttributes.recycle();
        return qsVar;
    }

    public float getCollapsedSubtitleTextSize() {
        return this.t.n;
    }

    public Typeface getCollapsedSubtitleTypeface() {
        Typeface typeface = this.t.x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getCollapsedTitleGravity() {
        return this.s.l;
    }

    public float getCollapsedTitleTextSize() {
        return this.s.n;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.s.x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.y;
    }

    public float getExpandedSubtitleTextSize() {
        return this.t.m;
    }

    public Typeface getExpandedSubtitleTypeface() {
        Typeface typeface = this.t.A;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getExpandedTitleGravity() {
        return this.s.k;
    }

    public int getExpandedTitleMarginBottom() {
        return this.p;
    }

    public int getExpandedTitleMarginEnd() {
        return this.o;
    }

    public int getExpandedTitleMarginStart() {
        return this.m;
    }

    public int getExpandedTitleMarginTop() {
        return this.n;
    }

    public int getExpandedTitleSpacing() {
        return this.q;
    }

    public float getExpandedTitleTextSize() {
        return this.s.m;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.s.A;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getHyphenationFrequency() {
        return this.s.s0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.s.j0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.s.j0.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.s.j0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.s.o0;
    }

    public int getScrimAlpha() {
        return this.A;
    }

    public long getScrimAnimationDuration() {
        return this.D;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.G;
        if (i >= 0) {
            return i + this.M + this.O + this.P + this.R;
        }
        wh3 wh3Var = this.L;
        int d = wh3Var != null ? wh3Var.d() : 0;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + d, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.z;
    }

    public CharSequence getSubtitle() {
        if (this.v) {
            return this.t.H;
        }
        return null;
    }

    public CharSequence getTitle() {
        if (this.v) {
            return this.s.H;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.K;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.s.W;
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.s.G;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof u7) {
            u7 u7Var = (u7) parent;
            if (this.K == 1) {
                u7Var.setLiftOnScroll(false);
            }
            setFitsSystemWindows(u7Var.getFitsSystemWindows());
            if (this.H == null) {
                this.H = new rs(this);
            }
            u7Var.a(this.H);
            requestApplyInsets();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ps psVar = this.s;
        psVar.k(configuration);
        if (this.J != configuration.orientation && this.Q && psVar.b == 1.0f) {
            ViewParent parent = getParent();
            if (parent instanceof u7) {
                u7 u7Var = (u7) parent;
                if (u7Var.getPendingAction() == 0) {
                    u7Var.setPendingAction(2);
                }
            }
        }
        this.J = configuration.orientation;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        rs rsVar = this.H;
        if (rsVar != null && (parent instanceof u7) && (arrayList = ((u7) parent).o) != null) {
            arrayList.remove(rsVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wh3 wh3Var = this.L;
        if (wh3Var != null) {
            int d = wh3Var.d();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < d) {
                    WeakHashMap weakHashMap = tc3.a;
                    childAt.offsetTopAndBottom(d);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            ge3 b = b(getChildAt(i6));
            View view = b.a;
            b.b = view.getTop();
            b.c = view.getLeft();
        }
        e(false, i, i2, i3, i4);
        f();
        d();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            b(getChildAt(i7)).a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r10, int r11) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.y;
        if (drawable != null) {
            ViewGroup viewGroup = this.j;
            if (this.K == 1 && viewGroup != null && this.v) {
                i2 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i, i2);
        }
    }

    public void setCollapsedSubtitleTextAppearance(int i) {
        this.t.q(i);
    }

    public void setCollapsedSubtitleTextColor(int i) {
        setCollapsedSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedSubtitleTextColor(ColorStateList colorStateList) {
        this.t.r(colorStateList);
    }

    public void setCollapsedSubtitleTextSize(float f) {
        ps psVar = this.t;
        if (psVar.n != f) {
            psVar.n = f;
            psVar.l(false);
        }
    }

    public void setCollapsedSubtitleTypeface(Typeface typeface) {
        ps psVar = this.t;
        if (psVar.t(typeface)) {
            psVar.l(false);
        }
    }

    public void setCollapsedTitleGravity(int i) {
        this.s.s(i);
        this.t.s(i);
    }

    public void setCollapsedTitleTextAppearance(int i) {
        this.s.q(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.s.r(colorStateList);
    }

    public void setCollapsedTitleTextSize(float f) {
        ps psVar = this.s;
        if (psVar.n != f) {
            psVar.n = f;
            psVar.l(false);
        }
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        ps psVar = this.s;
        if (psVar.t(typeface)) {
            psVar.l(false);
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.y;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.y = mutate;
            if (mutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.j;
                if (this.K == 1 && viewGroup != null && this.v) {
                    height = viewGroup.getBottom();
                }
                mutate.setBounds(0, 0, width, height);
                this.y.setCallback(this);
                this.y.setAlpha(this.A);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(getContext().getDrawable(i));
    }

    public void setExpandedSubtitleColor(int i) {
        setExpandedSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedSubtitleTextAppearance(int i) {
        this.t.w(i);
    }

    public void setExpandedSubtitleTextColor(ColorStateList colorStateList) {
        ps psVar = this.t;
        if (psVar.o != colorStateList) {
            psVar.o = colorStateList;
            psVar.l(false);
        }
    }

    public void setExpandedSubtitleTextSize(float f) {
        this.t.y(f);
    }

    public void setExpandedSubtitleTypeface(Typeface typeface) {
        ps psVar = this.t;
        if (psVar.z(typeface)) {
            psVar.l(false);
        }
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.s.x(i);
        this.t.x(i);
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.p = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.o = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.m = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.n = i;
        requestLayout();
    }

    public void setExpandedTitleSpacing(int i) {
        this.q = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.s.w(i);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        ps psVar = this.s;
        if (psVar.o != colorStateList) {
            psVar.o = colorStateList;
            psVar.l(false);
        }
    }

    public void setExpandedTitleTextSize(float f) {
        this.s.y(f);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        ps psVar = this.s;
        if (psVar.z(typeface)) {
            psVar.l(false);
        }
    }

    public void setExtraMultilineHeightEnabled(boolean z) {
        this.Q = z;
    }

    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.N = z;
    }

    public void setHyphenationFrequency(int i) {
        this.s.s0 = i;
    }

    public void setLineSpacingAdd(float f) {
        this.s.q0 = f;
    }

    public void setLineSpacingMultiplier(float f) {
        this.s.r0 = f;
    }

    public void setMaxLines(int i) {
        this.s.v(i);
        this.t.v(i);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.s.K = z;
    }

    public void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.A) {
            if (this.y != null && (viewGroup = this.j) != null) {
                viewGroup.postInvalidateOnAnimation();
            }
            this.A = i;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.D = j;
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.G != i) {
            this.G = i;
            d();
        }
    }

    public void setScrimsShown(boolean z) {
        boolean z2 = isLaidOut() && !isInEditMode();
        if (this.B != z) {
            if (z2) {
                int i = z ? 255 : 0;
                a();
                ValueAnimator valueAnimator = this.C;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.C = valueAnimator2;
                    valueAnimator2.setInterpolator(i > this.A ? this.E : this.F);
                    this.C.addUpdateListener(new wi(1, this));
                } else if (valueAnimator.isRunning()) {
                    this.C.cancel();
                }
                this.C.setDuration(this.D);
                this.C.setIntValues(this.A, i);
                this.C.start();
            } else {
                setScrimAlpha(z ? 255 : 0);
            }
            this.B = z;
        }
    }

    public void setStaticLayoutBuilderConfigurer(ss ssVar) {
        ps psVar = this.s;
        psVar.getClass();
        if (ssVar != null) {
            psVar.l(true);
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.z;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.z = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.z.setState(getDrawableState());
                }
                this.z.setLayoutDirection(getLayoutDirection());
                this.z.setVisible(getVisibility() == 0, false);
                this.z.setCallback(this);
                this.z.setAlpha(this.A);
            }
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(getContext().getDrawable(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.t.B(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.s.B(charSequence);
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i) {
        this.K = i;
        boolean z = i == 1;
        this.s.c = z;
        this.t.c = z;
        ViewParent parent = getParent();
        if (parent instanceof u7) {
            u7 u7Var = (u7) parent;
            if (this.K == 1) {
                u7Var.setLiftOnScroll(false);
            }
        }
        if (z && this.y == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        ps psVar = this.s;
        psVar.G = truncateAt;
        psVar.l(false);
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.v) {
            this.v = z;
            setContentDescription(getTitle());
            c();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        ps psVar = this.s;
        psVar.W = timeInterpolator;
        psVar.l(false);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.z;
        if (drawable != null && drawable.isVisible() != z) {
            this.z.setVisible(z, false);
        }
        Drawable drawable2 = this.y;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.y.setVisible(z, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.y || drawable == this.z;
    }
}
