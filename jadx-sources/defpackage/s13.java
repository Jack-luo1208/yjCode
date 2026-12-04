package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s13 extends aq1 {
    public final /* synthetic */ Context u;
    public final /* synthetic */ TextPaint v;
    public final /* synthetic */ aq1 w;
    public final /* synthetic */ t13 x;

    public s13(t13 t13Var, Context context, TextPaint textPaint, aq1 aq1Var) {
        this.x = t13Var;
        this.u = context;
        this.v = textPaint;
        this.w = aq1Var;
    }

    @Override // defpackage.aq1
    public final void U(int i) {
        this.w.U(i);
    }

    @Override // defpackage.aq1
    public final void V(Typeface typeface, boolean z) {
        this.x.f(this.u, this.v, typeface);
        this.w.V(typeface, z);
    }
}
