package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hk2 extends oo0 implements bk2 {
    public final int k;
    public final RectF l;
    public final float[] m;
    public final float[] n;
    public final Paint o;
    public int p;
    public boolean q;
    public final Path r;
    public final Path s;
    public final RectF t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk2(Drawable drawable) {
        super(drawable);
        aq1.o("Drawable cannot be null", drawable);
        this.k = 1;
        this.l = new RectF();
        this.m = new float[8];
        this.n = new float[8];
        this.o = new Paint(1);
        this.p = 0;
        this.q = false;
        this.r = new Path();
        this.s = new Path();
        this.t = new RectF();
    }

    @Override // defpackage.bk2
    public final void a() {
        v();
        invalidateSelf();
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.l.set(getBounds());
        int x = st2.x(this.k);
        Path path = this.r;
        if (x != 0) {
            if (x != 1) {
                return;
            }
            int save = canvas.save();
            canvas.clipPath(path);
            super.draw(canvas);
            canvas.restoreToCount(save);
            return;
        }
        super.draw(canvas);
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.o;
        paint.setStyle(style);
        paint.setColor(this.p);
        paint.setStrokeWidth(0.0f);
        paint.setFilterBitmap(this.q);
        path.setFillType(Path.FillType.EVEN_ODD);
        canvas.drawPath(path, paint);
    }

    @Override // defpackage.bk2
    public final void e() {
        v();
        invalidateSelf();
    }

    @Override // defpackage.bk2
    public final void f() {
    }

    @Override // defpackage.bk2
    public final void h() {
        Arrays.fill(this.m, 0.0f);
        v();
        invalidateSelf();
    }

    @Override // defpackage.bk2
    public final void m(boolean z) {
        if (this.q != z) {
            this.q = z;
            invalidateSelf();
        }
    }

    @Override // defpackage.bk2
    public final void o() {
        v();
        invalidateSelf();
    }

    @Override // defpackage.oo0, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        v();
    }

    @Override // defpackage.bk2
    public final void q() {
        v();
        invalidateSelf();
    }

    @Override // defpackage.bk2
    public final void s(float[] fArr) {
        float[] fArr2 = this.m;
        if (fArr == null) {
            Arrays.fill(fArr2, 0.0f);
        } else {
            aq1.m("radii should have exactly 8 values", fArr.length == 8);
            System.arraycopy(fArr, 0, fArr2, 0, 8);
        }
        v();
        invalidateSelf();
    }

    public final void v() {
        Path path = this.r;
        path.reset();
        Path path2 = this.s;
        path2.reset();
        Rect bounds = getBounds();
        RectF rectF = this.t;
        rectF.set(bounds);
        rectF.inset(0.0f, 0.0f);
        if (this.k == 1) {
            path.addRect(rectF, Path.Direction.CW);
        }
        Path.Direction direction = Path.Direction.CW;
        float[] fArr = this.m;
        path.addRoundRect(rectF, fArr, direction);
        rectF.inset(-0.0f, -0.0f);
        rectF.inset(0.0f, 0.0f);
        int i = 0;
        while (true) {
            float[] fArr2 = this.n;
            if (i >= fArr2.length) {
                path2.addRoundRect(rectF, fArr2, Path.Direction.CW);
                rectF.inset(-0.0f, -0.0f);
                return;
            } else {
                fArr2[i] = (fArr[i] + 0.0f) - 0.0f;
                i++;
            }
        }
    }
}
