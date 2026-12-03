package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ik2 extends Drawable implements bk2, a53 {
    public b53 A;
    public final Drawable h;
    public boolean i = false;
    public final Path j = new Path();
    public boolean k = true;
    public final Path l = new Path();
    public final float[] m = new float[8];
    public final float[] n = new float[8];
    public final RectF o = new RectF();
    public final RectF p = new RectF();
    public final RectF q = new RectF();
    public final RectF r = new RectF();
    public final Matrix s = new Matrix();
    public final Matrix t = new Matrix();
    public final Matrix u = new Matrix();
    public final Matrix v = new Matrix();
    public final Matrix w = new Matrix();
    public final Matrix x = new Matrix();
    public boolean y = false;
    public boolean z = true;

    public ik2(Drawable drawable) {
        this.h = drawable;
    }

    @Override // defpackage.bk2
    public final void a() {
        this.z = true;
        invalidateSelf();
    }

    public final void b() {
        if (!this.z) {
            return;
        }
        Path path = this.l;
        path.reset();
        RectF rectF = this.o;
        rectF.inset(0.0f, 0.0f);
        int i = 0;
        while (true) {
            float[] fArr = this.n;
            int length = fArr.length;
            float[] fArr2 = this.m;
            if (i >= length) {
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF, fArr, direction);
                rectF.inset(-0.0f, -0.0f);
                Path path2 = this.j;
                path2.reset();
                rectF.inset(0.0f, 0.0f);
                path2.addRoundRect(rectF, fArr2, direction);
                rectF.inset(-0.0f, -0.0f);
                path2.setFillType(Path.FillType.WINDING);
                this.z = false;
                return;
            }
            fArr[i] = (fArr2[i] + 0.0f) - 0.0f;
            i++;
        }
    }

    public void c() {
        b53 b53Var = this.A;
        RectF rectF = this.o;
        Matrix matrix = this.u;
        if (b53Var != null) {
            b53Var.l(matrix);
            this.A.g(rectF);
        } else {
            matrix.reset();
            rectF.set(getBounds());
        }
        Drawable drawable = this.h;
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        RectF rectF2 = this.q;
        rectF2.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        Rect bounds = drawable.getBounds();
        RectF rectF3 = this.r;
        rectF3.set(bounds);
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        Matrix matrix2 = this.s;
        matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
        Matrix matrix3 = this.v;
        boolean equals = matrix.equals(matrix3);
        Matrix matrix4 = this.t;
        if (!equals || !matrix2.equals(matrix4)) {
            this.k = true;
            matrix.invert(this.w);
            Matrix matrix5 = this.x;
            matrix5.set(matrix);
            matrix5.preConcat(matrix2);
            matrix3.set(matrix);
            matrix4.set(matrix2);
        }
        RectF rectF4 = this.p;
        if (rectF.equals(rectF4)) {
            return;
        }
        this.z = true;
        rectF4.set(rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public final void clearColorFilter() {
        this.h.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ir0.d0();
        this.h.draw(canvas);
        ir0.d0();
    }

    @Override // defpackage.bk2
    public final void e() {
    }

    public void f() {
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.h.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.h.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.h.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.h.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.h.getOpacity();
    }

    @Override // defpackage.bk2
    public final void h() {
        Arrays.fill(this.m, 0.0f);
        this.i = false;
        this.z = true;
        invalidateSelf();
    }

    @Override // defpackage.bk2
    public final void m(boolean z) {
        if (this.y != z) {
            this.y = z;
            invalidateSelf();
        }
    }

    @Override // defpackage.bk2
    public final void o() {
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.h.setBounds(rect);
    }

    @Override // defpackage.a53
    public final void p(b53 b53Var) {
        this.A = b53Var;
    }

    @Override // defpackage.bk2
    public final void q() {
    }

    @Override // defpackage.bk2
    public final void s(float[] fArr) {
        float[] fArr2 = this.m;
        if (fArr == null) {
            Arrays.fill(fArr2, 0.0f);
            this.i = false;
        } else {
            aq1.m("radii should have exactly 8 values", fArr.length == 8);
            System.arraycopy(fArr, 0, fArr2, 0, 8);
            this.i = false;
            for (int i = 0; i < 8; i++) {
                this.i |= fArr[i] > 0.0f;
            }
        }
        this.z = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.h.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(int i, PorterDuff.Mode mode) {
        this.h.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.h.setColorFilter(colorFilter);
    }
}
