package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.datepicker.c;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.util.Calendar;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kk1 implements View.OnClickListener {
    public final /* synthetic */ int h;
    public final Object i;
    public final /* synthetic */ Object j;

    public kk1(c43 c43Var) {
        this.h = 2;
        this.j = c43Var;
        Context context = c43Var.a.getContext();
        CharSequence charSequence = c43Var.h;
        t2 t2Var = new t2();
        t2Var.e = StringScratchKt.MAX_RETAINED_STRING_UNITS;
        t2Var.g = StringScratchKt.MAX_RETAINED_STRING_UNITS;
        t2Var.l = null;
        t2Var.m = null;
        t2Var.n = false;
        t2Var.o = false;
        t2Var.p = 16;
        t2Var.i = context;
        t2Var.a = charSequence;
        this.i = t2Var;
    }

    public /* synthetic */ kk1(ok1 ok1Var, c cVar, int i) {
        this.h = i;
        this.j = ok1Var;
        this.i = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.h;
        Object obj = this.i;
        Object obj2 = this.j;
        switch (i) {
            case 0:
                ok1 ok1Var = (ok1) obj2;
                int L0 = ((LinearLayoutManager) ok1Var.l0.getLayoutManager()).L0() - 1;
                Calendar a = ia3.a(((c) obj).d.h.h);
                a.add(2, L0);
                ok1Var.W(new jo1(a));
                break;
            case 1:
                ok1 ok1Var2 = (ok1) obj2;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ok1Var2.l0.getLayoutManager();
                View N0 = linearLayoutManager.N0(0, linearLayoutManager.v(), false);
                int H = N0 == null ? -1 : ve2.H(N0);
                Calendar a2 = ia3.a(((c) obj).d.h.h);
                a2.add(2, H + 1);
                ok1Var2.W(new jo1(a2));
                break;
            default:
                c43 c43Var = (c43) obj2;
                Window.Callback callback = c43Var.k;
                if (callback != null && c43Var.l) {
                    callback.onMenuItemSelected(0, (t2) obj);
                    break;
                }
                break;
        }
    }
}
