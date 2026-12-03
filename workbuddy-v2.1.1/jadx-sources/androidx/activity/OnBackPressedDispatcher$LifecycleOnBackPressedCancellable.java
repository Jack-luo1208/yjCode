package androidx.activity;

import defpackage.bu1;
import defpackage.hf1;
import defpackage.hu1;
import defpackage.lf1;
import defpackage.nf1;
import defpackage.pn;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"androidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable", "Llf1;", "Lpn;", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
final class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements lf1, pn {
    public final androidx.lifecycle.a h;
    public final bu1 i;
    public hu1 j;
    public final /* synthetic */ b k;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(b bVar, androidx.lifecycle.a aVar, bu1 bu1Var) {
        bu1Var.getClass();
        this.k = bVar;
        this.h = aVar;
        this.i = bu1Var;
        aVar.a(this);
    }

    @Override // defpackage.pn
    public final void cancel() {
        this.h.f(this);
        bu1 bu1Var = this.i;
        bu1Var.getClass();
        bu1Var.i.remove(this);
        hu1 hu1Var = this.j;
        if (hu1Var != null) {
            hu1Var.cancel();
        }
        this.j = null;
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        if (hf1Var == hf1.ON_START) {
            this.j = this.k.b(this.i);
            return;
        }
        if (hf1Var != hf1.ON_STOP) {
            if (hf1Var == hf1.ON_DESTROY) {
                cancel();
            }
        } else {
            hu1 hu1Var = this.j;
            if (hu1Var != null) {
                hu1Var.cancel();
            }
        }
    }
}
