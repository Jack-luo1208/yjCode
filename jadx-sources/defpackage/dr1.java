package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class dr1 extends ViewGroup implements an1 {
    public static final int[] g0 = {R.attr.state_checked};
    public static final int[] h0 = {-16842910};
    public ColorStateList A;
    public int B;
    public final SparseArray C;
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public vq2 P;
    public boolean Q;
    public ColorStateList R;
    public fr1 S;
    public br1 T;
    public boolean U;
    public boolean V;
    public int W;
    public int a0;
    public boolean b0;
    public MenuItem c0;
    public int d0;
    public boolean e0;
    public final Rect f0;
    public final ne h;
    public final n2 i;
    public my1 j;
    public final SparseArray k;
    public int l;
    public int m;
    public cr1[] n;
    public int o;
    public int p;
    public ColorStateList q;
    public int r;
    public ColorStateList s;
    public final ColorStateList t;
    public int u;
    public int v;
    public int w;
    public int x;
    public boolean y;
    public Drawable z;

    public dr1(Context context) {
        super(context);
        this.k = new SparseArray();
        this.o = -1;
        this.p = -1;
        this.C = new SparseArray();
        this.D = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
        this.O = 49;
        this.Q = false;
        this.W = 1;
        this.a0 = 0;
        this.c0 = null;
        this.d0 = 7;
        this.e0 = false;
        this.f0 = new Rect();
        this.t = c();
        if (isInEditMode()) {
            this.h = null;
        } else {
            ne neVar = new ne();
            this.h = neVar;
            neVar.T(0);
            neVar.o();
            neVar.H(ij.V(getContext(), ai.workbuddy.mobile.R.attr.motionDurationMedium4, getResources().getInteger(ai.workbuddy.mobile.R.integer.material_motion_duration_long_1)));
            neVar.J(ij.W(getContext(), ai.workbuddy.mobile.R.attr.motionEasingStandard, c6.b));
            neVar.P(new n23());
        }
        this.i = new n2(4, (si) this);
        setImportantForAccessibility(1);
    }

    private int getCollapsedVisibleItemCount() {
        return Math.min(this.d0, this.T.e);
    }

    private zq1 getNewItem() {
        my1 my1Var = this.j;
        zq1 zq1Var = my1Var != null ? (zq1) my1Var.b() : null;
        return zq1Var == null ? new ri(getContext()) : zq1Var;
    }

    private void setBadgeIfNeeded(zq1 zq1Var) {
        df dfVar;
        int id = zq1Var.getId();
        if (id == -1 || (dfVar = (df) this.C.get(id)) == null) {
            return;
        }
        zq1Var.setBadge(dfVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        zq1 zq1Var;
        removeAllViews();
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null && this.j != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    zq1 zq1Var2 = (zq1) cr1Var;
                    this.j.a(zq1Var2);
                    zq1Var2.j(zq1Var2.A);
                    zq1Var2.P = null;
                    zq1Var2.V = 0.0f;
                    zq1Var2.h = false;
                }
            }
        }
        this.S.i = true;
        this.T.b();
        this.S.i = false;
        int i = this.T.c;
        if (i == 0) {
            this.o = 0;
            this.p = 0;
            this.n = null;
            this.j = null;
            return;
        }
        if (this.j == null || this.a0 != i) {
            this.a0 = i;
            this.j = new my1(i);
        }
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < this.T.b.size(); i2++) {
            hashSet.add(Integer.valueOf(this.T.a(i2).getItemId()));
        }
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.C;
            if (i3 >= sparseArray.size()) {
                break;
            }
            int keyAt = sparseArray.keyAt(i3);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                sparseArray.delete(keyAt);
            }
            i3++;
        }
        int size = this.T.b.size();
        this.n = new cr1[size];
        int i4 = this.l;
        boolean z = i4 != -1 ? i4 == 0 : getCurrentVisibleContentItemCount() > 3;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            MenuItem a = this.T.a(i7);
            boolean z2 = a instanceof p80;
            if (z2) {
                Context context = getContext();
                wq1 wq1Var = new wq1(context);
                LayoutInflater.from(context).inflate(ai.workbuddy.mobile.R.layout.m3_navigation_menu_divider, (ViewGroup) wq1Var, true);
                wq1Var.a();
                wq1Var.setOnlyShowWhenExpanded(true);
                wq1Var.setDividersEnabled(this.e0);
                zq1Var = wq1Var;
            } else if (a.hasSubMenu()) {
                if (i5 > 0) {
                    ya.i("Only one layer of submenu is supported; a submenu inside a submenu is not supported by the Navigation Bar.");
                    return;
                }
                gr1 gr1Var = new gr1(getContext());
                int i8 = this.x;
                if (i8 == 0) {
                    i8 = this.v;
                }
                gr1Var.setTextAppearance(i8);
                gr1Var.setTextColor(this.s);
                gr1Var.setOnlyShowWhenExpanded(true);
                gr1Var.c((lm1) a);
                i5 = a.getSubMenu().size();
                zq1Var = gr1Var;
            } else if (i5 > 0) {
                i5--;
                zq1Var = e(i7, (lm1) a, z, true);
            } else {
                lm1 lm1Var = (lm1) a;
                boolean z3 = i6 >= this.d0;
                i6++;
                zq1Var = e(i7, lm1Var, z, z3);
            }
            if (!z2 && a.isCheckable() && this.p == -1) {
                this.p = i7;
            }
            this.n[i7] = zq1Var;
            addView(zq1Var);
        }
        int min = Math.min(size - 1, this.p);
        this.p = min;
        setCheckedItem(this.n[min].getItemData());
    }

    @Override // defpackage.an1
    public final void b(hm1 hm1Var) {
        this.T = new br1(hm1Var);
    }

    public final ColorStateList c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList r = ij.r(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(ai.workbuddy.mobile.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i = typedValue.data;
        int defaultColor = r.getDefaultColor();
        int[] iArr = g0;
        int[] iArr2 = ViewGroup.EMPTY_STATE_SET;
        int[] iArr3 = h0;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{r.getColorForState(iArr3, defaultColor), i, defaultColor});
    }

    public final zk1 d() {
        if (this.P == null || this.R == null) {
            return null;
        }
        zk1 zk1Var = new zk1(this.P);
        zk1Var.o(this.R);
        return zk1Var;
    }

    public final zq1 e(int i, lm1 lm1Var, boolean z, boolean z2) {
        this.S.i = true;
        lm1Var.setCheckable(true);
        this.S.i = false;
        zq1 newItem = getNewItem();
        newItem.setShifting(z);
        newItem.setLabelMaxLines(this.W);
        newItem.setIconTintList(this.q);
        newItem.setIconSize(this.r);
        newItem.setTextColor(this.t);
        newItem.setTextAppearanceInactive(this.u);
        newItem.setTextAppearanceActive(this.v);
        newItem.setHorizontalTextAppearanceInactive(this.w);
        newItem.setHorizontalTextAppearanceActive(this.x);
        newItem.setTextAppearanceActiveBoldEnabled(this.y);
        newItem.setTextColor(this.s);
        int i2 = this.D;
        if (i2 != -1) {
            newItem.setItemPaddingTop(i2);
        }
        int i3 = this.E;
        if (i3 != -1) {
            newItem.setItemPaddingBottom(i3);
        }
        newItem.setMeasureBottomPaddingFromLabelBaseline(this.U);
        newItem.setLabelFontScalingEnabled(this.V);
        int i4 = this.F;
        if (i4 != -1) {
            newItem.setActiveIndicatorLabelPadding(i4);
        }
        int i5 = this.G;
        if (i5 != -1) {
            newItem.setIconLabelHorizontalSpacing(i5);
        }
        newItem.setActiveIndicatorWidth(this.I);
        newItem.setActiveIndicatorHeight(this.J);
        newItem.setActiveIndicatorExpandedWidth(this.K);
        newItem.setActiveIndicatorExpandedHeight(this.L);
        newItem.setActiveIndicatorMarginHorizontal(this.M);
        newItem.setItemGravity(this.O);
        newItem.setActiveIndicatorExpandedPadding(this.f0);
        newItem.setActiveIndicatorExpandedMarginHorizontal(this.N);
        newItem.setActiveIndicatorDrawable(d());
        newItem.setActiveIndicatorResizeable(this.Q);
        newItem.setActiveIndicatorEnabled(this.H);
        Drawable drawable = this.z;
        if (drawable != null) {
            newItem.setItemBackground(drawable);
        } else {
            newItem.setItemBackground(this.B);
        }
        newItem.setItemRippleColor(this.A);
        newItem.setLabelVisibilityMode(this.l);
        newItem.setItemIconGravity(this.m);
        newItem.setOnlyShowWhenExpanded(z2);
        newItem.setExpanded(this.b0);
        newItem.c(lm1Var);
        newItem.setItemPosition(i);
        int i6 = lm1Var.a;
        newItem.setOnTouchListener((View.OnTouchListener) this.k.get(i6));
        newItem.setOnClickListener(this.i);
        int i7 = this.o;
        if (i7 != 0 && i6 == i7) {
            this.p = i;
        }
        setBadgeIfNeeded(newItem);
        return newItem;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.F;
    }

    public SparseArray<df> getBadgeDrawables() {
        return this.C;
    }

    public int getCurrentVisibleContentItemCount() {
        return this.b0 ? this.T.d : getCollapsedVisibleItemCount();
    }

    public int getHorizontalItemTextAppearanceActive() {
        return this.x;
    }

    public int getHorizontalItemTextAppearanceInactive() {
        return this.w;
    }

    public int getIconLabelHorizontalSpacing() {
        return this.G;
    }

    public ColorStateList getIconTintList() {
        return this.q;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.R;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.H;
    }

    public int getItemActiveIndicatorExpandedHeight() {
        return this.L;
    }

    public int getItemActiveIndicatorExpandedMarginHorizontal() {
        return this.N;
    }

    public int getItemActiveIndicatorExpandedWidth() {
        return this.K;
    }

    public int getItemActiveIndicatorHeight() {
        return this.J;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.M;
    }

    public vq2 getItemActiveIndicatorShapeAppearance() {
        return this.P;
    }

    public int getItemActiveIndicatorWidth() {
        return this.I;
    }

    public Drawable getItemBackground() {
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null && cr1VarArr.length > 0) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    return ((zq1) cr1Var).getBackground();
                }
            }
        }
        return this.z;
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.B;
    }

    public int getItemGravity() {
        return this.O;
    }

    public int getItemIconGravity() {
        return this.m;
    }

    public int getItemIconSize() {
        return this.r;
    }

    public int getItemPaddingBottom() {
        return this.E;
    }

    public int getItemPaddingTop() {
        return this.D;
    }

    public ColorStateList getItemRippleColor() {
        return this.A;
    }

    public int getItemTextAppearanceActive() {
        return this.v;
    }

    public int getItemTextAppearanceInactive() {
        return this.u;
    }

    public ColorStateList getItemTextColor() {
        return this.s;
    }

    public int getLabelMaxLines() {
        return this.W;
    }

    public int getLabelVisibilityMode() {
        return this.l;
    }

    public br1 getMenu() {
        return this.T;
    }

    public boolean getScaleLabelTextWithFont() {
        return this.V;
    }

    public int getSelectedItemId() {
        return this.o;
    }

    public int getSelectedItemPosition() {
        return this.p;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, getCurrentVisibleContentItemCount(), false, 1));
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.F = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setActiveIndicatorLabelPadding(i);
                }
            }
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        if (this.c0 == menuItem || !menuItem.isCheckable()) {
            return;
        }
        MenuItem menuItem2 = this.c0;
        if (menuItem2 != null && menuItem2.isChecked()) {
            this.c0.setChecked(false);
        }
        menuItem.setChecked(true);
        this.c0 = menuItem;
    }

    public void setCollapsedMaxItemCount(int i) {
        this.d0 = i;
    }

    public void setExpanded(boolean z) {
        this.b0 = z;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                cr1Var.setExpanded(z);
            }
        }
    }

    public void setHorizontalItemTextAppearanceActive(int i) {
        this.x = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setHorizontalTextAppearanceActive(i);
                }
            }
        }
    }

    public void setHorizontalItemTextAppearanceInactive(int i) {
        this.w = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setHorizontalTextAppearanceInactive(i);
                }
            }
        }
    }

    public void setIconLabelHorizontalSpacing(int i) {
        this.G = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setIconLabelHorizontalSpacing(i);
                }
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.q = colorStateList;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setIconTintList(colorStateList);
                }
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.R = colorStateList;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setActiveIndicatorDrawable(d());
                }
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.H = z;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setActiveIndicatorEnabled(z);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedHeight(int i) {
        this.L = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setActiveIndicatorExpandedHeight(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedMarginHorizontal(int i) {
        this.N = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setActiveIndicatorExpandedMarginHorizontal(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedWidth(int i) {
        this.K = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setActiveIndicatorExpandedWidth(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.J = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setActiveIndicatorHeight(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.M = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setActiveIndicatorMarginHorizontal(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z) {
        this.Q = z;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setActiveIndicatorResizeable(z);
                }
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(vq2 vq2Var) {
        this.P = vq2Var;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setActiveIndicatorDrawable(d());
                }
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.I = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setActiveIndicatorWidth(i);
                }
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.z = drawable;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setItemBackground(drawable);
                }
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.B = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setItemBackground(i);
                }
            }
        }
    }

    public void setItemGravity(int i) {
        this.O = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setItemGravity(i);
                }
            }
        }
    }

    public void setItemIconGravity(int i) {
        this.m = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setItemIconGravity(i);
                }
            }
        }
    }

    public void setItemIconSize(int i) {
        this.r = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setIconSize(i);
                }
            }
        }
    }

    public void setItemPaddingBottom(int i) {
        this.E = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setItemPaddingBottom(this.E);
                }
            }
        }
    }

    public void setItemPaddingTop(int i) {
        this.D = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setItemPaddingTop(i);
                }
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setItemRippleColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.v = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setTextAppearanceActive(i);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.y = z;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setTextAppearanceActiveBoldEnabled(z);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.u = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setTextAppearanceInactive(i);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.s = colorStateList;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setTextColor(colorStateList);
                }
            }
        }
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.V = z;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setLabelFontScalingEnabled(z);
                }
            }
        }
    }

    public void setLabelMaxLines(int i) {
        this.W = i;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setLabelMaxLines(i);
                }
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.l = i;
    }

    public void setMeasurePaddingFromLabelBaseline(boolean z) {
        this.U = z;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof zq1) {
                    ((zq1) cr1Var).setMeasureBottomPaddingFromLabelBaseline(z);
                }
            }
        }
    }

    public void setPresenter(fr1 fr1Var) {
        this.S = fr1Var;
    }

    public void setSubmenuDividersEnabled(boolean z) {
        if (this.e0 == z) {
            return;
        }
        this.e0 = z;
        cr1[] cr1VarArr = this.n;
        if (cr1VarArr != null) {
            for (cr1 cr1Var : cr1VarArr) {
                if (cr1Var instanceof wq1) {
                    ((wq1) cr1Var).setDividersEnabled(z);
                }
            }
        }
    }
}
