package defpackage;

import android.util.Log;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uf0 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ xf0 i;

    public /* synthetic */ uf0(xf0 xf0Var, int i) {
        this.h = i;
        this.i = xf0Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        xf0 xf0Var = this.i;
        switch (i) {
            case 0:
                xw xwVar = (xw) xf0Var.e.getValue();
                oc0 oc0Var = new oc0((no0) xf0Var.d.getValue());
                c72 c72Var = (c72) xwVar;
                c72Var.getClass();
                c72Var.h = oc0Var;
                break;
            default:
                ((no0) xf0Var.d.getValue()).getClass();
                ((c72) ((xw) xf0Var.e.getValue())).h = null;
                try {
                    wu1.f((ey) xf0Var.f.getValue(), new lw(1));
                } catch (IllegalStateException unused) {
                    Log.e("xf0", "The scope does not have a job in it");
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
