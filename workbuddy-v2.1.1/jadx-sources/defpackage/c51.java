package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c51 extends x41 {
    public final e51 o;
    public final d51 p;
    public final hp q;
    public final Object r;

    public c51(e51 e51Var, d51 d51Var, hp hpVar, Object obj) {
        this.o = e51Var;
        this.p = d51Var;
        this.q = hpVar;
        this.r = obj;
    }

    @Override // defpackage.x41
    public final boolean r() {
        return false;
    }

    @Override // defpackage.x41
    public final void s(Throwable th) {
        hp hpVar = this.q;
        hp G = e51.G(hpVar);
        e51 e51Var = this.o;
        d51 d51Var = this.p;
        Object obj = this.r;
        if (G == null || !e51Var.T(d51Var, G, obj)) {
            d51Var.h.e(new ig1(2), 2);
            hp G2 = e51.G(hpVar);
            if (G2 == null || !e51Var.T(d51Var, G2, obj)) {
                e51Var.e(e51Var.q(d51Var, obj));
            }
        }
    }
}
