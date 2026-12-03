package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dv1 extends oo0 {
    public final Matrix k;
    public final int l;
    public final int m;
    public final Matrix n;
    public final RectF o;

    public dv1(BitmapDrawable bitmapDrawable, int i, int i2) {
        super(bitmapDrawable);
        this.k = new Matrix();
        this.l = i - (i % 90);
        this.m = (i2 < 0 || i2 > 8) ? 0 : i2;
        this.n = new Matrix();
        this.o = new RectF();
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        canvas.getClass();
        if (this.l <= 0 && ((i = this.m) == 0 || i == 1)) {
            super.draw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.concat(this.k);
        super.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i = this.m;
        return (i == 5 || i == 7 || this.l % 180 != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i = this.m;
        return (i == 5 || i == 7 || this.l % 180 != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // defpackage.oo0, defpackage.b53
    public final void l(Matrix matrix) {
        matrix.getClass();
        t(matrix);
        Matrix matrix2 = this.k;
        if (matrix2.isIdentity()) {
            return;
        }
        matrix.preConcat(matrix2);
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        Drawable drawable = this.h;
        if (drawable == null) {
            return;
        }
        int i = this.m;
        int i2 = this.l;
        if (i2 <= 0 && (i == 0 || i == 1)) {
            drawable.setBounds(rect);
            return;
        }
        Matrix matrix = this.k;
        if (i == 2) {
            matrix.setScale(-1.0f, 1.0f);
        } else if (i == 7) {
            matrix.setRotate(270.0f, rect.centerX(), rect.centerY());
            matrix.postScale(-1.0f, 1.0f);
        } else if (i == 4) {
            matrix.setScale(1.0f, -1.0f);
        } else if (i != 5) {
            matrix.setRotate(i2, rect.centerX(), rect.centerY());
        } else {
            matrix.setRotate(270.0f, rect.centerX(), rect.centerY());
            matrix.postScale(1.0f, -1.0f);
        }
        Matrix matrix2 = this.n;
        matrix2.reset();
        matrix.invert(matrix2);
        RectF rectF = this.o;
        rectF.set(rect);
        matrix2.mapRect(rectF);
        drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
