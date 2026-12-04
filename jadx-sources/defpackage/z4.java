package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z4 extends Animatable2.AnimationCallback {
    public final /* synthetic */ pk1 a;

    public z4(pk1 pk1Var) {
        this.a = pk1Var;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.a.b.v;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        rk1 rk1Var = this.a.b;
        ColorStateList colorStateList = rk1Var.v;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(rk1Var.z, colorStateList.getDefaultColor()));
        }
    }
}
