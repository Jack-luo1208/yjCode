package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ep1 implements qn, xf3 {
    public final sn h;
    public final /* synthetic */ fp1 i;

    public ep1(fp1 fp1Var, sn snVar) {
        this.i = fp1Var;
        this.h = snVar;
    }

    @Override // defpackage.xf3
    public final void a(yp2 yp2Var, int i) {
        this.h.a(yp2Var, i);
    }

    @Override // defpackage.qn
    public final void c(Unit unit, rn rnVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = fp1.j;
        fp1 fp1Var = this.i;
        atomicReferenceFieldUpdater.set(fp1Var, null);
        q qVar = new q(fp1Var, this);
        sn snVar = this.h;
        snVar.D(unit, snVar.j, new rn(0, qVar));
    }

    @Override // defpackage.qn
    public final kc0 d(Unit unit, rn rnVar) {
        fp1 fp1Var = this.i;
        kc0 G = this.h.G(unit, new rn(fp1Var, this));
        if (G != null) {
            fp1.j.set(fp1Var, null);
        }
        return G;
    }

    @Override // defpackage.qn
    public final void g(Object obj) {
        this.h.g(obj);
    }

    @Override // defpackage.pw
    public final vx getContext() {
        return this.h.l;
    }

    @Override // defpackage.pw
    public final void resumeWith(Object obj) {
        this.h.resumeWith(obj);
    }
}
