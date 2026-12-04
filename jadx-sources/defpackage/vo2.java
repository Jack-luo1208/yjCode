package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vo2 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ fz i;

    public /* synthetic */ vo2(fz fzVar, int i) {
        this.h = i;
        this.i = fzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        fz fzVar = this.i;
        switch (i) {
            case 0:
                fzVar.t();
                break;
            default:
                xy xyVar = fzVar.a0;
                if (xyVar instanceof py2) {
                    xyVar.b(null);
                    break;
                }
                break;
        }
    }
}
