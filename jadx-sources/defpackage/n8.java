package defpackage;

import android.view.Window;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n8 implements aw, xm1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ z8 i;

    public /* synthetic */ n8(z8 z8Var, int i) {
        this.h = i;
        this.i = z8Var;
    }

    @Override // defpackage.xm1
    public void b(hm1 hm1Var, boolean z) {
        y8 y8Var;
        int i = this.h;
        z8 z8Var = this.i;
        switch (i) {
            case 1:
                z8Var.r(hm1Var);
                break;
            default:
                hm1 k = hm1Var.k();
                int i2 = 0;
                boolean z2 = k != hm1Var;
                if (z2) {
                    hm1Var = k;
                }
                y8[] y8VarArr = z8Var.S;
                int length = y8VarArr != null ? y8VarArr.length : 0;
                while (true) {
                    if (i2 >= length) {
                        y8Var = null;
                    } else {
                        y8Var = y8VarArr[i2];
                        if (y8Var == null || y8Var.h != hm1Var) {
                            i2++;
                        }
                    }
                }
                if (y8Var != null) {
                    if (!z2) {
                        z8Var.s(y8Var, z);
                        break;
                    } else {
                        z8Var.q(y8Var.a, y8Var, k);
                        z8Var.s(y8Var, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.xm1
    public boolean r(hm1 hm1Var) {
        Window.Callback callback;
        int i = this.h;
        z8 z8Var = this.i;
        switch (i) {
            case 1:
                Window.Callback callback2 = z8Var.s.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, hm1Var);
                    break;
                }
                break;
            default:
                if (hm1Var == hm1Var.k() && z8Var.M && (callback = z8Var.s.getCallback()) != null && !z8Var.X) {
                    callback.onMenuOpened(108, hm1Var);
                    break;
                }
                break;
        }
        return true;
    }
}
