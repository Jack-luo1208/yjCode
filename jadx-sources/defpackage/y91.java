package defpackage;

/* loaded from: classes.dex */
public final class y91 implements jr0 {
    public final /* synthetic */ int h;
    public final z91 i;

    public /* synthetic */ y91(z91 z91Var, int i) {
        this.h = i;
        this.i = z91Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        z91 z91Var = this.i;
        switch (i) {
            case 0:
                u02 b = z91Var.w().r().b();
                return b == null ? n20.o(z91Var.w().r(), js1.j) : b;
            default:
                return aq1.f(z91Var, true);
        }
    }
}
