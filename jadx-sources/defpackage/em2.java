package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class em2 extends oo0 {
    public gm2 k;
    public int l;
    public int m;
    public Matrix n;
    public final Matrix o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em2(Drawable drawable, gm2 gm2Var) {
        super(drawable);
        gm2Var.getClass();
        this.o = new Matrix();
        this.k = gm2Var;
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        Drawable drawable = this.h;
        if (drawable != null && (this.l != drawable.getIntrinsicWidth() || this.m != drawable.getIntrinsicHeight())) {
            v();
        }
        if (this.n == null) {
            super.draw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.n);
        super.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // defpackage.oo0, defpackage.b53
    public final void l(Matrix matrix) {
        matrix.getClass();
        t(matrix);
        Drawable drawable = this.h;
        if (drawable != null && (this.l != drawable.getIntrinsicWidth() || this.m != drawable.getIntrinsicHeight())) {
            v();
        }
        Matrix matrix2 = this.n;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        v();
    }

    @Override // defpackage.oo0
    public final Drawable u(Drawable drawable) {
        Drawable u = super.u(drawable);
        v();
        return u;
    }

    public final void v() {
        Drawable drawable = this.h;
        if (drawable == null) {
            this.m = 0;
            this.l = 0;
            this.n = null;
            return;
        }
        Rect bounds = getBounds();
        bounds.getClass();
        int width = bounds.width();
        int height = bounds.height();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        this.l = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.m = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(bounds);
            this.n = null;
            return;
        }
        if (intrinsicWidth == width && intrinsicHeight == height) {
            drawable.setBounds(bounds);
            this.n = null;
        } else {
            if (this.k == fm2.l) {
                drawable.setBounds(bounds);
                this.n = null;
                return;
            }
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            Matrix matrix = this.o;
            matrix.reset();
            this.k.c(matrix, bounds, intrinsicWidth, intrinsicHeight, 0.5f, 0.5f);
            this.n = matrix;
        }
    }
}
