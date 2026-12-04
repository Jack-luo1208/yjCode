package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ev1 extends Drawable {
    public final Context a;
    public oi b;
    public final float c = 0.8f;
    public float d = 0.0f;
    public fv1 e;
    public int f;
    public float g;
    public final Paint h;
    public hu i;
    public final RectF j;
    public final Path k;

    public ev1(Context context, oi oiVar) {
        this.a = context;
        this.b = oiVar;
        fv1 fv1Var = fv1.i;
        this.e = fv1Var;
        this.f = -16777216;
        this.g = 0.0f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-16777216);
        paint.setStrokeWidth(0.0f);
        paint.setPathEffect(b(fv1Var, 0.0f));
        this.h = paint;
        this.j = new RectF();
        this.k = new Path();
    }

    public static float a(float f, float f2, float f3) {
        if (f == 0.0f) {
            return 0.0f;
        }
        return (f2 * 0.5f) + f + f3;
    }

    public static DashPathEffect b(fv1 fv1Var, float f) {
        int ordinal = fv1Var.ordinal();
        if (ordinal == 0) {
            return null;
        }
        if (ordinal == 1) {
            float f2 = f * 3.0f;
            return new DashPathEffect(new float[]{f2, f2, f2, f2}, 0.0f);
        }
        if (ordinal == 2) {
            return new DashPathEffect(new float[]{f, f, f, f}, 0.0f);
        }
        ka1.a();
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        if (this.g == 0.0f) {
            return;
        }
        Path path = this.k;
        path.reset();
        oi oiVar = this.b;
        this.i = oiVar != null ? oiVar.c(getLayoutDirection(), this.a, jo0.b0(getBounds().width()), jo0.b0(getBounds().height())) : null;
        Rect bounds = getBounds();
        RectF rectF = this.j;
        rectF.set(bounds);
        float f = rectF.top;
        float f2 = ((this.g * 0.5f) + this.d) - this.c;
        rectF.top = f - f2;
        rectF.bottom += f2;
        rectF.left -= f2;
        rectF.right = f2 + rectF.right;
        hu huVar = this.i;
        Paint paint = this.h;
        if (huVar == null || !huVar.a()) {
            path.addRect(rectF, Path.Direction.CW);
            canvas.drawPath(path, paint);
            return;
        }
        hu huVar2 = this.i;
        rx a = huVar2 != null ? huVar2.a.a() : new rx(0.0f, 0.0f);
        hu huVar3 = this.i;
        rx a2 = huVar3 != null ? huVar3.b.a() : new rx(0.0f, 0.0f);
        hu huVar4 = this.i;
        rx a3 = huVar4 != null ? huVar4.c.a() : new rx(0.0f, 0.0f);
        hu huVar5 = this.i;
        rx a4 = huVar5 != null ? huVar5.d.a() : new rx(0.0f, 0.0f);
        path.addRoundRect(rectF, new float[]{a(a.a, this.g, this.d), a(a.b, this.g, this.d), a(a2.a, this.g, this.d), a(a2.b, this.g, this.d), a(a4.a, this.g, this.d), a(a4.b, this.g, this.d), a(a3.a, this.g, this.d), a(a3.b, this.g, this.d)}, Path.Direction.CW);
        canvas.drawPath(path, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.h.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.h.setAlpha(jo0.X((Color.alpha(this.f) / 255.0f) * (i / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.h.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
