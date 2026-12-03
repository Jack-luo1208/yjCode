package androidx.lifecycle;

import defpackage.g8;
import defpackage.hf1;
import defpackage.lf1;
import defpackage.nf1;
import defpackage.ul2;
import defpackage.w82;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/SavedStateHandleController;", "Llf1;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SavedStateHandleController implements lf1 {
    public final String h;
    public final ul2 i;
    public boolean j;

    public SavedStateHandleController(String str, ul2 ul2Var) {
        this.h = str;
        this.i = ul2Var;
    }

    public final void a(g8 g8Var, a aVar) {
        g8Var.getClass();
        aVar.getClass();
        if (this.j) {
            w82.r("Already attached to lifecycleOwner");
            return;
        }
        this.j = true;
        aVar.a(this);
        g8Var.k(this.h, this.i.e);
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        if (hf1Var == hf1.ON_DESTROY) {
            this.j = false;
            nf1Var.h().f(this);
        }
    }
}
