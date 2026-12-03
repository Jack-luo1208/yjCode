package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zo0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ dp0 i;

    public /* synthetic */ zo0(int i, dp0 dp0Var) {
        this.h = i;
        this.i = dp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        dp0 dp0Var = this.i;
        switch (i) {
            case 0:
                dp0Var.V();
                break;
            default:
                dp0Var.i(false);
                break;
        }
    }
}
