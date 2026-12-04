package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wi implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wi(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zk1 zk1Var = ((BottomSheetBehavior) obj).i;
                if (zk1Var != null) {
                    xk1 xk1Var = zk1Var.i;
                    if (xk1Var.j != floatValue) {
                        xk1Var.j = floatValue;
                        zk1Var.m = true;
                        zk1Var.n = true;
                        zk1Var.invalidateSelf();
                        break;
                    }
                }
                break;
            case 1:
                ((ts) obj).setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 2:
                int floatValue2 = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                nh0 nh0Var = (nh0) obj;
                nh0Var.c.setAlpha(floatValue2);
                nh0Var.d.setAlpha(floatValue2);
                nh0Var.s.invalidate();
                break;
            case 3:
                ((TextInputLayout) obj).D0.A(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) obj;
                textView.setScaleX(floatValue3);
                textView.setScaleY(floatValue3);
                break;
        }
    }
}
