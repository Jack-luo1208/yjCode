package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l70 extends p73 {
    public final p73 b;
    public final p73 c;

    public l70(p73 p73Var, p73 p73Var2) {
        this.b = p73Var;
        this.c = p73Var2;
    }

    @Override // defpackage.p73
    public final boolean a() {
        return this.b.a() || this.c.a();
    }

    @Override // defpackage.p73
    public final boolean b() {
        return this.b.b() || this.c.b();
    }

    @Override // defpackage.p73
    public final w6 c(w6 w6Var) {
        w6Var.getClass();
        return this.c.c(this.b.c(w6Var));
    }

    @Override // defpackage.p73
    public final m73 d(ed1 ed1Var) {
        m73 d = this.b.d(ed1Var);
        return d == null ? this.c.d(ed1Var) : d;
    }

    @Override // defpackage.p73
    public final ed1 f(ed1 ed1Var, ib3 ib3Var) {
        ed1Var.getClass();
        ib3Var.getClass();
        return this.c.f(this.b.f(ed1Var, ib3Var), ib3Var);
    }
}
