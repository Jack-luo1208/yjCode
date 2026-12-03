package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class w20 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ du2 i;
    public final /* synthetic */ z20 j;

    public /* synthetic */ w20(du2 du2Var, z20 z20Var, int i) {
        this.h = i;
        this.i = du2Var;
        this.j = z20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        z20 z20Var = this.j;
        du2 du2Var = this.i;
        switch (i) {
            case 0:
                if (up0.L(2)) {
                    Log.v("FragmentManager", "Transition for operation " + du2Var + " has completed");
                }
                du2Var.c(z20Var);
                break;
            default:
                if (up0.L(2)) {
                    Log.v("FragmentManager", "Transition for operation " + du2Var + " has completed");
                }
                du2Var.c(z20Var);
                break;
        }
    }
}
