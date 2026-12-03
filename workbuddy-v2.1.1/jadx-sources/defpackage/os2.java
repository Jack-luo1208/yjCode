package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class os2 extends q30 implements x73 {
    public final ks2 i;
    public final ed1 j;

    public os2(ks2 ks2Var, ed1 ed1Var) {
        ks2Var.getClass();
        ed1Var.getClass();
        this.i = ks2Var;
        this.j = ed1Var;
    }

    @Override // defpackage.x73
    public final ea3 L() {
        return this.i;
    }

    @Override // defpackage.x73
    public final ed1 g() {
        return this.j;
    }

    @Override // defpackage.ks2
    /* renamed from: q0 */
    public final ks2 n0(boolean z) {
        ea3 r0 = f00.r0(this.i.n0(z), this.j.m0().n0(z));
        r0.getClass();
        return (ks2) r0;
    }

    @Override // defpackage.ks2
    /* renamed from: r0 */
    public final ks2 p0(f63 f63Var) {
        f63Var.getClass();
        ea3 r0 = f00.r0(this.i.p0(f63Var), this.j);
        r0.getClass();
        return (ks2) r0;
    }

    @Override // defpackage.q30
    public final ks2 s0() {
        return this.i;
    }

    @Override // defpackage.ks2
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.j + ")] " + this.i;
    }

    @Override // defpackage.q30
    public final q30 u0(ks2 ks2Var) {
        return new os2(ks2Var, this.j);
    }

    @Override // defpackage.q30
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public final os2 l0(kd1 kd1Var) {
        kd1Var.getClass();
        ks2 ks2Var = this.i;
        ks2Var.getClass();
        ed1 ed1Var = this.j;
        ed1Var.getClass();
        return new os2(ks2Var, ed1Var);
    }
}
