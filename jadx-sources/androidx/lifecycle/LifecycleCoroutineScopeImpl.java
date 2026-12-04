package androidx.lifecycle;

import defpackage.ey;
import defpackage.hf1;
import defpackage.if1;
import defpackage.is1;
import defpackage.lf1;
import defpackage.nf1;
import defpackage.u41;
import defpackage.vx;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/LifecycleCoroutineScopeImpl;", "Llf1;", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl implements lf1, ey {
    public final a h;
    public final vx i;

    public LifecycleCoroutineScopeImpl(a aVar, vx vxVar) {
        u41 u41Var;
        vxVar.getClass();
        this.h = aVar;
        this.i = vxVar;
        if (aVar.d != if1.h || (u41Var = (u41) vxVar.get(is1.q)) == null) {
            return;
        }
        u41Var.r(null);
    }

    @Override // defpackage.ey
    /* renamed from: a, reason: from getter */
    public final vx getI() {
        return this.i;
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        a aVar = this.h;
        if (aVar.d.compareTo(if1.h) <= 0) {
            aVar.f(this);
            u41 u41Var = (u41) this.i.get(is1.q);
            if (u41Var != null) {
                u41Var.r(null);
            }
        }
    }
}
