package defpackage;

/* loaded from: classes.dex */
public final class p91 implements jr0 {
    public final /* synthetic */ int h;
    public final r91 i;

    public /* synthetic */ p91(r91 r91Var, int i) {
        this.h = i;
        this.i = r91Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        r91 r91Var = this.i;
        switch (i) {
            case 0:
                return new q91(r91Var);
            default:
                return r91Var.v();
        }
    }
}
