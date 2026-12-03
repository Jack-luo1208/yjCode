package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ab implements k3, rm {
    public final /* synthetic */ int h;
    public final /* synthetic */ sn i;

    public /* synthetic */ ab(sn snVar, int i) {
        this.h = i;
        this.i = snVar;
    }

    @Override // defpackage.k3
    public void a(Object obj) {
        sn snVar = this.i;
        if (snVar.t() instanceof ts1) {
            snVar.resumeWith(obj);
        }
    }

    @Override // defpackage.rm
    public void onFailure(km kmVar, IOException iOException) {
        int i = this.h;
        sn snVar = this.i;
        switch (i) {
            case 1:
                if (!(snVar.t() instanceof vn)) {
                    snVar.resumeWith(new cj2(iOException));
                    break;
                }
                break;
            default:
                if (!(snVar.t() instanceof vn)) {
                    snVar.resumeWith(new cj2(iOException));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.rm
    public void onResponse(km kmVar, xi2 xi2Var) {
        int i = this.h;
        sn snVar = this.i;
        switch (i) {
            case 1:
                snVar.resumeWith(xi2Var);
                break;
            default:
                snVar.resumeWith(xi2Var);
                break;
        }
    }
}
