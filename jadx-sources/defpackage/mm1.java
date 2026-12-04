package defpackage;

import android.view.ActionProvider;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mm1 implements ActionProvider.VisibilityListener {
    public oc0 a;
    public final ActionProvider b;

    public mm1(pm1 pm1Var, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        oc0 oc0Var = this.a;
        if (oc0Var != null) {
            hm1 hm1Var = ((lm1) oc0Var.i).n;
            hm1Var.h = true;
            hm1Var.p(true);
        }
    }
}
