package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dk2 extends Drawable implements bk2 {
    public final int n;
    public final float[] h = new float[8];
    public final float[] i = new float[8];
    public final Paint j = new Paint(1);
    public boolean k = false;
    public final Path l = new Path();
    public final Path m = new Path();
    public final RectF o = new RectF();
    public int p = 255;

    public dk2(int i) {
        this.n = 0;
        if (this.n != i) {
            this.n = i;
            invalidateSelf();
        }
    }

    @Override // defpackage.bk2
    public final void a() {
        b();
        invalidateSelf();
    }

    public final void b() {
        Path path = this.l;
        path.reset();
        Path path2 = this.m;
        path2.reset();
        Rect bounds = getBounds();
        RectF rectF = this.o;
        rectF.set(bounds);
        rectF.inset(0.0f, 0.0f);
        int i = 0;
        while (true) {
            float[] fArr = this.i;
            int length = fArr.length;
            float[] fArr2 = this.h;
            if (i >= length) {
                Path.Direction direction = Path.Direction.CW;
                path2.addRoundRect(rectF, fArr, direction);
                rectF.inset(-0.0f, -0.0f);
                rectF.inset(0.0f, 0.0f);
                path.addRoundRect(rectF, fArr2, direction);
                rectF.inset(-0.0f, -0.0f);
                return;
            }
            fArr[i] = (fArr2[i] + 0.0f) - 0.0f;
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int D = ij.D(this.n, this.p);
        Paint paint = this.j;
        paint.setColor(D);
        paint.setStyle(Paint.Style.FILL);
        paint.setFilterBitmap(this.k);
        canvas.drawPath(this.l, paint);
    }

    @Override // defpackage.bk2
    public final void e() {
    }

    @Override // defpackage.bk2
    public final void f() {
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int D = ij.D(this.n, this.p) >>> 24;
        if (D != 0) {
            return D != 255 ? -3 : -1;
        }
        return -2;
    }

    @Override // defpackage.bk2
    public final void h() {
        Arrays.fill(this.h, 0.0f);
        b();
        invalidateSelf();
    }

    @Override // defpackage.bk2
    public final void m(boolean z) {
        if (this.k != z) {
            this.k = z;
            invalidateSelf();
        }
    }

    @Override // defpackage.bk2
    public final void o() {
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b();
    }

    @Override // defpackage.bk2
    public final void q() {
    }

    @Override // defpackage.bk2
    public final void s(float[] fArr) {
        float[] fArr2 = this.h;
        if (fArr == null) {
            Arrays.fill(fArr2, 0.0f);
        } else {
            aq1.m("radii should have exactly 8 values", fArr.length == 8);
            System.arraycopy(fArr, 0, fArr2, 0, 8);
        }
        b();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (i != this.p) {
            this.p = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
