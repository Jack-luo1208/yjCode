package defpackage;

import com.facebook.react.modules.dialog.DialogModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x60 {
    public final vp0 a;
    public h4 b;
    public final /* synthetic */ DialogModule c;

    public x60(DialogModule dialogModule, vp0 vp0Var) {
        this.c = dialogModule;
        this.a = vp0Var;
    }

    public final void a() {
        h4 h4Var;
        if (this.c.isInForeground && (h4Var = (h4) this.a.D(DialogModule.FRAGMENT_TAG)) != null && h4Var.h >= 7) {
            h4Var.W(false, false);
        }
    }
}
