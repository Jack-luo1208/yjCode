package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class d03 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ g03 i;

    public /* synthetic */ d03(g03 g03Var, int i) {
        this.h = i;
        this.i = g03Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        g03 g03Var = this.i;
        switch (i) {
            case 0:
                g03Var.f();
                break;
            case 1:
                g03Var.f();
                break;
            default:
                g03Var.requestLayout();
                break;
        }
    }
}
