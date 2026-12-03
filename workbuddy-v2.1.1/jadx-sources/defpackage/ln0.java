package defpackage;

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class ln0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ oc0 b;

    public /* synthetic */ ln0(oc0 oc0Var, int i) {
        this.a = i;
        this.b = oc0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        oc0 oc0Var = this.b;
        switch (i) {
            case 0:
                valueAnimator.getClass();
                ie ieVar = (ie) oc0Var.i;
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                ((c70) ieVar.k).setAlpha(((Float) animatedValue).floatValue());
                break;
            default:
                valueAnimator.getClass();
                ie ieVar2 = (ie) oc0Var.i;
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                ((c70) ieVar2.k).setAlpha(((Float) animatedValue2).floatValue());
                break;
        }
    }
}
