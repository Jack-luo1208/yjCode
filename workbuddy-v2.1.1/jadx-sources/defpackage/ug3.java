package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ug3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ah3 a;
    public final /* synthetic */ wh3 b;
    public final /* synthetic */ wh3 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public ug3(ah3 ah3Var, wh3 wh3Var, wh3 wh3Var2, int i, View view) {
        this.a = ah3Var;
        this.b = wh3Var;
        this.c = wh3Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ah3 ah3Var = this.a;
        zg3 zg3Var = ah3Var.a;
        zg3Var.d(animatedFraction);
        float b = zg3Var.b();
        PathInterpolator pathInterpolator = wg3.e;
        int i = Build.VERSION.SDK_INT;
        wh3 wh3Var = this.b;
        jh3 ih3Var = i >= 36 ? new ih3(wh3Var) : i >= 35 ? new hh3(wh3Var) : i >= 34 ? new gh3(wh3Var) : i >= 31 ? new fh3(wh3Var) : i >= 30 ? new eh3(wh3Var) : i >= 29 ? new dh3(wh3Var) : new bh3(wh3Var);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            sh3 sh3Var = wh3Var.a;
            if (i3 == 0) {
                ih3Var.d(i2, sh3Var.h(i2));
            } else {
                m01 h = sh3Var.h(i2);
                m01 h2 = this.c.a.h(i2);
                float f = 1.0f - b;
                ih3Var.d(i2, wh3.e(h, (int) (((h.a - h2.a) * f) + 0.5d), (int) (((h.b - h2.b) * f) + 0.5d), (int) (((h.c - h2.c) * f) + 0.5d), (int) (((h.d - h2.d) * f) + 0.5d)));
            }
        }
        wg3.g(this.e, ih3Var.b(), Collections.singletonList(ah3Var));
    }
}
