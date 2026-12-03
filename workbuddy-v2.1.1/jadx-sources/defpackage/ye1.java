package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ye1 extends ed1 {
    public final sh1 i;
    public final jr0 j;
    public final qh1 k;

    public ye1(sh1 sh1Var, jr0 jr0Var) {
        sh1Var.getClass();
        this.i = sh1Var;
        this.j = jr0Var;
        this.k = new qh1(sh1Var, jr0Var);
    }

    @Override // defpackage.ed1
    public final sl1 c0() {
        return n0().c0();
    }

    @Override // defpackage.ed1
    public final List d0() {
        return n0().d0();
    }

    @Override // defpackage.ed1
    public final f63 e0() {
        return n0().e0();
    }

    @Override // defpackage.ed1
    public final k63 h0() {
        return n0().h0();
    }

    @Override // defpackage.ed1
    public final boolean k0() {
        return n0().k0();
    }

    @Override // defpackage.ed1
    public final ed1 l0(kd1 kd1Var) {
        kd1Var.getClass();
        return new ye1(this.i, new d1(kd1Var, this, 17, false));
    }

    @Override // defpackage.ed1
    public final ea3 m0() {
        ed1 n0 = n0();
        while (n0 instanceof ye1) {
            n0 = ((ye1) n0).n0();
        }
        n0.getClass();
        return (ea3) n0;
    }

    public final ed1 n0() {
        return (ed1) this.k.invoke();
    }

    public final String toString() {
        qh1 qh1Var = this.k;
        return (qh1Var.j == rh1.h || qh1Var.j == rh1.i) ? "<Not computed yet>" : n0().toString();
    }
}
