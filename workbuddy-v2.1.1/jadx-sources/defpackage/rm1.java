package defpackage;

import android.widget.PopupWindow;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rm1 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ sm1 h;

    public rm1(sm1 sm1Var) {
        this.h = sm1Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.h.c();
    }
}
