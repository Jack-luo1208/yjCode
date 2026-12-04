package defpackage;

import ai.workbuddy.mobile.R;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sw1 extends kd0 {
    public final int e;
    public EditText f;
    public final fr g;

    public sw1(jd0 jd0Var, int i) {
        super(jd0Var);
        this.e = R.drawable.design_password_eye;
        this.g = new fr(6, this);
        if (i != 0) {
            this.e = i;
        }
    }

    @Override // defpackage.kd0
    public final void b() {
        p();
    }

    @Override // defpackage.kd0
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // defpackage.kd0
    public final int d() {
        return this.e;
    }

    @Override // defpackage.kd0
    public final View.OnClickListener f() {
        return this.g;
    }

    @Override // defpackage.kd0
    public final boolean j() {
        return true;
    }

    @Override // defpackage.kd0
    public final boolean k() {
        EditText editText = this.f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // defpackage.kd0
    public final void l(EditText editText) {
        this.f = editText;
        p();
    }

    @Override // defpackage.kd0
    public final void q() {
        EditText editText = this.f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // defpackage.kd0
    public final void r() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
