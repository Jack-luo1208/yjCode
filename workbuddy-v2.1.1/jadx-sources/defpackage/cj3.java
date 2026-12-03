package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cj3 extends ne2 {
    public final ok1 d;

    public cj3(ok1 ok1Var) {
        this.d = ok1Var;
    }

    @Override // defpackage.ne2
    public final int a() {
        return this.d.g0.m;
    }

    @Override // defpackage.ne2
    public final void c(jf2 jf2Var, int i) {
        ok1 ok1Var = this.d;
        int i2 = ok1Var.g0.h.j + i;
        TextView textView = ((bj3) jf2Var).u;
        textView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i2)));
        Context context = textView.getContext();
        textView.setContentDescription(ia3.b().get(1) == i2 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i2)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i2)));
        m9 m9Var = ok1Var.j0;
        if (ia3.b().get(1) == i2) {
            Object obj = m9Var.j;
        } else {
            Object obj2 = m9Var.i;
        }
        throw null;
    }

    @Override // defpackage.ne2
    public final jf2 d(ViewGroup viewGroup) {
        return new bj3((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
