package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s60 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ u60 h;

    public s60(u60 u60Var) {
        this.h = u60Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        u60 u60Var = this.h;
        Dialog dialog = u60Var.p0;
        if (dialog != null) {
            u60Var.onDismiss(dialog);
        }
    }
}
