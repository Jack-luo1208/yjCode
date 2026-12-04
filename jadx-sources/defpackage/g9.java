package defpackage;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g9 {
    public final TextView a;
    public final oc0 b;

    public g9(TextView textView) {
        this.a = textView;
        this.b = new oc0(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((bq1) this.b.i).y(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, b42.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            d(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z) {
        ((bq1) this.b.i).N(z);
    }

    public final void d(boolean z) {
        ((bq1) this.b.i).O(z);
    }
}
