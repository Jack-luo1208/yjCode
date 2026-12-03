package defpackage;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nc0 extends bq1 {
    public final mc0 u;

    public nc0(TextView textView) {
        this.u = new mc0(textView);
    }

    @Override // defpackage.bq1
    public final boolean G() {
        return this.u.w;
    }

    @Override // defpackage.bq1
    public final void N(boolean z) {
        if (ac0.k != null) {
            this.u.N(z);
        }
    }

    @Override // defpackage.bq1
    public final void O(boolean z) {
        boolean z2 = ac0.k != null;
        mc0 mc0Var = this.u;
        if (z2) {
            mc0Var.O(z);
        } else {
            mc0Var.w = z;
        }
    }

    @Override // defpackage.bq1
    public final TransformationMethod T(TransformationMethod transformationMethod) {
        return !(ac0.k != null) ? transformationMethod : this.u.T(transformationMethod);
    }

    @Override // defpackage.bq1
    public final InputFilter[] y(InputFilter[] inputFilterArr) {
        return !(ac0.k != null) ? inputFilterArr : this.u.y(inputFilterArr);
    }
}
