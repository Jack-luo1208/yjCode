package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h93 extends xx {
    public static final h93 h = new h93();

    @Override // defpackage.xx
    public final void dispatch(vx vxVar, Runnable runnable) {
        dj3 dj3Var = (dj3) vxVar.get(dj3.i);
        if (dj3Var != null) {
            dj3Var.h = true;
        } else {
            w82.t("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // defpackage.xx
    public final boolean isDispatchNeeded(vx vxVar) {
        return false;
    }

    @Override // defpackage.xx
    public final xx limitedParallelism(int i, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.xx
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
