package defpackage;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.c;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nk1 extends ye2 {
    public final /* synthetic */ c a;
    public final /* synthetic */ ok1 b;

    public nk1(ok1 ok1Var, c cVar) {
        this.b = ok1Var;
        this.a = cVar;
    }

    @Override // defpackage.ye2
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int L0;
        jm jmVar = this.a.d;
        ok1 ok1Var = this.b;
        RecyclerView recyclerView2 = ok1Var.l0;
        if (i < 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView2.getLayoutManager();
            View N0 = linearLayoutManager.N0(0, linearLayoutManager.v(), false);
            L0 = N0 == null ? -1 : ve2.H(N0);
        } else {
            L0 = ((LinearLayoutManager) recyclerView2.getLayoutManager()).L0();
        }
        Calendar a = ia3.a(jmVar.h.h);
        a.add(2, L0);
        jo1 jo1Var = new jo1(a);
        ok1Var.h0 = jo1Var;
        MaterialButton materialButton = ok1Var.q0;
        Calendar a2 = ia3.a(jmVar.h.h);
        a2.add(2, L0);
        a2.set(5, 1);
        Calendar a3 = ia3.a(a2);
        a3.get(2);
        a3.get(1);
        a3.getMaximum(7);
        a3.getActualMaximum(5);
        a3.getTimeInMillis();
        long timeInMillis = a3.getTimeInMillis();
        Locale locale = Locale.getDefault();
        AtomicReference atomicReference = ia3.a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        materialButton.setText(instanceForSkeleton.format(new Date(timeInMillis)));
        ok1Var.Y(jmVar.h.d(jo1Var));
    }
}
