package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mc0 extends bq1 {
    public final TextView u;
    public final hc0 v;
    public boolean w = true;

    public mc0(TextView textView) {
        this.u = textView;
        this.v = new hc0(textView);
    }

    @Override // defpackage.bq1
    public final boolean G() {
        return this.w;
    }

    @Override // defpackage.bq1
    public final void N(boolean z) {
        if (z) {
            TextView textView = this.u;
            textView.setTransformationMethod(T(textView.getTransformationMethod()));
        }
    }

    @Override // defpackage.bq1
    public final void O(boolean z) {
        this.w = z;
        TextView textView = this.u;
        textView.setTransformationMethod(T(textView.getTransformationMethod()));
        textView.setFilters(y(textView.getFilters()));
    }

    @Override // defpackage.bq1
    public final TransformationMethod T(TransformationMethod transformationMethod) {
        return this.w ? ((transformationMethod instanceof rc0) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new rc0(transformationMethod) : transformationMethod instanceof rc0 ? ((rc0) transformationMethod).h : transformationMethod;
    }

    @Override // defpackage.bq1
    public final InputFilter[] y(InputFilter[] inputFilterArr) {
        if (!this.w) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof hc0) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            hc0 hc0Var = this.v;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = hc0Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == hc0Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }
}
