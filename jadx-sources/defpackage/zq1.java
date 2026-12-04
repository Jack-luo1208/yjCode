package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.StateSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.BaselineLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class zq1 extends FrameLayout implements cr1 {
    public static final int[] q0 = {R.attr.state_checked};
    public static final nb0 r0;
    public static final yq1 s0;
    public final ImageView A;
    public final BaselineLayout B;
    public final TextView C;
    public final TextView D;
    public final BaselineLayout E;
    public final TextView F;
    public final TextView G;
    public BaselineLayout H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public ColorStateList N;
    public boolean O;
    public lm1 P;
    public ColorStateList Q;
    public Drawable R;
    public Drawable S;
    public ValueAnimator T;
    public nb0 U;
    public float V;
    public boolean W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public boolean e0;
    public int f0;
    public int g0;
    public boolean h;
    public df h0;
    public ColorStateList i;
    public int i0;
    public Drawable j;
    public int j0;
    public int k;
    public int k0;
    public int l;
    public boolean l0;
    public int m;
    public boolean m0;
    public int n;
    public boolean n0;
    public float o;
    public boolean o0;
    public float p;
    public Rect p0;
    public float q;
    public float r;
    public float s;
    public float t;
    public int u;
    public boolean v;
    public final LinearLayout w;
    public final LinearLayout x;
    public final View y;
    public final FrameLayout z;

    static {
        int i = 23;
        r0 = new nb0(i);
        s0 = new yq1(i);
    }

    public zq1(Context context) {
        super(context);
        this.h = false;
        this.I = -1;
        this.J = 0;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.O = false;
        this.U = r0;
        this.V = 0.0f;
        this.W = false;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = -2;
        this.d0 = 0;
        this.e0 = false;
        this.f0 = 0;
        this.g0 = 0;
        this.j0 = 0;
        this.k0 = 49;
        this.l0 = false;
        this.m0 = false;
        this.n0 = false;
        this.o0 = false;
        this.p0 = new Rect();
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.w = (LinearLayout) findViewById(ai.workbuddy.mobile.R.id.navigation_bar_item_content_container);
        LinearLayout linearLayout = (LinearLayout) findViewById(ai.workbuddy.mobile.R.id.navigation_bar_item_inner_content_container);
        this.x = linearLayout;
        this.y = findViewById(ai.workbuddy.mobile.R.id.navigation_bar_item_active_indicator_view);
        this.z = (FrameLayout) findViewById(ai.workbuddy.mobile.R.id.navigation_bar_item_icon_container);
        this.A = (ImageView) findViewById(ai.workbuddy.mobile.R.id.navigation_bar_item_icon_view);
        BaselineLayout baselineLayout = (BaselineLayout) findViewById(ai.workbuddy.mobile.R.id.navigation_bar_item_labels_group);
        this.B = baselineLayout;
        TextView textView = (TextView) findViewById(ai.workbuddy.mobile.R.id.navigation_bar_item_small_label_view);
        this.C = textView;
        TextView textView2 = (TextView) findViewById(ai.workbuddy.mobile.R.id.navigation_bar_item_large_label_view);
        this.D = textView2;
        float dimension = getResources().getDimension(ai.workbuddy.mobile.R.dimen.default_navigation_text_size);
        float dimension2 = getResources().getDimension(ai.workbuddy.mobile.R.dimen.default_navigation_active_text_size);
        BaselineLayout baselineLayout2 = new BaselineLayout(getContext(), null, 0);
        baselineLayout2.h = -1;
        this.E = baselineLayout2;
        baselineLayout2.setVisibility(8);
        this.E.setDuplicateParentStateEnabled(true);
        this.E.setMeasurePaddingFromBaseline(this.n0);
        TextView textView3 = new TextView(getContext());
        this.F = textView3;
        textView3.setMaxLines(1);
        TextView textView4 = this.F;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.F.setDuplicateParentStateEnabled(true);
        this.F.setIncludeFontPadding(false);
        this.F.setGravity(16);
        this.F.setTextSize(dimension);
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setMaxLines(1);
        this.G.setEllipsize(truncateAt);
        this.G.setDuplicateParentStateEnabled(true);
        this.G.setVisibility(4);
        this.G.setIncludeFontPadding(false);
        this.G.setGravity(16);
        this.G.setTextSize(dimension2);
        this.E.addView(this.F);
        this.E.addView(this.G);
        this.H = baselineLayout;
        setBackgroundResource(getItemBackgroundResId());
        this.k = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.l = baselineLayout.getPaddingBottom();
        this.m = 0;
        this.n = 0;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        this.F.setImportantForAccessibility(2);
        this.G.setImportantForAccessibility(2);
        setFocusable(true);
        a();
        this.d0 = getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.m3_navigation_item_expanded_active_indicator_height_default);
        linearLayout.addOnLayoutChangeListener(new go(1, (ri) this));
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < indexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof zq1) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconWidth() {
        df dfVar = this.h0;
        int minimumWidth = dfVar == null ? 0 : dfVar.getMinimumWidth() - this.h0.l.b.D.intValue();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.z.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.A.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void i(int i, int i2, int i3, View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i2;
        layoutParams.gravity = i3;
        view.setLayoutParams(layoutParams);
    }

    private void setLabelPivots(TextView textView) {
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
    }

    public final void a() {
        float textSize = this.C.getTextSize();
        float textSize2 = this.D.getTextSize();
        this.o = textSize - textSize2;
        this.p = (textSize2 * 1.0f) / textSize;
        this.q = (textSize * 1.0f) / textSize2;
        float textSize3 = this.F.getTextSize();
        float textSize4 = this.G.getTextSize();
        this.r = textSize3 - textSize4;
        this.s = (textSize4 * 1.0f) / textSize3;
        this.t = (textSize3 * 1.0f) / textSize4;
    }

    public final void b() {
        Drawable drawable = this.j;
        RippleDrawable rippleDrawable = null;
        boolean z = true;
        if (this.i != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.W && getActiveIndicatorDrawable() != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(rj2.b(this.i), null, activeIndicatorDrawable);
                z = false;
            } else if (drawable == null) {
                ColorStateList colorStateList = this.i;
                int[] iArr = rj2.d;
                int a = rj2.a(colorStateList, rj2.c);
                int[] iArr2 = rj2.b;
                drawable = new RippleDrawable(new ColorStateList(new int[][]{iArr, iArr2, StateSet.NOTHING}, new int[]{a, rj2.a(colorStateList, iArr2), rj2.a(colorStateList, rj2.a)}), null, null);
            }
        }
        FrameLayout frameLayout = this.z;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setForeground(rippleDrawable);
        setBackground(drawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z);
        }
    }

    @Override // defpackage.zm1
    public final void c(lm1 lm1Var) {
        this.P = lm1Var;
        setCheckable(lm1Var.isCheckable());
        setChecked(lm1Var.isChecked());
        setEnabled(lm1Var.isEnabled());
        setIcon(lm1Var.getIcon());
        setTitle(lm1Var.e);
        setId(lm1Var.a);
        if (!TextUtils.isEmpty(lm1Var.q)) {
            setContentDescription(lm1Var.q);
        }
        m83.Z(this, !TextUtils.isEmpty(lm1Var.r) ? lm1Var.r : lm1Var.e);
        m();
        this.h = true;
    }

    public final void d(float f, float f2) {
        nb0 nb0Var = this.U;
        nb0Var.getClass();
        float a = c6.a(0.4f, 1.0f, f);
        View view = this.y;
        view.setScaleX(a);
        view.setScaleY(nb0Var.g(f));
        view.setAlpha(c6.b(0.0f, 1.0f, f2 == 0.0f ? 0.8f : 0.0f, f2 == 0.0f ? 1.0f : 0.2f, f));
        this.V = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.W) {
            this.z.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        int i = this.A.getLayoutParams().width > 0 ? this.n : 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.E.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
            layoutParams.leftMargin = getLayoutDirection() != 1 ? i : 0;
        }
    }

    public final void f(TextView textView, TextView textView2, float f, float f2) {
        i(this.i0 == 0 ? (int) (this.k + f2) : 0, 0, this.k0, this.w);
        int i = this.i0;
        i(i == 0 ? 0 : this.p0.top, i == 0 ? 0 : this.p0.bottom, i == 0 ? 17 : 8388627, this.x);
        int i2 = this.l;
        BaselineLayout baselineLayout = this.B;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), i2);
        this.H.setVisibility(0);
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        textView.setVisibility(0);
        textView2.setScaleX(f);
        textView2.setScaleY(f);
        textView2.setVisibility(4);
    }

    public final void g() {
        int i = this.k;
        i(i, i, this.i0 == 0 ? 17 : this.k0, this.w);
        i(0, 0, 17, this.x);
        BaselineLayout baselineLayout = this.B;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), 0);
        this.H.setVisibility(8);
    }

    public Drawable getActiveIndicatorDrawable() {
        return this.y.getBackground();
    }

    public df getBadge() {
        return this.h0;
    }

    public BaselineLayout getExpandedLabelGroup() {
        return this.E;
    }

    public int getItemBackgroundResId() {
        return ai.workbuddy.mobile.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // defpackage.zm1
    public lm1 getItemData() {
        return this.P;
    }

    public int getItemDefaultMarginResId() {
        return ai.workbuddy.mobile.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.I;
    }

    public BaselineLayout getLabelGroup() {
        return this.B;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        LinearLayout linearLayout = this.w;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        return linearLayout.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        if (this.i0 == 1) {
            LinearLayout linearLayout = this.x;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            return linearLayout.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        }
        BaselineLayout baselineLayout = this.B;
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) baselineLayout.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), baselineLayout.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(android.widget.TextView r4, int r5) {
        /*
            r3 = this;
            boolean r3 = r3.o0
            if (r3 == 0) goto L8
            r4.setTextAppearance(r5)
            return
        L8:
            r4.setTextAppearance(r5)
            android.content.Context r3 = r4.getContext()
            r0 = 0
            if (r5 != 0) goto L13
            goto L27
        L13:
            int[] r1 = defpackage.b42.x
            android.content.res.TypedArray r5 = r3.obtainStyledAttributes(r5, r1)
            android.util.TypedValue r1 = new android.util.TypedValue
            r1.<init>()
            boolean r2 = r5.getValue(r0, r1)
            r5.recycle()
            if (r2 != 0) goto L29
        L27:
            r3 = r0
            goto L52
        L29:
            int r5 = r1.getComplexUnit()
            int r1 = r1.data
            r2 = 2
            if (r5 != r2) goto L46
            float r5 = android.util.TypedValue.complexToFloat(r1)
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            float r5 = r5 * r3
            int r3 = java.lang.Math.round(r5)
            goto L52
        L46:
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = android.util.TypedValue.complexToDimensionPixelSize(r1, r3)
        L52:
            if (r3 == 0) goto L58
            float r3 = (float) r3
            r4.setTextSize(r0, r3)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq1.h(android.widget.TextView, int):void");
    }

    public final void j(View view) {
        if (this.h0 != null) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                df dfVar = this.h0;
                if (dfVar != null) {
                    if (dfVar.d() != null) {
                        dfVar.d().setForeground(null);
                    } else {
                        view.getOverlay().remove(dfVar);
                    }
                }
            }
            this.h0 = null;
        }
    }

    public final void k(int i) {
        if (i > 0 || getVisibility() != 0) {
            int min = Math.min(this.a0, i - (this.f0 * 2));
            int i2 = this.b0;
            if (this.i0 == 1) {
                int i3 = i - (this.g0 * 2);
                int i4 = this.c0;
                if (i4 != -1) {
                    i3 = i4 == -2 ? this.w.getMeasuredWidth() : Math.min(i4, i3);
                }
                min = i3;
                i2 = Math.max(this.d0, this.x.getMeasuredHeight());
            }
            View view = this.y;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (this.e0 && this.u == 2) {
                i2 = min;
            }
            layoutParams.height = i2;
            layoutParams.width = Math.max(0, min);
            view.setLayoutParams(layoutParams);
        }
    }

    public final void l(TextView textView, int i) {
        if (textView == null) {
            return;
        }
        h(textView, i);
        a();
        textView.setMinimumHeight(f00.N(textView.getContext(), i));
        ColorStateList colorStateList = this.N;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.D;
        textView2.setTypeface(textView2.getTypeface(), this.O ? 1 : 0);
        TextView textView3 = this.G;
        textView3.setTypeface(textView3.getTypeface(), this.O ? 1 : 0);
    }

    public final void m() {
        lm1 lm1Var = this.P;
        if (lm1Var != null) {
            setVisibility((!lm1Var.isVisible() || (!this.l0 && this.m0)) ? 8 : 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        lm1 lm1Var = this.P;
        if (lm1Var != null && lm1Var.isCheckable() && this.P.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, q0);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        df dfVar = this.h0;
        if (dfVar != null && dfVar.isVisible()) {
            lm1 lm1Var = this.P;
            CharSequence charSequence = lm1Var.e;
            if (!TextUtils.isEmpty(lm1Var.q)) {
                charSequence = this.P.q;
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) charSequence);
            sb.append(", ");
            df dfVar2 = this.h0;
            ff ffVar = dfVar2.l;
            Object obj = null;
            if (dfVar2.isVisible()) {
                boolean a = ffVar.a();
                ef efVar = ffVar.b;
                if (a) {
                    obj = efVar.v;
                    if (obj == null) {
                        obj = dfVar2.l.b.q;
                    }
                } else if (!dfVar2.g()) {
                    obj = efVar.w;
                } else if (efVar.x != 0 && (context = (Context) dfVar2.h.get()) != null) {
                    if (dfVar2.o != -2) {
                        int e = dfVar2.e();
                        int i = dfVar2.o;
                        if (e > i) {
                            obj = context.getString(efVar.y, Integer.valueOf(i));
                        }
                    }
                    obj = context.getResources().getQuantityString(efVar.x, dfVar2.e(), Integer.valueOf(dfVar2.e()));
                }
            }
            sb.append(obj);
            accessibilityNodeInfo.setContentDescription(sb.toString());
        }
        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) u1.g.a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(ai.workbuddy.mobile.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new sm(i, 3, this));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        this.y.setBackground(drawable);
        b();
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.W = z;
        b();
        this.y.setVisibility(z ? 0 : 8);
        requestLayout();
    }

    public void setActiveIndicatorExpandedHeight(int i) {
        this.d0 = i;
        k(getWidth());
    }

    public void setActiveIndicatorExpandedMarginHorizontal(int i) {
        this.g0 = i;
        if (this.i0 == 1) {
            setPadding(i, 0, i, 0);
        }
        k(getWidth());
    }

    public void setActiveIndicatorExpandedPadding(Rect rect) {
        this.p0 = rect;
    }

    public void setActiveIndicatorExpandedWidth(int i) {
        this.c0 = i;
        k(getWidth());
    }

    public void setActiveIndicatorHeight(int i) {
        this.b0 = i;
        k(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i) {
        if (this.m != i) {
            this.m = i;
            ((LinearLayout.LayoutParams) this.B.getLayoutParams()).topMargin = i;
            BaselineLayout baselineLayout = this.E;
            if (baselineLayout.getLayoutParams() != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) baselineLayout.getLayoutParams();
                layoutParams.rightMargin = getLayoutDirection() == 1 ? i : 0;
                if (getLayoutDirection() == 1) {
                    i = 0;
                }
                layoutParams.leftMargin = i;
                requestLayout();
            }
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i) {
        this.f0 = i;
        k(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.e0 = z;
    }

    public void setActiveIndicatorWidth(int i) {
        this.a0 = i;
        k(getWidth());
    }

    public void setBadge(df dfVar) {
        df dfVar2 = this.h0;
        if (dfVar2 == dfVar) {
            return;
        }
        ImageView imageView = this.A;
        if (dfVar2 != null && imageView != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            j(imageView);
        }
        this.h0 = dfVar;
        int i = this.j0;
        ff ffVar = dfVar.l;
        if (ffVar.l != i) {
            ffVar.l = i;
            dfVar.l();
        }
        if (imageView == null || this.h0 == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        df dfVar3 = this.h0;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        dfVar3.setBounds(rect);
        dfVar3.k(imageView, null);
        if (dfVar3.d() != null) {
            dfVar3.d().setForeground(dfVar3);
        } else {
            imageView.getOverlay().add(dfVar3);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    public void setChecked(boolean z) {
        TextView textView = this.D;
        setLabelPivots(textView);
        TextView textView2 = this.C;
        setLabelPivots(textView2);
        TextView textView3 = this.G;
        setLabelPivots(textView3);
        TextView textView4 = this.F;
        setLabelPivots(textView4);
        float f = z ? 1.0f : 0.0f;
        if (this.W && this.h && isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.T = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V, f);
            this.T = ofFloat;
            ofFloat.addUpdateListener(new xq1(this, f));
            this.T.setInterpolator(ij.W(getContext(), ai.workbuddy.mobile.R.attr.motionEasingEmphasizedInterpolator, c6.b));
            this.T.setDuration(ij.V(getContext(), ai.workbuddy.mobile.R.attr.motionDurationLong2, getResources().getInteger(ai.workbuddy.mobile.R.integer.material_motion_duration_long_1)));
            this.T.start();
        } else {
            d(f, f);
        }
        float f2 = this.o;
        float f3 = this.p;
        float f4 = this.q;
        if (this.i0 == 1) {
            f2 = this.r;
            f3 = this.s;
            f4 = this.t;
            textView = textView3;
            textView2 = textView4;
        }
        int i = this.u;
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        g();
                    }
                } else if (z) {
                    f(textView, textView2, f3, f2);
                } else {
                    f(textView2, textView, f4, 0.0f);
                }
            } else if (z) {
                f(textView, textView2, f3, 0.0f);
            } else {
                g();
            }
        } else if (this.v) {
            if (z) {
                f(textView, textView2, f3, 0.0f);
            } else {
                g();
            }
        } else if (z) {
            f(textView, textView2, f3, f2);
        } else {
            f(textView2, textView, f4, 0.0f);
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.C.setEnabled(z);
        this.D.setEnabled(z);
        this.F.setEnabled(z);
        this.G.setEnabled(z);
        this.A.setEnabled(z);
    }

    @Override // defpackage.cr1
    public void setExpanded(boolean z) {
        this.l0 = z;
        m();
    }

    public void setHorizontalTextAppearanceActive(int i) {
        this.L = i;
        if (i == 0) {
            i = this.J;
        }
        l(this.G, i);
    }

    public void setHorizontalTextAppearanceInactive(int i) {
        this.M = i;
        if (i == 0) {
            i = this.K;
        }
        TextView textView = this.F;
        if (textView == null) {
            return;
        }
        h(textView, i);
        a();
        textView.setMinimumHeight(f00.N(textView.getContext(), i));
        ColorStateList colorStateList = this.N;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.R) {
            return;
        }
        this.R = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.S = drawable;
            ColorStateList colorStateList = this.Q;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.A.setImageDrawable(drawable);
    }

    public void setIconLabelHorizontalSpacing(int i) {
        if (this.n != i) {
            this.n = i;
            e();
            requestLayout();
        }
    }

    public void setIconSize(int i) {
        ImageView imageView = this.A;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        imageView.setLayoutParams(layoutParams);
        e();
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.Q = colorStateList;
        if (this.P == null || (drawable = this.S) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.S.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : getContext().getDrawable(i));
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.j = drawable;
        b();
    }

    public void setItemGravity(int i) {
        this.k0 = i;
        requestLayout();
    }

    public void setItemIconGravity(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.i0 != i) {
            this.i0 = i;
            this.j0 = 0;
            BaselineLayout baselineLayout = this.B;
            this.H = baselineLayout;
            BaselineLayout baselineLayout2 = this.E;
            LinearLayout linearLayout = this.x;
            int i8 = 8;
            if (i == 1) {
                if (baselineLayout2.getParent() == null) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    linearLayout.addView(baselineLayout2, layoutParams);
                    e();
                }
                Rect rect = this.p0;
                int i9 = rect.left;
                int i10 = rect.right;
                int i11 = rect.top;
                i2 = rect.bottom;
                this.j0 = 1;
                int i12 = this.g0;
                this.H = baselineLayout2;
                i6 = i11;
                i5 = i10;
                i4 = i9;
                i3 = i12;
                i7 = 0;
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 8;
                i8 = 0;
            }
            baselineLayout.setVisibility(i8);
            baselineLayout2.setVisibility(i7);
            ((FrameLayout.LayoutParams) this.w.getLayoutParams()).gravity = this.k0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams2.leftMargin = i4;
            layoutParams2.rightMargin = i5;
            layoutParams2.topMargin = i6;
            layoutParams2.bottomMargin = i2;
            setPadding(i3, 0, i3, 0);
            k(getWidth());
            b();
        }
    }

    public void setItemPaddingBottom(int i) {
        if (this.l != i) {
            this.l = i;
            lm1 lm1Var = this.P;
            if (lm1Var != null) {
                setChecked(lm1Var.isChecked());
            }
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.k != i) {
            this.k = i;
            lm1 lm1Var = this.P;
            if (lm1Var != null) {
                setChecked(lm1Var.isChecked());
            }
        }
    }

    public void setItemPosition(int i) {
        this.I = i;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.i = colorStateList;
        b();
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.o0 = z;
        setTextAppearanceActive(this.J);
        setTextAppearanceInactive(this.K);
        setHorizontalTextAppearanceActive(this.L);
        setHorizontalTextAppearanceInactive(this.M);
    }

    public void setLabelMaxLines(int i) {
        TextView textView = this.C;
        textView.setMaxLines(i);
        TextView textView2 = this.D;
        textView2.setMaxLines(i);
        this.F.setMaxLines(i);
        this.G.setMaxLines(i);
        if (Build.VERSION.SDK_INT > 34) {
            textView.setGravity(17);
            textView2.setGravity(17);
        } else if (i > 1) {
            textView.setEllipsize(null);
            textView2.setEllipsize(null);
            textView.setGravity(17);
            textView2.setGravity(17);
        } else {
            textView.setGravity(16);
            textView2.setGravity(16);
        }
        requestLayout();
    }

    public void setLabelVisibilityMode(int i) {
        if (this.u != i) {
            this.u = i;
            if (this.e0 && i == 2) {
                this.U = s0;
            } else {
                this.U = r0;
            }
            k(getWidth());
            lm1 lm1Var = this.P;
            if (lm1Var != null) {
                setChecked(lm1Var.isChecked());
            }
        }
    }

    public void setMeasureBottomPaddingFromLabelBaseline(boolean z) {
        this.n0 = z;
        this.B.setMeasurePaddingFromBaseline(z);
        this.C.setIncludeFontPadding(z);
        this.D.setIncludeFontPadding(z);
        this.E.setMeasurePaddingFromBaseline(z);
        this.F.setIncludeFontPadding(z);
        this.G.setIncludeFontPadding(z);
        requestLayout();
    }

    @Override // defpackage.cr1
    public void setOnlyShowWhenExpanded(boolean z) {
        this.m0 = z;
        m();
    }

    public void setShifting(boolean z) {
        if (this.v != z) {
            this.v = z;
            lm1 lm1Var = this.P;
            if (lm1Var != null) {
                setChecked(lm1Var.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i) {
        this.J = i;
        l(this.D, i);
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z) {
        this.O = z;
        setTextAppearanceActive(this.J);
        setHorizontalTextAppearanceActive(this.L);
        TextView textView = this.D;
        textView.setTypeface(textView.getTypeface(), this.O ? 1 : 0);
        TextView textView2 = this.G;
        textView2.setTypeface(textView2.getTypeface(), this.O ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i) {
        this.K = i;
        TextView textView = this.C;
        if (textView == null) {
            return;
        }
        h(textView, i);
        a();
        textView.setMinimumHeight(f00.N(textView.getContext(), i));
        ColorStateList colorStateList = this.N;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.N = colorStateList;
        if (colorStateList != null) {
            this.C.setTextColor(colorStateList);
            this.D.setTextColor(colorStateList);
            this.F.setTextColor(colorStateList);
            this.G.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.C.setText(charSequence);
        this.D.setText(charSequence);
        this.F.setText(charSequence);
        this.G.setText(charSequence);
        lm1 lm1Var = this.P;
        if (lm1Var == null || TextUtils.isEmpty(lm1Var.q)) {
            setContentDescription(charSequence);
        }
        lm1 lm1Var2 = this.P;
        if (lm1Var2 != null && !TextUtils.isEmpty(lm1Var2.r)) {
            charSequence = this.P.r;
        }
        m83.Z(this, charSequence);
    }
}
