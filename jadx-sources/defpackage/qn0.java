package defpackage;

import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qn0 extends LinearLayout {
    public final sn0 h;
    public final gj i;

    public qn0(ContextThemeWrapper contextThemeWrapper, sn0 sn0Var) {
        super(contextThemeWrapper);
        this.h = sn0Var;
        gj gjVar = new gj(contextThemeWrapper);
        gjVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        gjVar.setVisibility(8);
        this.i = gjVar;
        setOrientation(1);
        sn0Var.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        addView(gjVar);
        addView(sn0Var);
    }

    public final View getContentView$react_native_screens_release() {
        return this.h;
    }

    public final void setGrabberVisible$react_native_screens_release(boolean z) {
        this.i.setVisibility(z ? 0 : 8);
    }
}
