package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.appbar.MaterialToolbar;
import com.swmansion.rnscreens.gamma.stack.header.StackHeaderScrollingViewBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ev2 extends CoordinatorLayout {
    public final hw2 E;
    public final boolean F;
    public xu2 G;
    public xu2 H;
    public final uz1 I;
    public final cv2 J;
    public final go K;
    public final uz1 L;
    public tu2 M;
    public Map N;
    public vv2 O;
    public final c7 P;
    public FrameLayout Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [cv2] */
    public ev2(Context context, hw2 hw2Var, boolean z) {
        super(context, null);
        hw2Var.getClass();
        this.E = hw2Var;
        this.F = z;
        bv2 bv2Var = new bv2(this);
        this.I = new uz1(16, this);
        this.J = new t7() { // from class: cv2
            @Override // defpackage.t7
            public final void a(int i) {
                ev2.this.B();
            }
        };
        this.K = new go(3, this);
        this.L = new uz1(15, new nw(context, R.style.Theme_Material3_DayNight_NoActionBar));
        this.N = ad0.h;
        this.O = vv2.d;
        this.P = new c7(24, this);
        setTransitionGroup(true);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(hw2Var);
        this.Q = frameLayout;
        addView(frameLayout, new bx(-1, -1));
        WeakReference weakReference = hw2Var.q;
        if ((weakReference != null ? (bv2) weakReference.get() : null) != null) {
            w82.r("[RNScreens] Attempted to register header config attach listener before previous listener was cleared.");
            throw null;
        }
        hw2Var.q = new WeakReference(bv2Var);
        xu2 xu2Var = hw2Var.p;
        if (xu2Var != null) {
            bv2Var.a(xu2Var, xu2Var);
        }
    }

    public final void A(MaterialToolbar materialToolbar, String str) {
        xu2 xu2Var = this.H;
        if (xu2Var != null) {
            Iterable iterable = (List) this.O.c.get(str);
            if (iterable == null) {
                iterable = zc0.h;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                Integer num = (Integer) this.N.get((String) obj);
                if (num != null) {
                    MenuItem findItem = materialToolbar.getMenu().findItem(num.intValue());
                    if (findItem != null && findItem.isChecked()) {
                        arrayList.add(obj);
                    }
                }
            }
            str.getClass();
            yu2 eventEmitter$react_native_screens_release = xu2Var.getEventEmitter$react_native_screens_release();
            eventEmitter$react_native_screens_release.getClass();
            ((EventDispatcher) eventEmitter$react_native_screens_release.c).a(new wv2(a21.C((ReactContext) eventEmitter$react_native_screens_release.b), eventEmitter$react_native_screens_release.a, str, arrayList));
        }
    }

    public final void B() {
        xu2 xu2Var;
        tu2 tu2Var;
        xu2 xu2Var2 = this.H;
        if (xu2Var2 == null || (xu2Var = this.G) == null || (tu2Var = this.M) == null) {
            return;
        }
        sq2.e(xu2Var2.j0, xu2Var2.getResources().getDisplayMetrics().density, Integer.valueOf(tu2Var.getWidth()), Integer.valueOf(tu2Var.getHeight()), null, Integer.valueOf(xu2Var.getTransparent() ? tu2Var.getTop() : tu2Var.getTop() - tu2Var.getBottom()), 8);
        hv2 m262getLeadingSubview = xu2Var.m262getLeadingSubview();
        if (m262getLeadingSubview != null) {
            F(m262getLeadingSubview, tu2Var);
        }
        hv2 m261getCenterSubview = xu2Var.m261getCenterSubview();
        if (m261getCenterSubview != null) {
            F(m261getCenterSubview, tu2Var);
        }
        hv2 m263getTrailingSubview = xu2Var.m263getTrailingSubview();
        if (m263getTrailingSubview != null) {
            F(m263getTrailingSubview, tu2Var);
        }
        hv2 m260getBackgroundSubview = xu2Var.m260getBackgroundSubview();
        if (m260getBackgroundSubview != null) {
            F(m260getBackgroundSubview, tu2Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C(xu2 xu2Var) {
        Drawable drawable;
        int i;
        View view;
        tu2 su2Var;
        int i2;
        boolean k = bq1.k(xu2Var.m258getInvalidationFlags2a6ZA60(), 3);
        ColorStateList colorStateList = null;
        uz1 uz1Var = this.L;
        if (k) {
            E();
            if (xu2Var.getHidden()) {
                D();
                requestLayout();
                int i3 = bq1.t;
                xu2Var.r(63);
                return;
            }
            uz1Var.getClass();
            int i4 = tu2.I;
            nw nwVar = (nw) uz1Var.i;
            cw2 type = xu2Var.getType();
            type.getClass();
            int ordinal = type.ordinal();
            if (ordinal == 0) {
                su2Var = new su2(nwVar);
            } else {
                if (ordinal != 1 && ordinal != 2) {
                    ka1.a();
                    return;
                }
                su2Var = new ru2(nwVar, type);
            }
            if (xu2Var.getTransparent()) {
                D();
                addView(su2Var);
            } else {
                addView(su2Var, 0);
                ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
                layoutParams.getClass();
                bx bxVar = (bx) layoutParams;
                if (bxVar.a == null) {
                    bxVar.b(new StackHeaderScrollingViewBehavior(new wk0(3, this)));
                    this.Q.setLayoutParams(bxVar);
                    this.Q.requestLayout();
                }
            }
            su2Var.requestApplyInsets();
            MaterialToolbar toolbar = su2Var.getToolbar();
            hv2 m262getLeadingSubview = xu2Var.m262getLeadingSubview();
            if (m262getLeadingSubview != null) {
                fv2 fv2Var = (fv2) m262getLeadingSubview;
                jo0.p(fv2Var.getView());
                toolbar.addView(fv2Var.getView(), new w33(8388611, 0));
            }
            hv2 m263getTrailingSubview = xu2Var.m263getTrailingSubview();
            if (m263getTrailingSubview != null) {
                fv2 fv2Var2 = (fv2) m263getTrailingSubview;
                jo0.p(fv2Var2.getView());
                toolbar.addView(fv2Var2.getView(), new w33(8388613, 0));
            }
            hv2 m261getCenterSubview = xu2Var.m261getCenterSubview();
            if (m261getCenterSubview != null) {
                if (su2Var instanceof su2) {
                    fv2 fv2Var3 = (fv2) m261getCenterSubview;
                    jo0.p(fv2Var3.getView());
                    toolbar.addView(fv2Var3.getView(), new w33(1, 0));
                } else {
                    Log.e("StackHeaderApplicator", "[RNScreens] Center subview is supported only for small header type.");
                }
            } else if (su2Var instanceof su2) {
                na naVar = new na(toolbar.getContext(), null);
                naVar.setSingleLine();
                naVar.setEllipsize(TextUtils.TruncateAt.END);
                naVar.setTextAppearance(R.style.TextAppearance_Material3_TitleLarge);
                w33 w33Var = new w33(8388611, 0);
                w33Var.setMarginStart(toolbar.getContentInsetStart() + toolbar.getTitleMarginStart());
                w33Var.setMarginEnd(toolbar.getTitleMarginEnd());
                ((ViewGroup.MarginLayoutParams) w33Var).topMargin = toolbar.getTitleMarginTop();
                ((ViewGroup.MarginLayoutParams) w33Var).bottomMargin = toolbar.getTitleMarginBottom();
                naVar.setLayoutParams(w33Var);
                ((su2) su2Var).setManagedTitleView$react_native_screens_release(naVar);
                toolbar.addView(naVar, xu2Var.getLayoutDirection() == 1 ? 0 : -1, new w33(8388611, 0));
            }
            hv2 m260getBackgroundSubview = xu2Var.m260getBackgroundSubview();
            if (m260getBackgroundSubview != null) {
                if (su2Var instanceof ru2) {
                    fv2 fv2Var4 = (fv2) m260getBackgroundSubview;
                    jo0.p(fv2Var4.getView());
                    ru2 ru2Var = (ru2) su2Var;
                    FrameLayout frameLayout = new FrameLayout(ru2Var.getContext());
                    frameLayout.setFitsSystemWindows(true);
                    frameLayout.addView(fv2Var4.getView(), new FrameLayout.LayoutParams(-1, -1));
                    ts collapsingToolbarLayout$react_native_screens_release = ru2Var.getCollapsingToolbarLayout$react_native_screens_release();
                    qs qsVar = new qs(-1);
                    int ordinal2 = fv2Var4.getCollapseMode().ordinal();
                    if (ordinal2 == 0) {
                        i2 = 0;
                    } else {
                        if (ordinal2 != 1) {
                            ka1.a();
                            return;
                        }
                        i2 = 2;
                    }
                    qsVar.a = i2;
                    collapsingToolbarLayout$react_native_screens_release.addView(frameLayout, 0, qsVar);
                } else {
                    Log.e("StackHeaderApplicator", "[RNScreens] Background subview is supported only for collapsing header types (medium, large).");
                }
            }
            if ((su2Var instanceof ru2) && xu2Var.getLayoutDirection() == 1) {
                su2Var.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                MaterialToolbar toolbar2 = ((ru2) su2Var).getToolbar();
                int childCount = toolbar2.getChildCount();
                int i5 = 0;
                while (true) {
                    if (i5 >= childCount) {
                        break;
                    }
                    View childAt = toolbar2.getChildAt(i5);
                    if (!(childAt instanceof fv2)) {
                        ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                        toolbar2.removeViewAt(i5);
                        toolbar2.addView(childAt, 0, layoutParams2);
                        break;
                    }
                    i5++;
                }
            }
            su2Var.getToolbar().requestLayout();
            this.M = su2Var;
            su2Var.a(this.J);
            su2Var.addOnLayoutChangeListener(this.K);
            xu2Var.r(3);
        }
        tu2 tu2Var = this.M;
        if (tu2Var != null) {
            if (k || bq1.k(xu2Var.m258getInvalidationFlags2a6ZA60(), 4)) {
                uz1Var.getClass();
                if (tu2Var instanceof su2) {
                    su2 su2Var2 = (su2) tu2Var;
                    na managedTitleView$react_native_screens_release = su2Var2.getManagedTitleView$react_native_screens_release();
                    if (managedTitleView$react_native_screens_release != null) {
                        managedTitleView$react_native_screens_release.setText(xu2Var.getTitle());
                    }
                    na managedTitleView$react_native_screens_release2 = su2Var2.getManagedTitleView$react_native_screens_release();
                    if (managedTitleView$react_native_screens_release2 != null) {
                        managedTitleView$react_native_screens_release2.requestLayout();
                    }
                } else {
                    if (!(tu2Var instanceof ru2)) {
                        ka1.a();
                        return;
                    }
                    ((ru2) tu2Var).getCollapsingToolbarLayout$react_native_screens_release().setTitle(xu2Var.getTitle());
                }
                xu2Var.r(4);
            }
            if (k || bq1.k(xu2Var.m258getInvalidationFlags2a6ZA60(), 8)) {
                MaterialToolbar toolbar3 = tu2Var.getToolbar();
                uz1Var.getClass();
                toolbar3.getClass();
                c7 c7Var = this.P;
                c7Var.getClass();
                if (!this.F || xu2Var.getBackButtonHidden()) {
                    toolbar3.setNavigationIcon((Drawable) null);
                    toolbar3.setNavigationOnClickListener(null);
                } else {
                    toolbar3.e0 = null;
                    Drawable navigationIcon = toolbar3.getNavigationIcon();
                    if (navigationIcon != null) {
                        navigationIcon.mutate().setTintList(null);
                        toolbar3.setNavigationIcon(navigationIcon);
                    }
                    Drawable backButtonIcon = xu2Var.getBackButtonIcon();
                    if (backButtonIcon != null) {
                        drawable = aq1.E(toolbar3, backButtonIcon);
                    } else {
                        nw nwVar2 = (nw) uz1Var.i;
                        TypedValue typedValue = new TypedValue();
                        if (!nwVar2.getTheme().resolveAttribute(R.attr.homeAsUpIndicator, typedValue, true) || (i = typedValue.resourceId) == 0) {
                            Log.w("DrawableUtils", "[RNScreens] Failed to resolve drawable attribute.");
                            drawable = null;
                        } else {
                            drawable = bq1.v(nwVar2, i);
                        }
                    }
                    Integer backButtonTintColorNormal = xu2Var.getBackButtonTintColorNormal();
                    Integer backButtonTintColorPressed = xu2Var.getBackButtonTintColorPressed();
                    Integer backButtonTintColorFocused = xu2Var.getBackButtonTintColorFocused();
                    if (backButtonTintColorNormal != null || backButtonTintColorPressed != null || backButtonTintColorFocused != null) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        if (backButtonTintColorPressed != null) {
                            int intValue = backButtonTintColorPressed.intValue();
                            arrayList.add(new int[]{android.R.attr.state_pressed});
                            arrayList2.add(Integer.valueOf(intValue));
                        }
                        if (backButtonTintColorFocused != null) {
                            int intValue2 = backButtonTintColorFocused.intValue();
                            arrayList.add(new int[]{android.R.attr.state_focused});
                            arrayList2.add(Integer.valueOf(intValue2));
                        }
                        if (backButtonTintColorNormal != null) {
                            int intValue3 = backButtonTintColorNormal.intValue();
                            arrayList.add(new int[0]);
                            arrayList2.add(Integer.valueOf(intValue3));
                        }
                        colorStateList = new ColorStateList((int[][]) arrayList.toArray(new int[0][]), us.F0(arrayList2));
                    }
                    if (colorStateList != null && drawable != null) {
                        drawable = drawable.mutate();
                        drawable.setTintList(colorStateList);
                    }
                    toolbar3.setNavigationIcon(drawable);
                    toolbar3.setNavigationOnClickListener(new fr(10, c7Var));
                }
                xu2Var.r(8);
            }
            if (k || bq1.k(xu2Var.m258getInvalidationFlags2a6ZA60(), 16)) {
                uz1Var.getClass();
                if ((xu2Var.getScrollFlagEnterAlways() || xu2Var.getScrollFlagEnterAlwaysCollapsed() || xu2Var.getScrollFlagExitUntilCollapsed() || xu2Var.getScrollFlagSnap()) && !xu2Var.getScrollFlagScroll()) {
                    Log.e("StackHeaderApplicator", "[RNScreens] scrollFlag* requires scrollFlagScroll to take effect.");
                }
                if (xu2Var.getScrollFlagEnterAlwaysCollapsed() && !xu2Var.getScrollFlagEnterAlways()) {
                    Log.e("StackHeaderApplicator", "[RNScreens] scrollFlagEnterAlwaysCollapsed requires scrollFlagEnterAlways to take effect.");
                }
                boolean scrollFlagScroll = xu2Var.getScrollFlagScroll();
                boolean z = scrollFlagScroll;
                if (xu2Var.getScrollFlagEnterAlways()) {
                    z = (scrollFlagScroll ? 1 : 0) | 4;
                }
                boolean z2 = z;
                if (xu2Var.getScrollFlagEnterAlwaysCollapsed()) {
                    z2 = (z ? 1 : 0) | '\b';
                }
                boolean z3 = z2;
                if (xu2Var.getScrollFlagExitUntilCollapsed()) {
                    z3 = (z2 ? 1 : 0) | 2;
                }
                int i6 = z3;
                if (xu2Var.getScrollFlagSnap()) {
                    i6 = (z3 ? 1 : 0) | 16;
                }
                if (tu2Var instanceof su2) {
                    view = ((su2) tu2Var).getToolbar();
                } else {
                    if (!(tu2Var instanceof ru2)) {
                        ka1.a();
                        return;
                    }
                    view = ((ru2) tu2Var).getCollapsingToolbarLayout$react_native_screens_release();
                }
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                layoutParams3.getClass();
                s7 s7Var = (s7) layoutParams3;
                s7Var.a = i6;
                view.setLayoutParams(s7Var);
                tu2Var.f(true, false, true);
                xu2Var.r(16);
            }
            if (bq1.k(xu2Var.m258getInvalidationFlags2a6ZA60(), 32)) {
                nv2 toolbarMenu = xu2Var.getToolbarMenu();
                uz1Var.getClass();
                toolbarMenu.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                of2 of2Var = new of2();
                of2Var.h = 1;
                uz1.d(toolbarMenu.b, linkedHashMap, linkedHashMap2, new uu2(of2Var, 0));
                Map t0 = tj1.t0(linkedHashMap);
                Map t02 = tj1.t0(linkedHashMap2);
                nv2 toolbarMenu2 = xu2Var.getToolbarMenu();
                toolbarMenu2.getClass();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                of2 of2Var2 = new of2();
                of2Var2.h = 1;
                uz1.f(toolbarMenu2, linkedHashMap3, new uu2(of2Var2, 1));
                Map t03 = tj1.t0(linkedHashMap3);
                nv2 toolbarMenu3 = xu2Var.getToolbarMenu();
                toolbarMenu3.getClass();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                uz1.g(toolbarMenu3, linkedHashMap4, linkedHashMap5, linkedHashMap6);
                LinkedHashMap linkedHashMap7 = new LinkedHashMap(uj1.j0(linkedHashMap6.size()));
                for (Map.Entry entry : linkedHashMap6.entrySet()) {
                    linkedHashMap7.put(entry.getKey(), us.G0((Iterable) entry.getValue()));
                }
                vv2 vv2Var = new vv2(linkedHashMap4, linkedHashMap5, linkedHashMap7);
                uz1.s(xu2Var.getToolbarMenu());
                this.N = t0;
                this.O = vv2Var;
                MaterialToolbar toolbar4 = tu2Var.getToolbar();
                nv2 toolbarMenu4 = xu2Var.getToolbarMenu();
                boolean toolbarMenuGroupDividerEnabled = xu2Var.getToolbarMenuGroupDividerEnabled();
                dv2 dv2Var = new dv2(this, tu2Var);
                toolbar4.getClass();
                toolbarMenu4.getClass();
                toolbar4.getMenu().clear();
                Menu menu = toolbar4.getMenu();
                menu.getClass();
                uz1.b(toolbar4, menu, toolbarMenu4, t0, t03);
                if (Build.VERSION.SDK_INT >= 28) {
                    toolbar4.getMenu().setGroupDividerEnabled(toolbarMenuGroupDividerEnabled);
                }
                toolbar4.setOnMenuItemClickListener(new rk(t02, dv2Var));
                xu2Var.r(32);
            }
        }
        B();
    }

    public final void D() {
        ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
        layoutParams.getClass();
        bx bxVar = (bx) layoutParams;
        if (bxVar.a != null) {
            bxVar.b(null);
            this.Q.setLayoutParams(bxVar);
            hw2 hw2Var = this.E;
            sq2.e(hw2Var.o, hw2Var.getResources().getDisplayMetrics().density, null, null, null, 0, 14);
            this.Q.requestLayout();
        }
    }

    public final void E() {
        cv2 cv2Var;
        tu2 tu2Var = this.M;
        if (tu2Var != null) {
            ArrayList arrayList = tu2Var.o;
            if (arrayList != null && (cv2Var = this.J) != null) {
                arrayList.remove(cv2Var);
            }
            tu2Var.removeOnLayoutChangeListener(this.K);
            removeView(tu2Var);
        }
        this.M = null;
        this.N = ad0.h;
        this.O = vv2.d;
    }

    public final void F(hv2 hv2Var, tu2 tu2Var) {
        fv2 backgroundSubview;
        fv2 fv2Var = (fv2) hv2Var;
        View view = fv2Var.getView();
        if (view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        tu2Var.getLocationInWindow(iArr);
        view.getLocationInWindow(iArr2);
        xu2 xu2Var = this.H;
        if (xu2Var != null) {
            iv2 type = fv2Var.getType();
            int i = iArr2[0] - iArr[0];
            int i2 = iArr2[1] - iArr[1];
            type.getClass();
            int ordinal = type.ordinal();
            if (ordinal == 0) {
                backgroundSubview = xu2Var.getBackgroundSubview();
            } else if (ordinal == 1) {
                backgroundSubview = xu2Var.getLeadingSubview();
            } else if (ordinal == 2) {
                backgroundSubview = xu2Var.getCenterSubview();
            } else {
                if (ordinal != 3) {
                    ka1.a();
                    return;
                }
                backgroundSubview = xu2Var.getTrailingSubview();
            }
            if (backgroundSubview != null) {
                sq2.e(backgroundSubview.I, backgroundSubview.getResources().getDisplayMetrics().density, null, null, Integer.valueOf(i), Integer.valueOf(i2), 6);
            }
        }
    }

    public final hw2 getStackScreen$react_native_screens_release() {
        return this.E;
    }

    public final FrameLayout getStackScreenWrapper$react_native_screens_release() {
        return this.Q;
    }

    public final void setStackScreenWrapper$react_native_screens_release(FrameLayout frameLayout) {
        frameLayout.getClass();
        this.Q = frameLayout;
    }

    public final String z(MaterialToolbar materialToolbar, String str, Boolean bool) {
        Boolean bool2;
        String str2 = (String) this.O.a.get(str);
        if (str2 != null && (bool2 = (Boolean) this.O.b.get(str2)) != null) {
            boolean booleanValue = bool2.booleanValue();
            Integer num = (Integer) this.N.get(str);
            if (num != null) {
                MenuItem findItem = materialToolbar.getMenu().findItem(num.intValue());
                if (findItem != null) {
                    if (booleanValue && a21.h(bool, Boolean.FALSE)) {
                        Log.w("StackHeaderCoordinatorLayout", st2.l("[RNScreens] Cannot uncheck item '", str, "' in single-selection group '", str2, "'. Check a different item instead."));
                        return null;
                    }
                    boolean z = true;
                    if (!booleanValue) {
                        if (bool != null) {
                            z = bool.booleanValue();
                        } else if (findItem.isChecked()) {
                            z = false;
                        }
                    }
                    if (findItem.isChecked() != z) {
                        findItem.setChecked(z);
                        return str2;
                    }
                }
            }
        }
        return null;
    }
}
