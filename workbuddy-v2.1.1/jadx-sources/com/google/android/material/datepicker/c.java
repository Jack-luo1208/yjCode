package com.google.android.material.datepicker;

import ai.workbuddy.mobile.R;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import defpackage.ia3;
import defpackage.jf2;
import defpackage.jm;
import defpackage.jo1;
import defpackage.ko1;
import defpackage.ne2;
import defpackage.oc0;
import defpackage.uk1;
import defpackage.w82;
import defpackage.we2;
import defpackage.ya;
import java.util.Calendar;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c extends ne2 {
    public final jm d;
    public final oc0 e;
    public final int f;

    public c(ContextThemeWrapper contextThemeWrapper, jm jmVar, oc0 oc0Var) {
        jo1 jo1Var = jmVar.h;
        jo1 jo1Var2 = jmVar.i;
        jo1 jo1Var3 = jmVar.k;
        if (jo1Var.h.compareTo(jo1Var3.h) > 0) {
            ya.i("firstPage cannot be after currentPage");
            throw null;
        }
        if (jo1Var3.h.compareTo(jo1Var2.h) > 0) {
            ya.i("currentPage cannot be after lastPage");
            throw null;
        }
        this.f = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * ko1.k) + (uk1.a0(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.d = jmVar;
        this.e = oc0Var;
        if (this.a.a()) {
            w82.r("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            throw null;
        }
        this.b = true;
    }

    @Override // defpackage.ne2
    public final int a() {
        return this.d.n;
    }

    @Override // defpackage.ne2
    public final long b(int i) {
        Calendar a = ia3.a(this.d.h.h);
        a.add(2, i);
        a.set(5, 1);
        Calendar a2 = ia3.a(a);
        a2.get(2);
        a2.get(1);
        a2.getMaximum(7);
        a2.getActualMaximum(5);
        a2.getTimeInMillis();
        return a2.getTimeInMillis();
    }

    @Override // defpackage.ne2
    public final void c(jf2 jf2Var, int i) {
        b bVar = (b) jf2Var;
        jm jmVar = this.d;
        Calendar a = ia3.a(jmVar.h.h);
        a.add(2, i);
        jo1 jo1Var = new jo1(a);
        bVar.u.setText(jo1Var.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.v.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !jo1Var.equals(materialCalendarGridView.a().h)) {
            new ko1(jo1Var, jmVar);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // defpackage.ne2
    public final jf2 d(ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!uk1.a0(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new we2(-1, this.f));
        return new b(linearLayout, true);
    }
}
