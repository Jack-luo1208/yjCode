package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class r30 extends q30 {
    public final ks2 i;

    public r30(ks2 ks2Var) {
        this.i = ks2Var;
    }

    @Override // defpackage.ks2
    /* renamed from: q0 */
    public final ks2 n0(boolean z) {
        return z == k0() ? this : this.i.n0(z).p0(e0());
    }

    @Override // defpackage.ks2
    /* renamed from: r0 */
    public final ks2 p0(f63 f63Var) {
        f63Var.getClass();
        return f63Var != e0() ? new ns2(this, f63Var) : this;
    }

    @Override // defpackage.q30
    public final ks2 s0() {
        return this.i;
    }
}
