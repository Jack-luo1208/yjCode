package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lz extends xk1 {
    public final RectF r;

    public lz(lz lzVar) {
        super(lzVar);
        this.r = lzVar.r;
    }

    public lz(vq2 vq2Var, RectF rectF) {
        super(vq2Var);
        this.r = rectF;
    }

    @Override // defpackage.xk1, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        mz mzVar = new mz(this);
        mzVar.O = this;
        mzVar.invalidateSelf();
        return mzVar;
    }
}
