package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uo2 implements TextWatcher {
    public final /* synthetic */ fz h;

    public uo2(fz fzVar) {
        this.h = fzVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        fz fzVar = this.h;
        Editable text = fzVar.w.getText();
        fzVar.i0 = text;
        boolean isEmpty = TextUtils.isEmpty(text);
        fzVar.w(!isEmpty);
        int i4 = 8;
        if (fzVar.g0 && !fzVar.W && isEmpty) {
            fzVar.B.setVisibility(8);
            i4 = 0;
        }
        fzVar.D.setVisibility(i4);
        fzVar.s();
        fzVar.v();
        if (fzVar.R != null && !TextUtils.equals(charSequence, fzVar.h0)) {
            bp2 bp2Var = fzVar.R;
            String charSequence2 = charSequence.toString();
            to2 to2Var = (to2) ((uz1) bp2Var).i;
            to2Var.y(new gc2(to2Var.P, to2Var.getId(), charSequence2, 3, false));
        }
        fzVar.h0 = charSequence.toString();
    }
}
