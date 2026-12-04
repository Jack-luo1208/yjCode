package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rp1 extends op1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ rp1(int i, int i2, int i3) {
        this.b = i3;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.op1
    public final void a(yp1 yp1Var) {
        int i = this.b;
        int i2 = this.d;
        int i3 = this.c;
        yp1Var.getClass();
        switch (i) {
            case 0:
                yp1Var.b(i3, i2);
                break;
            case 1:
                yp1Var.c(i3, i2);
                break;
            case 2:
                yp1Var.e(i3, i2);
                break;
            default:
                yp1Var.f(i3, i2);
                break;
        }
    }
}
