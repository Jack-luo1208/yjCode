package defpackage;

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t60 extends aq1 {
    public final /* synthetic */ bp0 u;
    public final /* synthetic */ u60 v;

    public t60(u60 u60Var, bp0 bp0Var) {
        this.v = u60Var;
        this.u = bp0Var;
    }

    @Override // defpackage.aq1
    public final View T(int i) {
        bp0 bp0Var = this.u;
        if (bp0Var.W()) {
            return bp0Var.T(i);
        }
        Dialog dialog = this.v.p0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // defpackage.aq1
    public final boolean W() {
        return this.u.W() || this.v.t0;
    }
}
