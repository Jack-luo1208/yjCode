package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o93 extends xx {
    public static final o93 h = new o93();

    @Override // defpackage.xx
    public final void dispatch(vx vxVar, Runnable runnable) {
        l20.i.h.j(runnable, true, false);
    }

    @Override // defpackage.xx
    public final void dispatchYield(vx vxVar, Runnable runnable) {
        l20.i.h.j(runnable, true, true);
    }

    @Override // defpackage.xx
    public final xx limitedParallelism(int i, String str) {
        fr0.b(i);
        return i >= p13.d ? str != null ? new jp1(this, str) : this : super.limitedParallelism(i, str);
    }

    @Override // defpackage.xx
    public final String toString() {
        return "Dispatchers.IO";
    }
}
