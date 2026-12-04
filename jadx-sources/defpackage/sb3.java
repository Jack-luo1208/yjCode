package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sb3 extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public sb3(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        tb3 tb3Var = new tb3();
        tb3Var.h = (VectorDrawable) this.a.newDrawable();
        return tb3Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        tb3 tb3Var = new tb3();
        tb3Var.h = (VectorDrawable) this.a.newDrawable(resources);
        return tb3Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        tb3 tb3Var = new tb3();
        tb3Var.h = (VectorDrawable) this.a.newDrawable(resources, theme);
        return tb3Var;
    }
}
