package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m30 extends q30 implements jz, qj2 {
    public final ks2 i;
    public final boolean j;

    public m30(ks2 ks2Var, boolean z) {
        this.i = ks2Var;
        this.j = z;
    }

    @Override // defpackage.jz
    public final ea3 k(ed1 ed1Var) {
        ed1Var.getClass();
        return a21.O(ed1Var.m0(), this.j);
    }

    @Override // defpackage.q30, defpackage.ed1
    public final boolean k0() {
        return false;
    }

    @Override // defpackage.jz
    public final boolean m() {
        ks2 ks2Var = this.i;
        ks2Var.h0();
        return ks2Var.h0().c() instanceof h73;
    }

    @Override // defpackage.ks2
    /* renamed from: q0 */
    public final ks2 n0(boolean z) {
        return z ? this.i.n0(z) : this;
    }

    @Override // defpackage.ks2
    /* renamed from: r0 */
    public final ks2 p0(f63 f63Var) {
        f63Var.getClass();
        return new m30(this.i.p0(f63Var), this.j);
    }

    @Override // defpackage.q30
    public final ks2 s0() {
        return this.i;
    }

    @Override // defpackage.ks2
    public final String toString() {
        return this.i + " & Any";
    }

    @Override // defpackage.q30
    public final q30 u0(ks2 ks2Var) {
        return new m30(ks2Var, this.j);
    }
}
