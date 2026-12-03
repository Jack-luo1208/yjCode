package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import defpackage.ko1;
import defpackage.ok1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a implements AdapterView.OnItemClickListener {
    public final /* synthetic */ MaterialCalendarGridView h;
    public final /* synthetic */ c i;

    public a(c cVar, MaterialCalendarGridView materialCalendarGridView) {
        this.i = cVar;
        this.h = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.h;
        ko1 a = materialCalendarGridView.a();
        if (i < a.a() || i > a.c()) {
            return;
        }
        if (materialCalendarGridView.a().getItem(i).longValue() >= ((ok1) this.i.e.i).g0.j.h) {
            throw null;
        }
    }
}
