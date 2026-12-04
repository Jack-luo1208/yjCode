package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s50 extends t02 implements y40 {
    public final g22 H;
    public final hp1 I;
    public final vn0 J;
    public final zb3 K;
    public final i50 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s50(k00 k00Var, r02 r02Var, w6 w6Var, pn1 pn1Var, u40 u40Var, boolean z, gp1 gp1Var, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, g22 g22Var, hp1 hp1Var, vn0 vn0Var, zb3 zb3Var, i50 i50Var) {
        super(k00Var, r02Var, w6Var, pn1Var, u40Var, z, gp1Var, i, xt2.f, z2, z3, z6, z4, z5);
        k00Var.getClass();
        w6Var.getClass();
        pn1Var.getClass();
        u40Var.getClass();
        gp1Var.getClass();
        if (i == 0) {
            throw null;
        }
        g22Var.getClass();
        hp1Var.getClass();
        vn0Var.getClass();
        zb3Var.getClass();
        this.H = g22Var;
        this.I = hp1Var;
        this.J = vn0Var;
        this.K = zb3Var;
        this.L = i50Var;
    }

    @Override // defpackage.l50
    public final j0 C() {
        return this.H;
    }

    @Override // defpackage.t02
    public final t02 K0(k00 k00Var, pn1 pn1Var, u40 u40Var, r02 r02Var, int i, gp1 gp1Var) {
        k00Var.getClass();
        pn1Var.getClass();
        u40Var.getClass();
        if (i == 0) {
            throw null;
        }
        gp1Var.getClass();
        return new s50(k00Var, r02Var, getAnnotations(), pn1Var, u40Var, this.m, gp1Var, i, this.u, this.v, isExternal(), this.y, this.w, this.H, this.I, this.J, this.K, this.L);
    }

    @Override // defpackage.l50
    public final vn0 X() {
        return this.J;
    }

    @Override // defpackage.l50
    public final hp1 i0() {
        return this.I;
    }

    @Override // defpackage.t02, defpackage.il1
    public final boolean isExternal() {
        return ul0.E.c(this.H.k).booleanValue();
    }

    @Override // defpackage.l50
    public final i50 n() {
        return this.L;
    }
}
