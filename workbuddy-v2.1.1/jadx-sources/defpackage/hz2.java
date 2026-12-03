package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hz2 extends Animation {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ mz2 j;

    public hz2(mz2 mz2Var, int i, int i2) {
        this.j = mz2Var;
        this.h = i;
        this.i = i2;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        this.j.G.setAlpha((int) (((this.i - r0) * f) + this.h));
    }
}
