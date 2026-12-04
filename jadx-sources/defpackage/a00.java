package defpackage;

import ai.workbuddy.mobile.R;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a00 extends BaseAdapter {
    public static final int k;
    public final Calendar h;
    public final int i;
    public final int j;

    static {
        k = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public a00() {
        Calendar c = ia3.c(null);
        this.h = c;
        this.i = c.getMaximum(7);
        this.j = c.getFirstDayOfWeek();
    }

    public a00(int i) {
        Calendar c = ia3.c(null);
        this.h = c;
        this.i = c.getMaximum(7);
        this.j = i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.i;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        int i2 = this.i;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.j;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i2 = i + this.j;
        int i3 = this.i;
        if (i2 > i3) {
            i2 -= i3;
        }
        Calendar calendar = this.h;
        calendar.set(7, i2);
        textView.setText(calendar.getDisplayName(7, k, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
