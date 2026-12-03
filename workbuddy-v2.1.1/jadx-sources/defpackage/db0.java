package defpackage;

import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class db0 extends pa3 {
    public final /* synthetic */ int f;

    public /* synthetic */ db0(int i) {
        this.f = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pa3
    public final float M(gr2 gr2Var) {
        switch (this.f) {
            case 0:
                return ((View) gr2Var).getAlpha();
            case 1:
                return ((View) gr2Var).getScaleX();
            case 2:
                return ((View) gr2Var).getScaleY();
            case 3:
                return ((View) gr2Var).getRotation();
            case 4:
                return ((View) gr2Var).getRotationX();
            default:
                return ((View) gr2Var).getRotationY();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pa3
    public final void u0(gr2 gr2Var, float f) {
        switch (this.f) {
            case 0:
                ((View) gr2Var).setAlpha(f);
                break;
            case 1:
                ((View) gr2Var).setScaleX(f);
                break;
            case 2:
                ((View) gr2Var).setScaleY(f);
                break;
            case 3:
                ((View) gr2Var).setRotation(f);
                break;
            case 4:
                ((View) gr2Var).setRotationX(f);
                break;
            default:
                ((View) gr2Var).setRotationY(f);
                break;
        }
    }
}
