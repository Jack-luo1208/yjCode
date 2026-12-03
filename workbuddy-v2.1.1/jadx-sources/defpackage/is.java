package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class is extends v {
    public final nq2 h;
    public final m11 i;
    public final /* synthetic */ int j;

    public is(oz1 oz1Var, nq2 nq2Var, m11 m11Var, int i) {
        this.j = i;
        oz1Var.getClass();
        this.h = nq2Var;
        this.i = m11Var;
        ir0.d0();
        this.a = nq2Var.f;
        ir0.d0();
        m11Var.a(nq2Var);
        ir0.d0();
        oz1Var.b(new n0(0, this), nq2Var);
    }

    @Override // defpackage.v, defpackage.sz
    public Object a() {
        switch (this.j) {
            case 0:
                return j10.m((j10) super.a());
            default:
                return super.a();
        }
    }

    @Override // defpackage.v
    public void c(Object obj) {
        switch (this.j) {
            case 0:
                j10.n((j10) obj);
                break;
        }
    }

    @Override // defpackage.v, defpackage.sz
    public final boolean close() {
        if (!super.close()) {
            return false;
        }
        if (g()) {
            return true;
        }
        m11 m11Var = this.i;
        nq2 nq2Var = this.h;
        m11Var.h(nq2Var);
        nq2Var.e();
        return true;
    }

    public final void n(Object obj, int i, tf tfVar) {
        tfVar.getClass();
        boolean z = (i & 1) == 1;
        if (k(obj, z, tfVar.f) && z) {
            this.i.e(this.h);
        }
    }
}
