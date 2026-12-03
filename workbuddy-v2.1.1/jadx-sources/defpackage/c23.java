package defpackage;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c23 {
    public float c;
    public float d;
    public final WeakReference f;
    public t13 g;
    public final TextPaint a = new TextPaint(1);
    public final kp b = new kp(1, this);
    public boolean e = true;

    public c23(b23 b23Var) {
        this.f = new WeakReference(null);
        this.f = new WeakReference(b23Var);
    }

    public final void a(String str) {
        TextPaint textPaint = this.a;
        this.c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.e = false;
    }

    public final void b(t13 t13Var, Context context) {
        if (this.g != t13Var) {
            this.g = t13Var;
            WeakReference weakReference = this.f;
            if (t13Var != null) {
                TextPaint textPaint = this.a;
                kp kpVar = this.b;
                t13Var.e(context, textPaint, kpVar);
                b23 b23Var = (b23) weakReference.get();
                if (b23Var != null) {
                    textPaint.drawableState = b23Var.getState();
                }
                t13Var.d(context, textPaint, kpVar);
                this.e = true;
            }
            b23 b23Var2 = (b23) weakReference.get();
            if (b23Var2 != null) {
                b23Var2.a();
                b23Var2.onStateChange(b23Var2.getState());
            }
        }
    }
}
