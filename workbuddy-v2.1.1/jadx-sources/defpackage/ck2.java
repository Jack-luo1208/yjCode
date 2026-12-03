package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ck2 extends ik2 {
    public static final /* synthetic */ int F = 0;
    public final Paint B;
    public final Bitmap C;
    public WeakReference D;
    public RectF E;

    public ck2(Resources resources, Bitmap bitmap, Paint paint) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.B = paint2;
        Paint paint3 = new Paint(1);
        this.E = null;
        this.C = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
    }

    @Override // defpackage.ik2
    public final void c() {
        super.c();
        if (this.E == null) {
            this.E = new RectF();
        }
        this.x.mapRect(this.E, this.q);
    }

    @Override // defpackage.ik2, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Shader shader;
        ir0.d0();
        boolean z = this.i;
        Bitmap bitmap = this.C;
        if (!(z && bitmap != null)) {
            super.draw(canvas);
            ir0.d0();
            return;
        }
        c();
        b();
        WeakReference weakReference = this.D;
        Paint paint = this.B;
        if (weakReference == null || weakReference.get() != bitmap) {
            this.D = new WeakReference(bitmap);
            if (bitmap != null && !bitmap.isRecycled()) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                this.k = true;
            }
        }
        if (this.k && (shader = paint.getShader()) != null) {
            shader.setLocalMatrix(this.x);
            this.k = false;
        }
        paint.setFilterBitmap(this.y);
        int save = canvas.save();
        canvas.concat(this.w);
        RectF rectF = this.E;
        Path path = this.j;
        if (rectF != null) {
            int save2 = canvas.save();
            canvas.clipRect(this.E);
            canvas.drawPath(path, paint);
            canvas.restoreToCount(save2);
        } else {
            canvas.drawPath(path, paint);
        }
        canvas.restoreToCount(save);
        ir0.d0();
    }

    @Override // defpackage.ik2, defpackage.bk2
    public final void f() {
    }

    @Override // defpackage.ik2, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        super.setAlpha(i);
        Paint paint = this.B;
        if (i != paint.getAlpha()) {
            paint.setAlpha(i);
            super.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // defpackage.ik2, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.B.setColorFilter(colorFilter);
    }
}
