package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class e70 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e70(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                valueAnimator.getClass();
                View view = ((f70) obj).b;
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                view.setAlpha(((Float) animatedValue).floatValue());
                break;
            case 1:
                ((xa0) obj).d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                g70 g70Var = (g70) obj;
                valueAnimator.getClass();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                Float f = animatedValue2 instanceof Float ? (Float) animatedValue2 : null;
                if (f != null) {
                    g70Var.a.setAlpha(f.floatValue());
                    break;
                }
                break;
        }
    }
}
