package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fh0 extends Drawable implements Drawable.Callback, b53, a53 {
    public final boolean A;
    public b53 h;
    public final Drawable[] j;
    public final l90[] k;
    public final Drawable[] p;
    public final int q;
    public int r;
    public int s;
    public long t;
    public final int[] u;
    public final int[] v;
    public int w;
    public final boolean[] x;
    public int y;
    public boolean z;
    public final m90 i = new m90();
    public final Rect l = new Rect();
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;

    public fh0(Drawable[] drawableArr) {
        Drawable[] drawableArr2;
        this.j = drawableArr;
        int i = 0;
        while (true) {
            drawableArr2 = this.j;
            if (i >= drawableArr2.length) {
                break;
            }
            ij.b0(drawableArr2[i], this, this);
            i++;
        }
        this.k = new l90[drawableArr2.length];
        this.A = true;
        if (!(drawableArr.length >= 1)) {
            w82.r("At least one layer required!");
            throw null;
        }
        this.p = drawableArr;
        int[] iArr = new int[drawableArr.length];
        this.u = iArr;
        int[] iArr2 = new int[drawableArr.length];
        this.v = iArr2;
        this.w = 255;
        boolean[] zArr = new boolean[drawableArr.length];
        this.x = zArr;
        this.y = 0;
        this.q = 2;
        this.r = 2;
        Arrays.fill(iArr, 0);
        iArr[0] = 255;
        Arrays.fill(iArr2, 0);
        iArr2[0] = 255;
        Arrays.fill(zArr, false);
        zArr[0] = true;
    }

    public final void a() {
        this.y--;
        invalidateSelf();
    }

    public final void b() {
        this.r = 2;
        for (int i = 0; i < this.p.length; i++) {
            this.v[i] = this.x[i] ? 255 : 0;
        }
        invalidateSelf();
    }

    public final Drawable c(int i) {
        aq1.l(Boolean.valueOf(i >= 0));
        Drawable[] drawableArr = this.j;
        aq1.l(Boolean.valueOf(i < drawableArr.length));
        return drawableArr[i];
    }

    public final Drawable d(int i, Drawable drawable) {
        m90 m90Var;
        aq1.l(Boolean.valueOf(i >= 0));
        Drawable[] drawableArr = this.j;
        aq1.l(Boolean.valueOf(i < drawableArr.length));
        Drawable drawable2 = drawableArr[i];
        if (drawable != drawable2) {
            if (drawable != null && this.o) {
                drawable.mutate();
            }
            ij.b0(drawableArr[i], null, null);
            ij.b0(drawable, null, null);
            if (drawable != null && (m90Var = this.i) != null) {
                m90Var.a(drawable);
            }
            ij.f(drawable, this);
            ij.b0(drawable, this, this);
            this.n = false;
            drawableArr[i] = drawable;
            invalidateSelf();
        }
        return drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean e;
        int i;
        int i2 = this.r;
        Drawable[] drawableArr = this.p;
        int[] iArr = this.v;
        if (i2 == 0) {
            System.arraycopy(iArr, 0, this.u, 0, drawableArr.length);
            this.t = SystemClock.uptimeMillis();
            e = e(this.s == 0 ? 1.0f : 0.0f);
            if (!this.z && (i = this.q) >= 0) {
                boolean[] zArr = this.x;
                if (i < zArr.length && zArr[i]) {
                    this.z = true;
                }
            }
            this.r = e ? 2 : 1;
        } else if (i2 != 1) {
            e = true;
        } else {
            aq1.p(this.s > 0);
            e = e((SystemClock.uptimeMillis() - this.t) / this.s);
            this.r = e ? 2 : 1;
        }
        for (int i3 = 0; i3 < drawableArr.length; i3++) {
            Drawable drawable = drawableArr[i3];
            int ceil = (int) Math.ceil((iArr[i3] * this.w) / 255.0d);
            if (drawable != null && ceil > 0) {
                this.y++;
                if (this.A) {
                    drawable.mutate();
                }
                drawable.setAlpha(ceil);
                this.y--;
                drawable.draw(canvas);
            }
        }
        if (!e) {
            invalidateSelf();
        } else if (this.z) {
            this.z = false;
        }
    }

    public final boolean e(float f) {
        boolean z = true;
        for (int i = 0; i < this.p.length; i++) {
            boolean z2 = this.x[i];
            int i2 = (int) (((z2 ? 1 : -1) * 255 * f) + this.u[i]);
            int[] iArr = this.v;
            iArr[i] = i2;
            if (i2 < 0) {
                iArr[i] = 0;
            }
            if (iArr[i] > 255) {
                iArr[i] = 255;
            }
            if (z2 && iArr[i] < 255) {
                z = false;
            }
            if (!z2 && iArr[i] > 0) {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.b53
    public final void g(RectF rectF) {
        b53 b53Var = this.h;
        if (b53Var != null) {
            b53Var.g(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.w;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i = 0;
        int i2 = -1;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                i2 = Math.max(i2, drawable.getIntrinsicHeight());
            }
            i++;
        }
        if (i2 > 0) {
            return i2;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i = 0;
        int i2 = -1;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                i2 = Math.max(i2, drawable.getIntrinsicWidth());
            }
            i++;
        }
        if (i2 > 0) {
            return i2;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable[] drawableArr = this.j;
        if (drawableArr.length == 0) {
            return -2;
        }
        int i = -1;
        for (int i2 = 1; i2 < drawableArr.length; i2++) {
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                i = Drawable.resolveOpacity(i, drawable.getOpacity());
            }
        }
        return i;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        int i = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                Rect rect2 = this.l;
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.y == 0) {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (!this.n) {
            this.m = false;
            int i = 0;
            while (true) {
                Drawable[] drawableArr = this.j;
                boolean z = true;
                if (i >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i];
                boolean z2 = this.m;
                if (drawable == null || !drawable.isStateful()) {
                    z = false;
                }
                this.m = z2 | z;
                i++;
            }
            this.n = true;
        }
        return this.m;
    }

    @Override // defpackage.b53
    public final void l(Matrix matrix) {
        b53 b53Var = this.h;
        if (b53Var != null) {
            b53Var.l(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i >= drawableArr.length) {
                this.o = true;
                return this;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.mutate();
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        int i2 = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i2 >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null && drawable.setLevel(i)) {
                z = true;
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null && drawable.setState(iArr)) {
                z = true;
            }
            i++;
        }
    }

    @Override // defpackage.a53
    public final void p(b53 b53Var) {
        this.h = b53Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.w != i) {
            this.w = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        m90 m90Var = this.i;
        m90Var.c = colorFilter;
        int i = 0;
        m90Var.b = colorFilter != null;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        this.i.d = z ? 1 : 0;
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setDither(z);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z) {
        this.i.e = z ? 1 : 0;
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setFilterBitmap(z);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setHotspot(f, f2);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.j;
            if (i >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setVisible(z, z2);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
