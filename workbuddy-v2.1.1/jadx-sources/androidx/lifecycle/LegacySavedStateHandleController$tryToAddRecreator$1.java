package androidx.lifecycle;

import defpackage.g8;
import defpackage.hf1;
import defpackage.lf1;
import defpackage.nf1;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/LegacySavedStateHandleController$tryToAddRecreator$1", "Llf1;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LegacySavedStateHandleController$tryToAddRecreator$1 implements lf1 {
    public final /* synthetic */ a h;
    public final /* synthetic */ g8 i;

    public LegacySavedStateHandleController$tryToAddRecreator$1(g8 g8Var, a aVar) {
        this.h = aVar;
        this.i = g8Var;
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        if (hf1Var == hf1.ON_START) {
            this.h.f(this);
            this.i.l();
        }
    }
}
