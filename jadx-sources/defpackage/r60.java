package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r60 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ u60 h;

    public r60(u60 u60Var) {
        this.h = u60Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        u60 u60Var = this.h;
        Dialog dialog = u60Var.p0;
        if (dialog != null) {
            u60Var.onCancel(dialog);
        }
    }
}
