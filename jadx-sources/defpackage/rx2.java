package defpackage;

/* loaded from: classes.dex */
public final class rx2 implements jr0 {
    public final /* synthetic */ int h;
    public final sx2 i;

    public /* synthetic */ rx2(sx2 sx2Var, int i) {
        this.h = i;
        this.i = sx2Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        sx2 sx2Var = this.i;
        switch (i) {
            case 0:
                g50 g50Var = sx2Var.b;
                return vs.P(n20.r(g50Var), n20.s(g50Var));
            default:
                return sx2Var.c ? vs.Q(n20.q(sx2Var.b)) : zc0.h;
        }
    }
}
