package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class uu2 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ of2 i;

    public /* synthetic */ uu2(of2 of2Var, int i) {
        this.h = i;
        this.i = of2Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i;
        int i2 = this.h;
        of2 of2Var = this.i;
        switch (i2) {
            case 0:
                i = of2Var.h;
                of2Var.h = i + 1;
                break;
            default:
                i = of2Var.h;
                of2Var.h = i + 1;
                break;
        }
        return Integer.valueOf(i);
    }
}
