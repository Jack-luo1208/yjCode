package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class r70 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ u70 i;

    public /* synthetic */ r70(u70 u70Var, int i) {
        this.h = i;
        this.i = u70Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        u70 u70Var = this.i;
        switch (i) {
            case 0:
                return new t70(u70Var);
            case 1:
                return u70Var.a.l(u70Var.e);
            default:
                return u70Var.a.l(u70Var.f);
        }
    }
}
