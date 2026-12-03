package defpackage;

import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class o20 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ b30 i;
    public final /* synthetic */ du2 j;

    public /* synthetic */ o20(b30 b30Var, du2 du2Var, int i) {
        this.h = i;
        this.i = b30Var;
        this.j = du2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        du2 du2Var = this.j;
        b30 b30Var = this.i;
        switch (i) {
            case 0:
                b30Var.a(du2Var);
                break;
            case 1:
                if (b30Var.b.contains(du2Var)) {
                    int i2 = du2Var.a;
                    View view = du2Var.c.O;
                    view.getClass();
                    jv1.a(i2, view, b30Var.a);
                    break;
                }
                break;
            default:
                b30Var.b.remove(du2Var);
                b30Var.c.remove(du2Var);
                break;
        }
    }
}
