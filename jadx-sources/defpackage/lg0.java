package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class lg0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ mg0 i;

    public /* synthetic */ lg0(mg0 mg0Var, int i) {
        this.h = i;
        this.i = mg0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        mg0 mg0Var = this.i;
        switch (i) {
            case 0:
                mg0Var.measureAndLayout();
                break;
            default:
                if (mg0Var.isAttachedToWindow() && mg0Var.isLayoutRequested()) {
                    mg0Var.measureAndLayout();
                    break;
                }
                break;
        }
    }
}
