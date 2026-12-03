package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tp1 extends op1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ tp1(int i, int i2) {
        this.b = i2;
        this.c = i;
    }

    @Override // defpackage.op1
    public final void a(yp1 yp1Var) {
        int i = this.b;
        int i2 = this.c;
        yp1Var.getClass();
        switch (i) {
            case 0:
                yp1Var.b.remove(i2);
                yp1Var.d.remove(i2);
                break;
            case 1:
                yp1Var.g(i2);
                break;
            case 2:
                yp1Var.h(i2);
                break;
            case 3:
                l5 l5Var = (l5) yp1Var.b.get(i2);
                if (l5Var != null && !(l5Var instanceof y02)) {
                    w82.g("Animated node connected to view [?] should be of type PropsAnimatedNode");
                    break;
                }
                break;
            case 4:
                yp1Var.r(i2);
                break;
            default:
                yp1Var.t(i2);
                break;
        }
    }
}
