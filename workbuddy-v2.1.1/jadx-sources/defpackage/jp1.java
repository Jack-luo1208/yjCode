package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jp1 extends xx implements o30 {
    public final /* synthetic */ o30 h;
    public final xx i;
    public final String j;

    /* JADX WARN: Multi-variable type inference failed */
    public jp1(xx xxVar, String str) {
        o30 o30Var = xxVar instanceof o30 ? (o30) xxVar : null;
        this.h = o30Var == null ? s10.a : o30Var;
        this.i = xxVar;
        this.j = str;
    }

    @Override // defpackage.xx
    public final void dispatch(vx vxVar, Runnable runnable) {
        this.i.dispatch(vxVar, runnable);
    }

    @Override // defpackage.xx
    public final void dispatchYield(vx vxVar, Runnable runnable) {
        this.i.dispatchYield(vxVar, runnable);
    }

    @Override // defpackage.xx
    public final boolean isDispatchNeeded(vx vxVar) {
        return this.i.isDispatchNeeded(vxVar);
    }

    @Override // defpackage.o30
    public final void j(long j, sn snVar) {
        this.h.j(j, snVar);
    }

    @Override // defpackage.xx
    public final String toString() {
        return this.j;
    }
}
