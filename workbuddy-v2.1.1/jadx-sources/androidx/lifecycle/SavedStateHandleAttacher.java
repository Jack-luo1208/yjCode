package androidx.lifecycle;

import defpackage.hf1;
import defpackage.ka1;
import defpackage.lf1;
import defpackage.nf1;
import defpackage.vl2;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/SavedStateHandleAttacher;", "Llf1;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements lf1 {
    public final vl2 h;

    public SavedStateHandleAttacher(vl2 vl2Var) {
        this.h = vl2Var;
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        if (hf1Var != hf1.ON_CREATE) {
            ka1.i("Next event must be ON_CREATE, it was ", hf1Var);
        } else {
            nf1Var.h().f(this);
            this.h.b();
        }
    }
}
