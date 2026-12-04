package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ko1 extends BaseAdapter {
    public static final int k = ia3.c(null).getMaximum(4);
    public static final int l = (ia3.c(null).getMaximum(7) + ia3.c(null).getMaximum(5)) - 1;
    public final jo1 h;
    public m9 i;
    public final jm j;

    public ko1(jo1 jo1Var, jm jmVar) {
        this.h = jo1Var;
        this.j = jmVar;
        throw null;
    }

    public final int a() {
        int i = this.j.l;
        jo1 jo1Var = this.h;
        Calendar calendar = jo1Var.h;
        int i2 = calendar.get(7);
        if (i <= 0) {
            i = calendar.getFirstDayOfWeek();
        }
        int i3 = i2 - i;
        return i3 < 0 ? i3 + jo1Var.k : i3;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i) {
        if (i < a() || i > c()) {
            return null;
        }
        int a = (i - a()) + 1;
        Calendar a2 = ia3.a(this.h.h);
        a2.set(5, a);
        return Long.valueOf(a2.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.h.l) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return l;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.h.k;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.i == null) {
            this.i = new m9(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int a = i - a();
        if (a >= 0) {
            jo1 jo1Var = this.h;
            if (a < jo1Var.l) {
                textView.setTag(jo1Var);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(a + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
                if (getItem(i) == null || textView == null) {
                    return textView;
                }
                textView.getContext();
                ia3.b().getTimeInMillis();
                throw null;
            }
        }
        textView.setVisibility(8);
        textView.setEnabled(false);
        if (getItem(i) == null) {
            textView.getContext();
            ia3.b().getTimeInMillis();
            throw null;
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
