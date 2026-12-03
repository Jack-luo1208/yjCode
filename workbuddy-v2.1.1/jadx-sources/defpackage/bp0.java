package defpackage;

import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bp0 extends aq1 {
    public final /* synthetic */ dp0 u;

    public bp0(dp0 dp0Var) {
        this.u = dp0Var;
    }

    @Override // defpackage.aq1
    public final View T(int i) {
        dp0 dp0Var = this.u;
        View view = dp0Var.O;
        if (view != null) {
            return view.findViewById(i);
        }
        ya.p(dp0Var, " does not have a view", "Fragment ");
        return null;
    }

    @Override // defpackage.aq1
    public final boolean W() {
        return this.u.O != null;
    }
}
