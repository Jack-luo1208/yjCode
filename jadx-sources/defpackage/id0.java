package defpackage;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class id0 {
    public final /* synthetic */ jd0 a;

    public id0(jd0 jd0Var) {
        this.a = jd0Var;
    }

    public final void a(TextInputLayout textInputLayout) {
        jd0 jd0Var = this.a;
        hd0 hd0Var = jd0Var.C;
        if (jd0Var.z == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = jd0Var.z;
        if (editText != null) {
            editText.removeTextChangedListener(hd0Var);
            if (jd0Var.z.getOnFocusChangeListener() == jd0Var.b().e()) {
                jd0Var.z.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        jd0Var.z = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(hd0Var);
        }
        jd0Var.b().l(jd0Var.z);
        jd0Var.j(jd0Var.b());
    }
}
