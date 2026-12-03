package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o5 extends Drawable.ConstantState {
    public final /* synthetic */ int a;
    public final Drawable.ConstantState b;

    public /* synthetic */ o5(Drawable.ConstantState constantState, int i) {
        this.a = i;
        this.b = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.a) {
            case 0:
                return this.b.canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.a) {
        }
        return this.b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        int i = this.a;
        Drawable.ConstantState constantState = this.b;
        switch (i) {
            case 0:
                p5 p5Var = new p5(null);
                Drawable newDrawable = constantState.newDrawable();
                p5Var.h = newDrawable;
                newDrawable.setCallback(p5Var.m);
                return p5Var;
            default:
                Drawable newDrawable2 = constantState.newDrawable();
                newDrawable2.getClass();
                return new ns1(newDrawable2);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        int i = this.a;
        Drawable.ConstantState constantState = this.b;
        switch (i) {
            case 0:
                p5 p5Var = new p5(null);
                Drawable newDrawable = constantState.newDrawable(resources);
                p5Var.h = newDrawable;
                newDrawable.setCallback(p5Var.m);
                return p5Var;
            default:
                Drawable newDrawable2 = constantState.newDrawable(resources);
                newDrawable2.getClass();
                return new ns1(newDrawable2);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.a) {
            case 0:
                p5 p5Var = new p5(null);
                Drawable newDrawable = this.b.newDrawable(resources, theme);
                p5Var.h = newDrawable;
                newDrawable.setCallback(p5Var.m);
                return p5Var;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
