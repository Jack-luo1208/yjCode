package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tq2 extends CharacterStyle implements sb2 {
    public final float h;
    public final float i;
    public final float j;
    public final int k;

    public tq2(float f, float f2, float f3, int i) {
        this.h = f;
        this.i = f2;
        this.j = f3;
        this.k = i;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        textPaint.setShadowLayer(this.j, this.h, this.i, this.k);
    }
}
