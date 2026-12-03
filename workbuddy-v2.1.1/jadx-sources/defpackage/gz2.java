package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.swmansion.rnscreens.ScreenFragment;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gz2 extends Animation {
    public final /* synthetic */ int h;
    public final Object i;

    public gz2(ScreenFragment screenFragment) {
        this.h = 2;
        screenFragment.getClass();
        this.i = screenFragment;
    }

    public /* synthetic */ gz2(mz2 mz2Var, int i) {
        this.h = i;
        this.i = mz2Var;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                ((mz2) obj).setAnimationProgress(f);
                break;
            case 1:
                ((mz2) obj).setAnimationProgress(1.0f - f);
                break;
            default:
                transformation.getClass();
                super.applyTransformation(f, transformation);
                ScreenFragment screenFragment = (ScreenFragment) obj;
                screenFragment.Y(f, !(screenFragment.h >= 7));
                break;
        }
    }
}
