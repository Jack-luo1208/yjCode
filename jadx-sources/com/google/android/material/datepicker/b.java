package com.google.android.material.datepicker;

import ai.workbuddy.mobile.R;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.hc3;
import defpackage.jf2;
import defpackage.tc3;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b extends jf2 {
    public final TextView u;
    public final MaterialCalendarGridView v;

    public b(LinearLayout linearLayout, boolean z) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.u = textView;
        WeakHashMap weakHashMap = tc3.a;
        new hc3(R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).j(textView, Boolean.TRUE);
        this.v = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (z) {
            return;
        }
        textView.setVisibility(8);
    }
}
