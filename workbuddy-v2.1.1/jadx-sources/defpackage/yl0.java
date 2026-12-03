package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yl0 extends wl0 implements jz {
    @Override // defpackage.jz
    public final ea3 k(ed1 ed1Var) {
        ea3 r;
        ed1Var.getClass();
        ea3 m0 = ed1Var.m0();
        if (m0 instanceof wl0) {
            r = m0;
        } else {
            if (!(m0 instanceof ks2)) {
                ka1.a();
                return null;
            }
            ks2 ks2Var = (ks2) m0;
            r = m83.r(ks2Var, ks2Var.n0(true));
        }
        return f00.O(r, m0);
    }

    @Override // defpackage.ed1
    public final ed1 l0(kd1 kd1Var) {
        kd1Var.getClass();
        ks2 ks2Var = this.i;
        ks2Var.getClass();
        ks2 ks2Var2 = this.j;
        ks2Var2.getClass();
        return new yl0(ks2Var, ks2Var2);
    }

    @Override // defpackage.jz
    public final boolean m() {
        ks2 ks2Var = this.i;
        return (ks2Var.h0().c() instanceof h73) && a21.h(ks2Var.h0(), this.j.h0());
    }

    @Override // defpackage.ea3
    public final ea3 n0(boolean z) {
        return m83.r(this.i.n0(z), this.j.n0(z));
    }

    @Override // defpackage.ea3
    /* renamed from: o0 */
    public final ea3 l0(kd1 kd1Var) {
        kd1Var.getClass();
        ks2 ks2Var = this.i;
        ks2Var.getClass();
        ks2 ks2Var2 = this.j;
        ks2Var2.getClass();
        return new yl0(ks2Var, ks2Var2);
    }

    @Override // defpackage.ea3
    public final ea3 p0(f63 f63Var) {
        f63Var.getClass();
        return m83.r(this.i.p0(f63Var), this.j.p0(f63Var));
    }

    @Override // defpackage.wl0
    public final ks2 q0() {
        return this.i;
    }

    @Override // defpackage.wl0
    public final String r0(m40 m40Var, m40 m40Var2) {
        boolean o = m40Var2.a.o();
        ks2 ks2Var = this.j;
        ks2 ks2Var2 = this.i;
        if (!o) {
            return m40Var.F(m40Var.W(ks2Var2), m40Var.W(ks2Var), ij.o(this));
        }
        return "(" + m40Var.W(ks2Var2) + ".." + m40Var.W(ks2Var) + ')';
    }

    @Override // defpackage.wl0
    public final String toString() {
        return "(" + this.i + ".." + this.j + ')';
    }
}
