package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t00 extends x00 {
    @Override // defpackage.x00
    public final int k(ed0 ed0Var) {
        ed0Var.getClass();
        return ed0Var.u();
    }

    @Override // defpackage.x00
    public final hz0 l() {
        hz0 hz0Var = new hz0();
        hz0Var.a = 0;
        hz0Var.b = false;
        hz0Var.c = false;
        return hz0Var;
    }

    @Override // defpackage.x00
    public final synchronized boolean o(ed0 ed0Var, int i) {
        return (i & 1) == 1 ? this.h.e(ed0Var, i) : false;
    }
}
