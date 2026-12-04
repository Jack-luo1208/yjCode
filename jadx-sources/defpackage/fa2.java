package defpackage;

import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fa2 extends CharacterStyle implements UpdateAppearance, sb2 {
    public final float h;

    public fa2(float f) {
        this.h = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        float alpha = Color.alpha(textPaint.getColor());
        float f = this.h;
        textPaint.setAlpha(jo0.X(alpha * f));
        if (textPaint.bgColor != 0) {
            textPaint.bgColor = Color.argb(jo0.X(Color.alpha(r0) * f), Color.red(textPaint.bgColor), Color.green(textPaint.bgColor), Color.blue(textPaint.bgColor));
        }
    }
}
