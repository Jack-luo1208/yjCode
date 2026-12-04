package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h1 extends ClickableSpan {
    public final int h;
    public final b2 i;
    public final int j;

    public h1(int i, b2 b2Var, int i2) {
        this.h = i;
        this.i = b2Var;
        this.j = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.h);
        this.i.a.performAction(this.j, bundle);
    }
}
