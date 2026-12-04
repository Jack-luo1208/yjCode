package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class co extends p73 {
    public final /* synthetic */ int b;
    public final p73 c;

    public /* synthetic */ co(p73 p73Var, int i) {
        this.b = i;
        this.c = p73Var;
    }

    @Override // defpackage.p73
    public boolean a() {
        switch (this.b) {
            case 0:
                return this.c.a();
            default:
                return super.a();
        }
    }

    @Override // defpackage.p73
    public boolean b() {
        switch (this.b) {
            case 0:
                return true;
            default:
                return super.b();
        }
    }

    @Override // defpackage.p73
    public final w6 c(w6 w6Var) {
        int i = this.b;
        p73 p73Var = this.c;
        w6Var.getClass();
        switch (i) {
        }
        return p73Var.c(w6Var);
    }

    @Override // defpackage.p73
    public final m73 d(ed1 ed1Var) {
        int i = this.b;
        p73 p73Var = this.c;
        switch (i) {
            case 0:
                m73 d = p73Var.d(ed1Var);
                if (d == null) {
                    return null;
                }
                cr c = ed1Var.h0().c();
                return zk2.f(d, c instanceof h73 ? (h73) c : null);
            default:
                return p73Var.d(ed1Var);
        }
    }

    @Override // defpackage.p73
    public final boolean e() {
        int i = this.b;
        p73 p73Var = this.c;
        switch (i) {
        }
        return p73Var.e();
    }

    @Override // defpackage.p73
    public final ed1 f(ed1 ed1Var, ib3 ib3Var) {
        int i = this.b;
        p73 p73Var = this.c;
        ed1Var.getClass();
        ib3Var.getClass();
        switch (i) {
        }
        return p73Var.f(ed1Var, ib3Var);
    }
}
