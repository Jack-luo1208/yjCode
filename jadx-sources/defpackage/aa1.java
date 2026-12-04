package defpackage;

/* loaded from: classes.dex */
public final class aa1 implements jr0 {
    public final /* synthetic */ int h;
    public final ba1 i;

    public /* synthetic */ aa1(ba1 ba1Var, int i) {
        this.h = i;
        this.i = ba1Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        ba1 ba1Var = this.i;
        switch (i) {
            case 0:
                x02 e = ba1Var.w().r().e();
                return e == null ? n20.p(ba1Var.w().r(), js1.j) : e;
            default:
                return aq1.f(ba1Var, false);
        }
    }
}
