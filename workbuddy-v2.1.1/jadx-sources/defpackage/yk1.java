package defpackage;

import com.google.android.material.button.MaterialButton;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yk1 extends pa3 {
    public final int f;

    public yk1(int i) {
        this.f = i;
    }

    @Override // defpackage.pa3
    public final float M(gr2 gr2Var) {
        float[] fArr = ((zk1) gr2Var).J;
        if (fArr != null) {
            return fArr[this.f];
        }
        return 0.0f;
    }

    @Override // defpackage.pa3
    public final void u0(gr2 gr2Var, float f) {
        zk1 zk1Var = (zk1) gr2Var;
        float[] fArr = zk1Var.J;
        if (fArr != null) {
            int i = this.f;
            if (fArr[i] != f) {
                fArr[i] = f;
                ej ejVar = zk1Var.L;
                if (ejVar != null) {
                    float i2 = zk1Var.i();
                    MaterialButton materialButton = (MaterialButton) ejVar.i;
                    int i3 = (int) (i2 * 0.11f);
                    if (materialButton.E != i3) {
                        materialButton.E = i3;
                        materialButton.j();
                        materialButton.invalidate();
                    }
                }
                zk1Var.invalidateSelf();
            }
        }
    }
}
