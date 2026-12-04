package defpackage;

/* loaded from: classes.dex */
public final class m50 implements jr0 {
    public final /* synthetic */ int h;
    public final jr0 i;

    public /* synthetic */ m50(jr0 jr0Var, int i) {
        this.h = i;
        this.i = jr0Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        jr0 jr0Var = this.i;
        switch (i) {
            case 0:
                return us.K0((Iterable) jr0Var.invoke());
            default:
                sl1 sl1Var = (sl1) jr0Var.invoke();
                return sl1Var instanceof se1 ? ((se1) sl1Var).h() : sl1Var;
        }
    }
}
