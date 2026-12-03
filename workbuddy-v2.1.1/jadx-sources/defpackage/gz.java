package defpackage;

import android.content.res.AssetManager;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gz extends MetricAffectingSpan implements sb2 {
    public static final /* synthetic */ int o = 0;
    public final int h;
    public final int i;
    public final String j;
    public final String k;
    public final String l;
    public final AssetManager m;
    public final int n;

    public gz(int i, int i2, String str, String str2, String str3, AssetManager assetManager, int i3) {
        this.h = i;
        this.i = i2;
        this.j = str;
        this.k = str2;
        this.l = str3;
        this.m = assetManager;
        this.n = i3;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        h10.v0(textPaint, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.getClass();
        h10.v0(textPaint, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
    }
}
