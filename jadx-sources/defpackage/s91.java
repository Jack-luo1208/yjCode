package defpackage;

/* loaded from: classes.dex */
public final class s91 implements jr0 {
    public final /* synthetic */ int h;
    public final u91 i;

    public /* synthetic */ s91(u91 u91Var, int i) {
        this.h = i;
        this.i = u91Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        u91 u91Var = this.i;
        switch (i) {
            case 0:
                return new t91(u91Var);
            default:
                return u91Var.v();
        }
    }
}
