package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fl extends aw1 implements zv1 {
    public final al n;
    public final jp0 o;
    public final l p;
    public e22 q;
    public r50 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl(xo0 xo0Var, sh1 sh1Var, vn1 vn1Var, e22 e22Var, al alVar) {
        super(vn1Var, xo0Var);
        xo0Var.getClass();
        vn1Var.getClass();
        this.n = alVar;
        l22 l22Var = e22Var.k;
        l22Var.getClass();
        k22 k22Var = e22Var.l;
        k22Var.getClass();
        jp0 jp0Var = new jp0(l22Var, k22Var);
        this.o = jp0Var;
        this.p = new l(e22Var, jp0Var, alVar, new y63(this, 15));
        this.q = e22Var;
    }

    public final void J0(w40 w40Var) {
        w40Var.getClass();
        e22 e22Var = this.q;
        if (e22Var == null) {
            w82.r("Repeated call to DeserializedPackageFragmentImpl::initialize");
            return;
        }
        this.q = null;
        c22 c22Var = e22Var.m;
        c22Var.getClass();
        this.r = new r50(this, c22Var, this.o, this.n, null, w40Var, "scope of " + this, new y0(10, this));
    }

    @Override // defpackage.zv1
    public final sl1 c0() {
        r50 r50Var = this.r;
        if (r50Var != null) {
            return r50Var;
        }
        a21.Z("_memberScope");
        throw null;
    }

    @Override // defpackage.aw1, defpackage.l00
    public final String toString() {
        StringBuilder sb = new StringBuilder("builtins package fragment for ");
        sb.append(this.l);
        sb.append(" from ");
        int i = t40.a;
        vn1 d = r40.d(this);
        d.getClass();
        sb.append(d);
        return sb.toString();
    }
}
