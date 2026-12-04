package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zl0 extends wl0 implements x73 {
    public final wl0 k;
    public final ed1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl0(wl0 wl0Var, ed1 ed1Var) {
        super(wl0Var.i, wl0Var.j);
        wl0Var.getClass();
        ed1Var.getClass();
        this.k = wl0Var;
        this.l = ed1Var;
    }

    @Override // defpackage.x73
    public final ea3 L() {
        return this.k;
    }

    @Override // defpackage.x73
    public final ed1 g() {
        return this.l;
    }

    @Override // defpackage.ed1
    public final ed1 l0(kd1 kd1Var) {
        kd1Var.getClass();
        wl0 wl0Var = this.k;
        wl0Var.getClass();
        ed1 ed1Var = this.l;
        ed1Var.getClass();
        return new zl0(wl0Var, ed1Var);
    }

    @Override // defpackage.ea3
    public final ea3 n0(boolean z) {
        return f00.r0(this.k.n0(z), this.l.m0().n0(z));
    }

    @Override // defpackage.ea3
    /* renamed from: o0 */
    public final ea3 l0(kd1 kd1Var) {
        kd1Var.getClass();
        wl0 wl0Var = this.k;
        wl0Var.getClass();
        ed1 ed1Var = this.l;
        ed1Var.getClass();
        return new zl0(wl0Var, ed1Var);
    }

    @Override // defpackage.ea3
    public final ea3 p0(f63 f63Var) {
        f63Var.getClass();
        return f00.r0(this.k.p0(f63Var), this.l);
    }

    @Override // defpackage.wl0
    public final ks2 q0() {
        return this.k.q0();
    }

    @Override // defpackage.wl0
    public final String r0(m40 m40Var, m40 m40Var2) {
        li liVar = m40Var2.a.m;
        v91 v91Var = p40.Y[11];
        liVar.getClass();
        v91Var.getClass();
        return ((Boolean) liVar.a).booleanValue() ? m40Var.W(this.l) : this.k.r0(m40Var, m40Var2);
    }

    @Override // defpackage.wl0
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.l + ")] " + this.k;
    }
}
