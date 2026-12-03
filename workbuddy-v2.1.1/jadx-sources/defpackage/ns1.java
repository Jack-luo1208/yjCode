package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ns1 extends t90 {
    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        Drawable.ConstantState constantState;
        Drawable drawable = this.h;
        if (drawable == null || (constantState = drawable.getConstantState()) == null) {
            return null;
        }
        return new o5(constantState, 1);
    }

    @Override // defpackage.t90, android.graphics.drawable.Drawable
    public final void setTint(int i) {
    }

    @Override // defpackage.t90, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
    }

    @Override // defpackage.t90, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
    }
}
