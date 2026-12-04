package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w2 extends sm1 {
    public final /* synthetic */ int l = 1;
    public final /* synthetic */ b3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(b3 b3Var, Context context, hm1 hm1Var, View view) {
        super(context, hm1Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = b3Var;
        this.f = 8388613;
        tw2 tw2Var = b3Var.E;
        this.h = tw2Var;
        qm1 qm1Var = this.i;
        if (qm1Var != null) {
            qm1Var.f(tw2Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(b3 b3Var, Context context, jy2 jy2Var, View view) {
        super(context, jy2Var, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = b3Var;
        if ((jy2Var.A.x & 32) != 32) {
            View view2 = b3Var.q;
            this.e = view2 == null ? (View) b3Var.o : view2;
        }
        tw2 tw2Var = b3Var.E;
        this.h = tw2Var;
        qm1 qm1Var = this.i;
        if (qm1Var != null) {
            qm1Var.f(tw2Var);
        }
    }

    @Override // defpackage.sm1
    public final void c() {
        int i = this.l;
        b3 b3Var = this.m;
        switch (i) {
            case 0:
                b3Var.B = null;
                b3Var.F = 0;
                super.c();
                break;
            default:
                hm1 hm1Var = b3Var.j;
                if (hm1Var != null) {
                    hm1Var.c(true);
                }
                b3Var.A = null;
                super.c();
                break;
        }
    }
}
