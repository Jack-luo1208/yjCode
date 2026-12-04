package defpackage;

import android.os.Bundle;
import android.text.Editable;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p72 extends a62 {
    public final /* synthetic */ q72 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p72(q72 q72Var, boolean z, int i) {
        super(i, q72Var, z);
        this.x = q72Var;
    }

    @Override // defpackage.a62, defpackage.j1
    public final boolean g(View view, int i, Bundle bundle) {
        view.getClass();
        if (i != 16) {
            return super.g(view, i, bundle);
        }
        q72 q72Var = this.x;
        Editable text = q72Var.getText();
        if (text == null) {
            w82.r("Required value was null.");
            return false;
        }
        int length = text.length();
        if (length > 0) {
            q72Var.setSelection(length);
        }
        return q72Var.j();
    }
}
