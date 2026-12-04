package androidx.lifecycle;

import defpackage.hf1;
import defpackage.i20;
import defpackage.j20;
import defpackage.lf1;
import defpackage.nf1;
import defpackage.ya;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/DefaultLifecycleObserverAdapter;", "Llf1;", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements lf1 {
    public final i20 h;
    public final lf1 i;

    public DefaultLifecycleObserverAdapter(i20 i20Var, lf1 lf1Var) {
        this.h = i20Var;
        this.i = lf1Var;
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        int i = j20.a[hf1Var.ordinal()];
        if (i == 3) {
            this.h.b();
        } else if (i == 7) {
            ya.i("ON_ANY must not been send by anybody");
            return;
        }
        lf1 lf1Var = this.i;
        if (lf1Var != null) {
            lf1Var.d(nf1Var, hf1Var);
        }
    }
}
