package androidx.appcompat.widget;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import defpackage.a5;
import defpackage.b3;
import defpackage.b42;
import defpackage.bq1;
import defpackage.c43;
import defpackage.h9;
import defpackage.hm1;
import defpackage.j9;
import defpackage.lm1;
import defpackage.m83;
import defpackage.n2;
import defpackage.na;
import defpackage.nk2;
import defpackage.np0;
import defpackage.rz;
import defpackage.s33;
import defpackage.t33;
import defpackage.tc3;
import defpackage.te3;
import defpackage.u33;
import defpackage.v33;
import defpackage.w33;
import defpackage.wy2;
import defpackage.x33;
import defpackage.xi;
import defpackage.y33;
import defpackage.z00;
import defpackage.z33;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public nk2 A;
    public int B;
    public int C;
    public final int D;
    public CharSequence E;
    public CharSequence F;
    public ColorStateList G;
    public ColorStateList H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    public final int[] M;
    public final rz N;
    public ArrayList O;
    public x33 P;
    public final t33 Q;
    public c43 R;
    public b3 S;
    public v33 T;
    public xi U;
    public z33 V;
    public boolean W;
    public OnBackInvokedCallback a0;
    public OnBackInvokedDispatcher b0;
    public boolean c0;
    public final a5 d0;
    public ActionMenuView h;
    public na i;
    public na j;
    public h9 k;
    public j9 l;
    public final Drawable m;
    public final CharSequence n;
    public h9 o;
    public View p;
    public Context q;
    public int r;
    public int s;
    public int t;
    public final int u;
    public final int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.D = 8388627;
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new int[2];
        this.N = new rz(new s33(this, 1));
        this.O = new ArrayList();
        this.Q = new t33(this);
        this.d0 = new a5(24, this);
        Context context2 = getContext();
        int[] iArr = b42.y;
        rz O = rz.O(context2, attributeSet, iArr, R.attr.toolbarStyle);
        tc3.o(this, context, iArr, attributeSet, (TypedArray) O.j, R.attr.toolbarStyle, 0);
        TypedArray typedArray = (TypedArray) O.j;
        this.s = typedArray.getResourceId(28, 0);
        this.t = typedArray.getResourceId(19, 0);
        this.D = typedArray.getInteger(0, 8388627);
        this.u = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.z = dimensionPixelOffset;
        this.y = dimensionPixelOffset;
        this.x = dimensionPixelOffset;
        this.w = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.w = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.x = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.y = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.z = dimensionPixelOffset5;
        }
        this.v = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        nk2 nk2Var = this.A;
        nk2Var.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            nk2Var.e = dimensionPixelSize;
            nk2Var.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            nk2Var.f = dimensionPixelSize2;
            nk2Var.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            nk2Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.B = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.C = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.m = O.D(4);
        this.n = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.q = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable D = O.D(16);
        if (D != null) {
            setNavigationIcon(D);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable D2 = O.D(11);
        if (D2 != null) {
            setLogo(D2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(O.C(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(O.C(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        O.R();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new wy2(getContext());
    }

    public static w33 h() {
        return new w33(-2);
    }

    public static w33 i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof w33;
        if (z) {
            w33 w33Var = (w33) layoutParams;
            w33 w33Var2 = new w33(w33Var);
            w33Var2.b = 0;
            w33Var2.b = w33Var.b;
            return w33Var2;
        }
        if (z) {
            w33 w33Var3 = new w33((w33) layoutParams);
            w33Var3.b = 0;
            return w33Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            w33 w33Var4 = new w33(layoutParams);
            w33Var4.b = 0;
            return w33Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        w33 w33Var5 = new w33(marginLayoutParams);
        w33Var5.b = 0;
        ((ViewGroup.MarginLayoutParams) w33Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) w33Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) w33Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) w33Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return w33Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                w33 w33Var = (w33) childAt.getLayoutParams();
                if (w33Var.b == 0 && t(childAt)) {
                    int i3 = w33Var.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            w33 w33Var2 = (w33) childAt2.getLayoutParams();
            if (w33Var2.b == 0 && t(childAt2)) {
                int i5 = w33Var2.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        w33 h = layoutParams == null ? h() : !checkLayoutParams(layoutParams) ? i(layoutParams) : (w33) layoutParams;
        h.b = 1;
        if (!z || this.p == null) {
            addView(view, h);
        } else {
            view.setLayoutParams(h);
            this.L.add(view);
        }
    }

    public final void c() {
        if (this.o == null) {
            h9 h9Var = new h9(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.o = h9Var;
            h9Var.setImageDrawable(this.m);
            this.o.setContentDescription(this.n);
            w33 h = h();
            h.a = (this.u & WorkletsWebSocket.RSV_BITS) | 8388611;
            h.b = 2;
            this.o.setLayoutParams(h);
            this.o.setOnClickListener(new n2(6, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof w33);
    }

    public final void d() {
        if (this.A == null) {
            nk2 nk2Var = new nk2();
            nk2Var.a = 0;
            nk2Var.b = 0;
            nk2Var.c = Integer.MIN_VALUE;
            nk2Var.d = Integer.MIN_VALUE;
            nk2Var.e = 0;
            nk2Var.f = 0;
            nk2Var.g = false;
            nk2Var.h = false;
            this.A = nk2Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.h;
        if (actionMenuView.w == null) {
            hm1 hm1Var = (hm1) actionMenuView.getMenu();
            if (this.T == null) {
                this.T = new v33(this);
            }
            this.h.setExpandedActionViewsExclusive(true);
            hm1Var.b(this.T, this.q);
            v();
        }
    }

    public final void f() {
        if (this.h == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.h = actionMenuView;
            actionMenuView.setPopupTheme(this.r);
            this.h.setOnMenuItemClickListener(this.Q);
            ActionMenuView actionMenuView2 = this.h;
            xi xiVar = this.U;
            t33 t33Var = new t33(this);
            actionMenuView2.B = xiVar;
            actionMenuView2.C = t33Var;
            w33 h = h();
            h.a = (this.u & WorkletsWebSocket.RSV_BITS) | 8388613;
            this.h.setLayoutParams(h);
            b(this.h, false);
        }
    }

    public final void g() {
        if (this.k == null) {
            this.k = new h9(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            w33 h = h();
            h.a = (this.u & WorkletsWebSocket.RSV_BITS) | 8388611;
            this.k.setLayoutParams(h);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        w33 w33Var = new w33(context, attributeSet);
        w33Var.a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b42.b);
        w33Var.a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        w33Var.b = 0;
        return w33Var;
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        h9 h9Var = this.o;
        if (h9Var != null) {
            return h9Var.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        h9 h9Var = this.o;
        if (h9Var != null) {
            return h9Var.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        nk2 nk2Var = this.A;
        if (nk2Var != null) {
            return nk2Var.g ? nk2Var.a : nk2Var.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.C;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        nk2 nk2Var = this.A;
        if (nk2Var != null) {
            return nk2Var.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        nk2 nk2Var = this.A;
        if (nk2Var != null) {
            return nk2Var.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        nk2 nk2Var = this.A;
        if (nk2Var != null) {
            return nk2Var.g ? nk2Var.b : nk2Var.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.B;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        hm1 hm1Var;
        ActionMenuView actionMenuView = this.h;
        return (actionMenuView == null || (hm1Var = actionMenuView.w) == null || !hm1Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.C, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.B, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        j9 j9Var = this.l;
        if (j9Var != null) {
            return j9Var.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        j9 j9Var = this.l;
        if (j9Var != null) {
            return j9Var.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.h.getMenu();
    }

    public View getNavButtonView() {
        return this.k;
    }

    public CharSequence getNavigationContentDescription() {
        h9 h9Var = this.k;
        if (h9Var != null) {
            return h9Var.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        h9 h9Var = this.k;
        if (h9Var != null) {
            return h9Var.getDrawable();
        }
        return null;
    }

    public b3 getOuterActionMenuPresenter() {
        return this.S;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.h.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.q;
    }

    public int getPopupTheme() {
        return this.r;
    }

    public CharSequence getSubtitle() {
        return this.F;
    }

    public final TextView getSubtitleTextView() {
        return this.j;
    }

    public CharSequence getTitle() {
        return this.E;
    }

    public int getTitleMarginBottom() {
        return this.z;
    }

    public int getTitleMarginEnd() {
        return this.x;
    }

    public int getTitleMarginStart() {
        return this.w;
    }

    public int getTitleMarginTop() {
        return this.y;
    }

    public final TextView getTitleTextView() {
        return this.i;
    }

    public z00 getWrapper() {
        if (this.R == null) {
            this.R = new c43(this, true);
        }
        return this.R;
    }

    public final int j(View view, int i) {
        w33 w33Var = (w33) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = w33Var.a & WorkletsWebSocket.RSV_BITS;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.D & WorkletsWebSocket.RSV_BITS;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) w33Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i4 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = ((ViewGroup.MarginLayoutParams) w33Var).topMargin;
        if (i4 < i5) {
            i4 = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - i4) - paddingTop;
            int i7 = ((ViewGroup.MarginLayoutParams) w33Var).bottomMargin;
            if (i6 < i7) {
                i4 = Math.max(0, i4 - (i7 - i6));
            }
        }
        return paddingTop + i4;
    }

    public final void m() {
        Iterator it = this.O.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.N.j).iterator();
        while (it2.hasNext()) {
            ((np0) it2.next()).a.k(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.O = currentMenuItems2;
    }

    public final boolean n(View view) {
        return view.getParent() == this || this.L.contains(view);
    }

    public final boolean o() {
        b3 b3Var;
        ActionMenuView actionMenuView = this.h;
        return (actionMenuView == null || (b3Var = actionMenuView.A) == null || !b3Var.h()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        v();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.d0);
        v();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.J = false;
        }
        if (!this.J) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.J = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.J = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0285 A[LOOP:0: B:44:0x0283->B:45:0x0285, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x029d A[LOOP:1: B:48:0x029b->B:49:0x029d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02bd A[LOOP:2: B:52:0x02bb->B:53:0x02bd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0310 A[LOOP:3: B:61:0x030e->B:62:0x0310, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x020e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        char c;
        Object[] objArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z = te3.a;
        int i10 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c = 0;
        } else {
            c = 1;
            objArr = false;
        }
        if (t(this.k)) {
            s(this.k, i, 0, i2, this.v);
            i3 = k(this.k) + this.k.getMeasuredWidth();
            i4 = Math.max(0, l(this.k) + this.k.getMeasuredHeight());
            i5 = View.combineMeasuredStates(0, this.k.getMeasuredState());
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if (t(this.o)) {
            s(this.o, i, 0, i2, this.v);
            i3 = k(this.o) + this.o.getMeasuredWidth();
            i4 = Math.max(i4, l(this.o) + this.o.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.o.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i3);
        int max2 = Math.max(0, currentContentInsetStart - i3);
        Object[] objArr2 = objArr;
        int[] iArr = this.M;
        iArr[objArr2 == true ? 1 : 0] = max2;
        if (t(this.h)) {
            s(this.h, i, max, i2, this.v);
            i6 = k(this.h) + this.h.getMeasuredWidth();
            i4 = Math.max(i4, l(this.h) + this.h.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.h.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i6);
        iArr[c] = Math.max(0, currentContentInsetEnd - i6);
        if (t(this.p)) {
            max3 += r(this.p, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, l(this.p) + this.p.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.p.getMeasuredState());
        }
        if (t(this.l)) {
            max3 += r(this.l, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, l(this.l) + this.l.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.l.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (((w33) childAt.getLayoutParams()).b == 0 && t(childAt)) {
                max3 += r(childAt, i, max3, i2, 0, iArr);
                int max4 = Math.max(i4, l(childAt) + childAt.getMeasuredHeight());
                i5 = View.combineMeasuredStates(i5, childAt.getMeasuredState());
                i4 = max4;
            } else {
                max3 = max3;
            }
        }
        int i12 = max3;
        int i13 = this.y + this.z;
        int i14 = this.w + this.x;
        if (t(this.i)) {
            r(this.i, i, i12 + i14, i2, i13, iArr);
            int k = k(this.i) + this.i.getMeasuredWidth();
            i7 = l(this.i) + this.i.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i5, this.i.getMeasuredState());
            i9 = k;
        } else {
            i7 = 0;
            i8 = i5;
            i9 = 0;
        }
        if (t(this.j)) {
            i9 = Math.max(i9, r(this.j, i, i12 + i14, i2, i13 + i7, iArr));
            i7 += l(this.j) + this.j.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i8, this.j.getMeasuredState());
        }
        int max5 = Math.max(i4, i7);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i12 + i9;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max5;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & i8);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, i8 << 16);
        if (this.W) {
            int childCount2 = getChildCount();
            for (int i15 = 0; i15 < childCount2; i15++) {
                View childAt2 = getChildAt(i15);
                if (!t(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i10);
        }
        i10 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i10);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof y33)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        y33 y33Var = (y33) parcelable;
        super.onRestoreInstanceState(y33Var.h);
        ActionMenuView actionMenuView = this.h;
        hm1 hm1Var = actionMenuView != null ? actionMenuView.w : null;
        int i = y33Var.j;
        if (i != 0 && this.T != null && hm1Var != null && (findItem = hm1Var.findItem(i)) != null) {
            findItem.expandActionView();
        }
        if (y33Var.k) {
            a5 a5Var = this.d0;
            removeCallbacks(a5Var);
            post(a5Var);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        nk2 nk2Var = this.A;
        boolean z = i == 1;
        if (z == nk2Var.g) {
            return;
        }
        nk2Var.g = z;
        if (!nk2Var.h) {
            nk2Var.a = nk2Var.e;
            nk2Var.b = nk2Var.f;
            return;
        }
        if (z) {
            int i2 = nk2Var.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = nk2Var.e;
            }
            nk2Var.a = i2;
            int i3 = nk2Var.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = nk2Var.f;
            }
            nk2Var.b = i3;
            return;
        }
        int i4 = nk2Var.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = nk2Var.e;
        }
        nk2Var.a = i4;
        int i5 = nk2Var.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = nk2Var.f;
        }
        nk2Var.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        lm1 lm1Var;
        y33 y33Var = new y33(super.onSaveInstanceState());
        v33 v33Var = this.T;
        if (v33Var != null && (lm1Var = v33Var.i) != null) {
            y33Var.j = lm1Var.a;
        }
        y33Var.k = o();
        return y33Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.I = false;
        }
        if (!this.I) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.I = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.I = false;
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        w33 w33Var = (w33) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) w33Var).leftMargin - iArr[0];
        int max = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int j = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, j, max + measuredWidth, view.getMeasuredHeight() + j);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) w33Var).rightMargin + max;
    }

    public final int q(View view, int i, int i2, int[] iArr) {
        w33 w33Var = (w33) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) w33Var).rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int j = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, j, max, view.getMeasuredHeight() + j);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) w33Var).leftMargin);
    }

    public final int r(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + max + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void s(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            v();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        h9 h9Var = this.o;
        if (h9Var != null) {
            h9Var.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(bq1.v(getContext(), i));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.o.setImageDrawable(drawable);
        } else {
            h9 h9Var = this.o;
            if (h9Var != null) {
                h9Var.setImageDrawable(this.m);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.W = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.C) {
            this.C = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.B) {
            this.B = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(bq1.v(getContext(), i));
    }

    public void setLogo(Drawable drawable) {
        j9 j9Var = this.l;
        if (drawable != null) {
            if (j9Var == null) {
                this.l = new j9(getContext(), null, 0);
            }
            if (!n(this.l)) {
                b(this.l, true);
            }
        } else if (j9Var != null && n(j9Var)) {
            removeView(this.l);
            this.L.remove(this.l);
        }
        j9 j9Var2 = this.l;
        if (j9Var2 != null) {
            j9Var2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.l == null) {
            this.l = new j9(getContext(), null, 0);
        }
        j9 j9Var = this.l;
        if (j9Var != null) {
            j9Var.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        h9 h9Var = this.k;
        if (h9Var != null) {
            h9Var.setContentDescription(charSequence);
            m83.Z(this.k, charSequence);
        }
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(bq1.v(getContext(), i));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!n(this.k)) {
                b(this.k, true);
            }
        } else {
            h9 h9Var = this.k;
            if (h9Var != null && n(h9Var)) {
                removeView(this.k);
                this.L.remove(this.k);
            }
        }
        h9 h9Var2 = this.k;
        if (h9Var2 != null) {
            h9Var2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.k.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(x33 x33Var) {
        this.P = x33Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.h.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.r != i) {
            this.r = i;
            if (i == 0) {
                this.q = getContext();
            } else {
                this.q = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        na naVar = this.j;
        if (!isEmpty) {
            if (naVar == null) {
                Context context = getContext();
                na naVar2 = new na(context, null);
                this.j = naVar2;
                naVar2.setSingleLine();
                this.j.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.t;
                if (i != 0) {
                    this.j.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.H;
                if (colorStateList != null) {
                    this.j.setTextColor(colorStateList);
                }
            }
            if (!n(this.j)) {
                b(this.j, true);
            }
        } else if (naVar != null && n(naVar)) {
            removeView(this.j);
            this.L.remove(this.j);
        }
        na naVar3 = this.j;
        if (naVar3 != null) {
            naVar3.setText(charSequence);
        }
        this.F = charSequence;
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.H = colorStateList;
        na naVar = this.j;
        if (naVar != null) {
            naVar.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        na naVar = this.i;
        if (!isEmpty) {
            if (naVar == null) {
                Context context = getContext();
                na naVar2 = new na(context, null);
                this.i = naVar2;
                naVar2.setSingleLine();
                this.i.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.s;
                if (i != 0) {
                    this.i.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.G;
                if (colorStateList != null) {
                    this.i.setTextColor(colorStateList);
                }
            }
            if (!n(this.i)) {
                b(this.i, true);
            }
        } else if (naVar != null && n(naVar)) {
            removeView(this.i);
            this.L.remove(this.i);
        }
        na naVar3 = this.i;
        if (naVar3 != null) {
            naVar3.setText(charSequence);
        }
        this.E = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.z = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.x = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.w = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.y = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.G = colorStateList;
        na naVar = this.i;
        if (naVar != null) {
            naVar.setTextColor(colorStateList);
        }
    }

    public final boolean t(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean u() {
        b3 b3Var;
        ActionMenuView actionMenuView = this.h;
        return (actionMenuView == null || (b3Var = actionMenuView.A) == null || !b3Var.n()) ? false : true;
    }

    public final void v() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a = u33.a(this);
            v33 v33Var = this.T;
            int i = 0;
            boolean z = (v33Var == null || v33Var.i == null || a == null || !isAttachedToWindow() || !this.c0) ? false : true;
            if (z && this.b0 == null) {
                if (this.a0 == null) {
                    this.a0 = u33.b(new s33(this, i));
                }
                u33.c(a, this.a0);
                this.b0 = a;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.b0) == null) {
                return;
            }
            u33.d(onBackInvokedDispatcher, this.a0);
            this.b0 = null;
        }
    }
}
