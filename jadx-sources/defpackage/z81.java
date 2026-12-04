package defpackage;

/* loaded from: classes.dex */
public final class z81 implements jr0 {
    public final /* synthetic */ int h;
    public final d91 i;

    public /* synthetic */ z81(d91 d91Var, int i) {
        this.h = i;
        this.i = d91Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        d91 d91Var = this.i;
        switch (i) {
            case 0:
                return new c91(d91Var);
            default:
                return ir0.p(d91Var.i);
        }
    }
}
