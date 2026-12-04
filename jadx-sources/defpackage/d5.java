package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.facebook.animated.gif.GifFrame;
import com.facebook.animated.gif.GifImage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d5 {
    public final nb0 a;
    public final k5 b;
    public final GifImage c;
    public final Rect d;
    public final int[] e;
    public final int f;
    public final f5[] g;
    public final boolean h;
    public final Paint i;
    public Bitmap j;

    public d5(nb0 nb0Var, k5 k5Var, Rect rect, boolean z) {
        new Rect();
        new Rect();
        this.a = nb0Var;
        this.b = k5Var;
        GifImage gifImage = k5Var.a;
        this.c = gifImage;
        int[] f = gifImage.f();
        this.e = f;
        nb0Var.getClass();
        f.getClass();
        int length = f.length;
        for (int i = 0; i < length; i++) {
            if (f[i] < 11) {
                f[i] = 100;
            }
        }
        nb0 nb0Var2 = this.a;
        int[] iArr = this.e;
        nb0Var2.getClass();
        iArr.getClass();
        int i2 = 0;
        for (int i3 : iArr) {
            i2 += i3;
        }
        this.f = i2;
        nb0 nb0Var3 = this.a;
        int[] iArr2 = this.e;
        nb0Var3.getClass();
        iArr2.getClass();
        int[] iArr3 = new int[iArr2.length];
        int length2 = iArr2.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length2; i5++) {
            iArr3[i5] = i4;
            i4 += iArr2[i5];
        }
        this.d = a(this.c, rect);
        this.h = z;
        this.g = new f5[this.c.e()];
        for (int i6 = 0; i6 < this.c.e(); i6++) {
            this.g[i6] = this.c.g(i6);
        }
        Paint paint = new Paint();
        this.i = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static Rect a(GifImage gifImage, Rect rect) {
        return rect == null ? new Rect(0, 0, gifImage.k(), gifImage.h()) : new Rect(0, 0, Math.min(rect.width(), gifImage.k()), Math.min(rect.height(), gifImage.h()));
    }

    public final synchronized Bitmap b(int i, int i2) {
        try {
            Bitmap bitmap = this.j;
            if (bitmap != null) {
                if (bitmap.getWidth() >= i) {
                    if (this.j.getHeight() < i2) {
                    }
                }
                synchronized (this) {
                    Bitmap bitmap2 = this.j;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        this.j = null;
                    }
                }
            }
            if (this.j == null) {
                this.j = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            }
            this.j.eraseColor(0);
        } catch (Throwable th) {
            throw th;
        }
        return this.j;
    }

    public final void c(int i, Canvas canvas) {
        GifFrame d = this.c.d(i);
        try {
            if (d.d() > 0 && d.c() > 0) {
                d(canvas, d);
            }
        } finally {
            d.a();
        }
    }

    public final void d(Canvas canvas, GifFrame gifFrame) {
        int d;
        int c;
        int e;
        int f;
        if (this.h) {
            float max = Math.max(gifFrame.d() / Math.min(gifFrame.d(), canvas.getWidth()), gifFrame.c() / Math.min(gifFrame.c(), canvas.getHeight()));
            d = (int) (gifFrame.d() / max);
            c = (int) (gifFrame.c() / max);
            e = (int) (gifFrame.e() / max);
            f = (int) (gifFrame.f() / max);
        } else {
            d = gifFrame.d();
            c = gifFrame.c();
            e = gifFrame.e();
            f = gifFrame.f();
        }
        synchronized (this) {
            Bitmap b = b(d, c);
            this.j = b;
            gifFrame.g(d, c, b);
            canvas.save();
            canvas.translate(e, f);
            canvas.drawBitmap(this.j, 0.0f, 0.0f, (Paint) null);
            canvas.restore();
        }
    }

    public final void e(Canvas canvas, GifFrame gifFrame, f5 f5Var, f5 f5Var2) {
        Rect rect = this.d;
        if (rect == null || rect.width() <= 0 || this.d.height() <= 0) {
            return;
        }
        float width = canvas.getWidth() / this.d.width();
        if (f5Var2 != null && f5Var2.e == 2) {
            int ceil = (int) Math.ceil(f5Var2.c * width);
            int ceil2 = (int) Math.ceil(f5Var2.d * width);
            int ceil3 = (int) Math.ceil(f5Var2.a * width);
            int ceil4 = (int) Math.ceil(f5Var2.b * width);
            canvas.drawRect(new Rect(ceil3, ceil4, ceil + ceil3, ceil2 + ceil4), this.i);
        }
        int d = gifFrame.d();
        int c = gifFrame.c();
        Rect rect2 = new Rect(0, 0, d, c);
        int i = (int) (d * width);
        int i2 = (int) (c * width);
        int e = (int) (gifFrame.e() * width);
        int f = (int) (gifFrame.f() * width);
        Rect rect3 = new Rect(e, f, i + e, i2 + f);
        synchronized (this) {
            Bitmap b = b(d, c);
            gifFrame.g(d, c, b);
            canvas.drawBitmap(b, rect2, rect3, (Paint) null);
        }
    }
}
