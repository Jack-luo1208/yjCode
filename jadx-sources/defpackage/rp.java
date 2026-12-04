package defpackage;

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rp implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ tp a;
    public final /* synthetic */ up b;

    public rp(up upVar, tp tpVar) {
        this.b = upVar;
        this.a = tpVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        tp tpVar = this.a;
        up.d(floatValue, tpVar);
        up upVar = this.b;
        upVar.a(floatValue, tpVar, false);
        upVar.invalidateSelf();
    }
}
