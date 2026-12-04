package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q53 extends m53 {
    public final /* synthetic */ int a;
    public l53 b;

    public /* synthetic */ q53() {
        this.a = 1;
    }

    public /* synthetic */ q53(l53 l53Var, int i) {
        this.a = i;
        this.b = l53Var;
    }

    @Override // defpackage.m53, defpackage.k53
    public void b(l53 l53Var) {
        switch (this.a) {
            case 1:
                r53 r53Var = (r53) this.b;
                if (!r53Var.P) {
                    r53Var.N();
                    r53Var.P = true;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.m53, defpackage.k53
    public void e(l53 l53Var) {
        switch (this.a) {
            case 1:
                r53 r53Var = (r53) this.b;
                int i = r53Var.O - 1;
                r53Var.O = i;
                if (i == 0) {
                    r53Var.P = false;
                    r53Var.n();
                }
                l53Var.C(this);
                break;
            case 2:
                this.b.F();
                l53Var.C(this);
                break;
        }
    }

    @Override // defpackage.m53, defpackage.k53
    public void g(l53 l53Var) {
        switch (this.a) {
            case 0:
                r53 r53Var = (r53) this.b;
                r53Var.M.remove(l53Var);
                if (!r53Var.u()) {
                    r53Var.z(r53Var, w82.k, false);
                    r53Var.z = true;
                    r53Var.z(r53Var, w82.j, false);
                    break;
                }
                break;
        }
    }
}
