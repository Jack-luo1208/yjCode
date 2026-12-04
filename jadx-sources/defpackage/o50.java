package defpackage;

/* loaded from: classes.dex */
public final class o50 implements jr0 {
    public final /* synthetic */ int h;
    public final p50 i;
    public final q50 j;

    public /* synthetic */ o50(p50 p50Var, q50 q50Var, int i) {
        this.h = i;
        this.i = p50Var;
        this.j = q50Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        q50 q50Var = this.j;
        p50 p50Var = this.i;
        switch (i) {
            case 0:
                return mq2.o0(p50Var.a.keySet(), q50Var.o());
            default:
                return mq2.o0(p50Var.b.keySet(), q50Var.p());
        }
    }
}
