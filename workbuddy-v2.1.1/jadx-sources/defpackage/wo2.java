package defpackage;

import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wo2 implements View.OnFocusChangeListener {
    public final /* synthetic */ fz a;

    public wo2(fz fzVar) {
        this.a = fzVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        fz fzVar = this.a;
        View.OnFocusChangeListener onFocusChangeListener = fzVar.T;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(fzVar, z);
        }
    }
}
