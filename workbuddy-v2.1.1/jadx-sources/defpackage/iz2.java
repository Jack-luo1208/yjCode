package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iz2 extends Animation {
    public final /* synthetic */ int h;
    public final /* synthetic */ yb2 i;

    public /* synthetic */ iz2(yb2 yb2Var, int i) {
        this.h = i;
        this.i = yb2Var;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        int i = this.h;
        yb2 yb2Var = this.i;
        switch (i) {
            case 0:
                boolean z = yb2Var.N;
                int i2 = yb2Var.E;
                if (!z) {
                    i2 -= Math.abs(yb2Var.D);
                }
                yb2Var.setTargetOffsetTopAndBottom((yb2Var.C + ((int) ((i2 - r3) * f))) - yb2Var.A.getTop());
                up upVar = yb2Var.G;
                float f2 = 1.0f - f;
                tp tpVar = upVar.h;
                if (f2 != tpVar.p) {
                    tpVar.p = f2;
                }
                upVar.invalidateSelf();
                break;
            default:
                yb2Var.h(f);
                break;
        }
    }
}
