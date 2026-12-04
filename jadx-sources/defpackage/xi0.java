package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xi0 implements rm {
    public final /* synthetic */ int h;
    public final /* synthetic */ h02 i;
    public final /* synthetic */ fj0 j;

    public /* synthetic */ xi0(h02 h02Var, fj0 fj0Var, int i) {
        this.h = i;
        this.i = h02Var;
        this.j = fj0Var;
    }

    @Override // defpackage.rm
    public final void onFailure(km kmVar, IOException iOException) {
        switch (this.h) {
            case 0:
                String str = gj0.a;
                Log.e(str, String.valueOf(iOException.getMessage()));
                this.i.reject(str, iOException.getMessage(), iOException);
                break;
            default:
                if (!((vd2) kmVar).s) {
                    String str2 = gj0.a;
                    Log.e(str2, String.valueOf(iOException.getMessage()));
                    this.i.reject(str2, iOException.getMessage(), iOException);
                    break;
                } else {
                    this.i.resolve((Object) null);
                    break;
                }
        }
    }

    @Override // defpackage.rm
    public final void onResponse(km kmVar, xi2 xi2Var) {
        int i = this.h;
        h02 h02Var = this.i;
        fj0 fj0Var = this.j;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                yi2 yi2Var = xi2Var.o;
                bundle.putString("body", yi2Var != null ? yi2Var.u() : null);
                bundle.putInt("status", xi2Var.l);
                bundle.putBundle("headers", fj0.j(fj0Var, xi2Var.n));
                xi2Var.close();
                h02Var.resolve(bundle);
                break;
            default:
                Bundle bundle2 = new Bundle();
                yi2 yi2Var2 = xi2Var.o;
                bundle2.putString("body", yi2Var2 != null ? yi2Var2.u() : null);
                bundle2.putInt("status", xi2Var.l);
                bundle2.putBundle("headers", fj0.j(fj0Var, xi2Var.n));
                xi2Var.close();
                h02Var.resolve(bundle2);
                break;
        }
    }
}
