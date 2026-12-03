package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zs1 extends q30 implements jz {
    public final ks2 i;

    public zs1(ks2 ks2Var) {
        ks2Var.getClass();
        this.i = ks2Var;
    }

    @Override // defpackage.jz
    public final ea3 k(ed1 ed1Var) {
        ed1Var.getClass();
        ea3 m0 = ed1Var.m0();
        if (!u73.f(m0) && !u73.e(m0)) {
            return m0;
        }
        if (m0 instanceof ks2) {
            ks2 ks2Var = (ks2) m0;
            ks2 n0 = ks2Var.n0(false);
            return !u73.f(ks2Var) ? n0 : new zs1(n0);
        }
        if (!(m0 instanceof wl0)) {
            ka1.a();
            return null;
        }
        wl0 wl0Var = (wl0) m0;
        ks2 ks2Var2 = wl0Var.i;
        ks2 n02 = ks2Var2.n0(false);
        if (u73.f(ks2Var2)) {
            n02 = new zs1(n02);
        }
        ks2 ks2Var3 = wl0Var.j;
        ks2 n03 = ks2Var3.n0(false);
        if (u73.f(ks2Var3)) {
            n03 = new zs1(n03);
        }
        return f00.r0(m83.r(n02, n03), f00.H(m0));
    }

    @Override // defpackage.q30, defpackage.ed1
    public final boolean k0() {
        return false;
    }

    @Override // defpackage.jz
    public final boolean m() {
        return true;
    }

    @Override // defpackage.ks2, defpackage.ea3
    public final ea3 p0(f63 f63Var) {
        f63Var.getClass();
        return new zs1(this.i.p0(f63Var));
    }

    @Override // defpackage.ks2
    /* renamed from: q0 */
    public final ks2 n0(boolean z) {
        return z ? this.i.n0(true) : this;
    }

    @Override // defpackage.ks2
    /* renamed from: r0 */
    public final ks2 p0(f63 f63Var) {
        f63Var.getClass();
        return new zs1(this.i.p0(f63Var));
    }

    @Override // defpackage.q30
    public final ks2 s0() {
        return this.i;
    }

    @Override // defpackage.q30
    public final q30 u0(ks2 ks2Var) {
        return new zs1(ks2Var);
    }
}
