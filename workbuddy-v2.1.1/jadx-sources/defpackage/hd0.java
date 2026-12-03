package defpackage;

import android.text.Editable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hd0 extends t23 {
    public final /* synthetic */ jd0 h;

    public hd0(jd0 jd0Var) {
        this.h = jd0Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.h.b().a();
    }

    @Override // defpackage.t23, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.h.b().b();
    }
}
