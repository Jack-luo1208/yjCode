package defpackage;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.c;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ok1<S> extends gx1 {
    public int f0;
    public jm g0;
    public jo1 h0;
    public int i0;
    public m9 j0;
    public RecyclerView k0;
    public RecyclerView l0;
    public View m0;
    public View n0;
    public View o0;
    public View p0;
    public MaterialButton q0;
    public AccessibilityManager r0;

    @Override // defpackage.dp0
    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        int i2;
        jw1 jw1Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(n(), this.f0);
        this.j0 = new m9(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.r0 = (AccessibilityManager) R().getSystemService("accessibility");
        jo1 jo1Var = this.g0.h;
        int i3 = 0;
        int i4 = 1;
        if (uk1.a0(contextThemeWrapper, R.attr.windowFullscreen)) {
            i = ai.workbuddy.mobile.R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = ai.workbuddy.mobile.R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View inflate = cloneInContext.inflate(i, viewGroup, false);
        Resources resources = R().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(ai.workbuddy.mobile.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(ai.workbuddy.mobile.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.mtrl_calendar_days_of_week_height);
        int i5 = ko1.k;
        inflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(ai.workbuddy.mobile.R.dimen.mtrl_calendar_month_vertical_padding) * (i5 - 1)) + (resources.getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.mtrl_calendar_day_height) * i5) + resources.getDimensionPixelOffset(ai.workbuddy.mobile.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) inflate.findViewById(ai.workbuddy.mobile.R.id.mtrl_calendar_days_of_week);
        tc3.p(gridView, new ba0(1));
        int i6 = this.g0.l;
        gridView.setAdapter((ListAdapter) (i6 > 0 ? new a00(i6) : new a00()));
        gridView.setNumColumns(jo1Var.k);
        gridView.setEnabled(false);
        this.l0 = (RecyclerView) inflate.findViewById(ai.workbuddy.mobile.R.id.mtrl_calendar_months);
        this.l0.setLayoutManager(new lk1(this, i2, i2));
        this.l0.setTag("MONTHS_VIEW_GROUP_TAG");
        c cVar = new c(contextThemeWrapper, this.g0, new oc0(19, this));
        this.l0.setAdapter(cVar);
        int integer = contextThemeWrapper.getResources().getInteger(ai.workbuddy.mobile.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) inflate.findViewById(ai.workbuddy.mobile.R.id.mtrl_calendar_year_selector_frame);
        this.k0 = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.k0.setLayoutManager(new GridLayoutManager(integer));
            this.k0.setAdapter(new cj3(this));
            RecyclerView recyclerView4 = this.k0;
            mk1 mk1Var = new mk1();
            ia3.c(null);
            ia3.c(null);
            recyclerView4.g(mk1Var);
        }
        View findViewById = inflate.findViewById(ai.workbuddy.mobile.R.id.month_navigation_fragment_toggle);
        jm jmVar = cVar.d;
        if (findViewById != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(ai.workbuddy.mobile.R.id.month_navigation_fragment_toggle);
            this.q0 = materialButton;
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            tc3.p(this.q0, new bb2(7, this));
            View findViewById2 = inflate.findViewById(ai.workbuddy.mobile.R.id.month_navigation_previous);
            this.m0 = findViewById2;
            findViewById2.setTag("NAVIGATION_PREV_TAG");
            View findViewById3 = inflate.findViewById(ai.workbuddy.mobile.R.id.month_navigation_next);
            this.n0 = findViewById3;
            findViewById3.setTag("NAVIGATION_NEXT_TAG");
            this.o0 = inflate.findViewById(ai.workbuddy.mobile.R.id.mtrl_calendar_year_selector_frame);
            this.p0 = inflate.findViewById(ai.workbuddy.mobile.R.id.mtrl_calendar_day_selector_frame);
            X(1);
            this.q0.setText(this.h0.c());
            this.l0.h(new nk1(this, cVar));
            this.q0.setOnClickListener(new n2(3, this));
            this.n0.setOnClickListener(new kk1(this, cVar, i4));
            this.m0.setOnClickListener(new kk1(this, cVar, i3));
            Y(jmVar.h.d(this.h0));
        }
        if (!uk1.a0(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (jw1Var = new jw1()).a) != (recyclerView = this.l0)) {
            ht2 ht2Var = jw1Var.b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.m0;
                if (arrayList != null) {
                    arrayList.remove(ht2Var);
                }
                jw1Var.a.setOnFlingListener(null);
            }
            jw1Var.a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    w82.r("An instance of OnFlingListener already set.");
                    return null;
                }
                jw1Var.a.h(ht2Var);
                jw1Var.a.setOnFlingListener(jw1Var);
                new Scroller(jw1Var.a.getContext(), new DecelerateInterpolator());
                jw1Var.f();
            }
        }
        this.l0.Y(jmVar.h.d(this.h0));
        tc3.p(this.l0, new ba0(2));
        return inflate;
    }

    @Override // defpackage.dp0
    public final void K(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f0);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.g0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.h0);
    }

    public final void W(jo1 jo1Var) {
        c cVar = (c) this.l0.getAdapter();
        int d = cVar.d.h.d(jo1Var);
        AccessibilityManager accessibilityManager = this.r0;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int d2 = d - cVar.d.h.d(this.h0);
            boolean z = Math.abs(d2) > 3;
            boolean z2 = d2 > 0;
            this.h0 = jo1Var;
            int i = 2;
            if (z && z2) {
                this.l0.Y(d - 3);
                this.l0.post(new sm(d, i, this));
            } else {
                RecyclerView recyclerView = this.l0;
                if (z) {
                    recyclerView.Y(d + 3);
                    this.l0.post(new sm(d, i, this));
                } else {
                    recyclerView.post(new sm(d, i, this));
                }
            }
        } else {
            this.h0 = jo1Var;
            this.l0.Y(d);
        }
        Y(d);
    }

    public final void X(int i) {
        this.i0 = i;
        if (i == 2) {
            this.k0.getLayoutManager().o0(this.h0.j - ((cj3) this.k0.getAdapter()).d.g0.h.j);
            this.o0.setVisibility(0);
            this.p0.setVisibility(8);
            this.m0.setVisibility(8);
            this.n0.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.o0.setVisibility(8);
            this.p0.setVisibility(0);
            this.m0.setVisibility(0);
            this.n0.setVisibility(0);
            W(this.h0);
        }
    }

    public final void Y(int i) {
        this.n0.setEnabled(i + 1 < this.l0.getAdapter().a());
        this.m0.setEnabled(i - 1 >= 0);
    }

    @Override // defpackage.dp0
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (bundle == null) {
            bundle = this.m;
        }
        this.f0 = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            ya.a();
            return;
        }
        this.g0 = (jm) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") == null) {
            this.h0 = (jo1) bundle.getParcelable("CURRENT_MONTH_KEY");
        } else {
            ya.a();
        }
    }
}
