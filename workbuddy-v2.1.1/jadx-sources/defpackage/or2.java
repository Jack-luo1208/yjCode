package defpackage;

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class or2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ rr2 b;

    public /* synthetic */ or2(rr2 rr2Var, int i) {
        this.a = i;
        this.b = rr2Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        rr2 rr2Var = this.b;
        switch (i) {
            case 0:
                valueAnimator.getClass();
                pm2 b = rr2Var.b();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                b.setTranslationY(((Float) animatedValue).floatValue());
                break;
            case 1:
                valueAnimator.getClass();
                pm2 b2 = rr2Var.b();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                b2.setTranslationY(((Float) animatedValue2).floatValue());
                break;
            case 2:
                valueAnimator.getClass();
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                animatedValue3.getClass();
                rr2Var.e(((Float) animatedValue3).floatValue());
                break;
            default:
                valueAnimator.getClass();
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                animatedValue4.getClass();
                rr2Var.e(((Float) animatedValue4).floatValue());
                break;
        }
    }
}
