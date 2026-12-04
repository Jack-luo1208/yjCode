package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class up extends Drawable implements Animatable {
    public static final LinearInterpolator n = new LinearInterpolator();
    public static final jh0 o = new jh0(1);
    public static final int[] p = {-16777216};
    public final tp h;
    public float i;
    public final Resources j;
    public final ValueAnimator k;
    public float l;
    public boolean m;

    public up(Context context) {
        context.getClass();
        this.j = context.getResources();
        tp tpVar = new tp();
        this.h = tpVar;
        tpVar.i = p;
        tpVar.a(0);
        tpVar.h = 2.5f;
        tpVar.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new rp(this, tpVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(n);
        ofFloat.addListener(new sp(this, tpVar));
        this.k = ofFloat;
    }

    public static void d(float f, tp tpVar) {
        if (f <= 0.75f) {
            tpVar.u = tpVar.i[tpVar.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = tpVar.i;
        int i = tpVar.j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        tpVar.u = ((((i2 >> 24) & 255) + ((int) ((((i3 >> 24) & 255) - r1) * f2))) << 24) | ((((i2 >> 16) & 255) + ((int) ((((i3 >> 16) & 255) - r3) * f2))) << 16) | ((((i2 >> 8) & 255) + ((int) ((((i3 >> 8) & 255) - r4) * f2))) << 8) | ((i2 & 255) + ((int) (f2 * ((i3 & 255) - r2))));
    }

    public final void a(float f, tp tpVar, boolean z) {
        float f2;
        if (this.m) {
            d(f, tpVar);
            float floor = (float) (Math.floor(tpVar.m / 0.8f) + 1.0d);
            float f3 = tpVar.k;
            float f4 = tpVar.l;
            tpVar.e = (((f4 - 0.01f) - f3) * f) + f3;
            tpVar.f = f4;
            float f5 = tpVar.m;
            tpVar.g = ((floor - f5) * f) + f5;
            return;
        }
        if (f != 1.0f || z) {
            float f6 = tpVar.m;
            float f7 = tpVar.k;
            jh0 jh0Var = o;
            if (f < 0.5f) {
                f2 = (jh0Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f7;
            } else {
                float f8 = f7 + 0.79f;
                f7 = f8 - (((1.0f - jh0Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f8;
            }
            float f9 = (0.20999998f * f) + f6;
            float f10 = (f + this.l) * 216.0f;
            tpVar.e = f7;
            tpVar.f = f2;
            tpVar.g = f9;
            this.i = f10;
        }
    }

    public final void b(float f, float f2, float f3, float f4) {
        float f5 = this.j.getDisplayMetrics().density;
        float f6 = f2 * f5;
        tp tpVar = this.h;
        tpVar.h = f6;
        tpVar.b.setStrokeWidth(f6);
        tpVar.q = f * f5;
        tpVar.a(0);
        tpVar.r = (int) (f3 * f5);
        tpVar.s = (int) (f4 * f5);
    }

    public final void c(int i) {
        if (i == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.i, bounds.exactCenterX(), bounds.exactCenterY());
        tp tpVar = this.h;
        Paint paint = tpVar.b;
        RectF rectF = tpVar.a;
        float f = tpVar.q;
        float f2 = (tpVar.h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((tpVar.r * tpVar.p) / 2.0f, tpVar.h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = tpVar.e;
        float f4 = tpVar.g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((tpVar.f + f4) * 360.0f) - f5;
        paint.setColor(tpVar.u);
        paint.setAlpha(tpVar.t);
        float f7 = tpVar.h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, tpVar.d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = tpVar.c;
        if (tpVar.n) {
            Path path = tpVar.o;
            if (path == null) {
                Path path2 = new Path();
                tpVar.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f9 = (tpVar.r * tpVar.p) / 2.0f;
            tpVar.o.moveTo(0.0f, 0.0f);
            tpVar.o.lineTo(tpVar.r * tpVar.p, 0.0f);
            Path path3 = tpVar.o;
            float f10 = tpVar.r;
            float f11 = tpVar.p;
            path3.lineTo((f10 * f11) / 2.0f, tpVar.s * f11);
            tpVar.o.offset((rectF.centerX() + min) - f9, (tpVar.h / 2.0f) + rectF.centerY());
            tpVar.o.close();
            paint2.setColor(tpVar.u);
            paint2.setAlpha(tpVar.t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(tpVar.o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.h.t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.k.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.h.t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.h.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.k;
        valueAnimator.cancel();
        tp tpVar = this.h;
        float f = tpVar.e;
        tpVar.k = f;
        float f2 = tpVar.f;
        tpVar.l = f2;
        tpVar.m = tpVar.g;
        if (f2 != f) {
            this.m = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        tpVar.a(0);
        tpVar.k = 0.0f;
        tpVar.l = 0.0f;
        tpVar.m = 0.0f;
        tpVar.e = 0.0f;
        tpVar.f = 0.0f;
        tpVar.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.k.cancel();
        this.i = 0.0f;
        tp tpVar = this.h;
        if (tpVar.n) {
            tpVar.n = false;
        }
        tpVar.a(0);
        tpVar.k = 0.0f;
        tpVar.l = 0.0f;
        tpVar.m = 0.0f;
        tpVar.e = 0.0f;
        tpVar.f = 0.0f;
        tpVar.g = 0.0f;
        invalidateSelf();
    }
}
