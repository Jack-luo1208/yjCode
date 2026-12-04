package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b51 extends sn {
    public final e51 r;

    public b51(pw pwVar, e51 e51Var) {
        super(1, pwVar);
        this.r = e51Var;
    }

    @Override // defpackage.sn
    public final String A() {
        return "AwaitContinuation";
    }

    @Override // defpackage.sn
    public final Throwable q(e51 e51Var) {
        Throwable e;
        Object x = this.r.x();
        return (!(x instanceof d51) || (e = ((d51) x).e()) == null) ? x instanceof vt ? ((vt) x).a : e51Var.n() : e;
    }
}
