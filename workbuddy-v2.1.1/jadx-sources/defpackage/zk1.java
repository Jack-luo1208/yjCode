package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import java.util.BitSet;
import java.util.Objects;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class zk1 extends Drawable implements gr2 {
    public static final Paint M;
    public static final yk1[] N;
    public PorterDuffColorFilter A;
    public PorterDuffColorFilter B;
    public int C;
    public final RectF D;
    public final boolean E;
    public boolean F;
    public vq2 G;
    public pu2 H;
    public final ou2[] I;
    public float[] J;
    public float[] K;
    public ej L;
    public final wk1 h;
    public xk1 i;
    public final er2[] j;
    public final er2[] k;
    public final BitSet l;
    public boolean m;
    public boolean n;
    public final Matrix o;
    public final Path p;
    public final Path q;
    public final RectF r;
    public final RectF s;
    public final Region t;
    public final Region u;
    public final Paint v;
    public final Paint w;
    public final rq2 x;
    public final wk1 y;
    public final xq2 z;

    static {
        Paint paint = new Paint(1);
        M = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        N = new yk1[4];
        int i = 0;
        while (true) {
            yk1[] yk1VarArr = N;
            if (i >= yk1VarArr.length) {
                return;
            }
            yk1VarArr[i] = new yk1(i);
            i++;
        }
    }

    public zk1() {
        this(new vq2());
    }

    public zk1(Context context, AttributeSet attributeSet, int i, int i2) {
        this(vq2.c(context, attributeSet, i, i2).a());
    }

    public zk1(vq2 vq2Var) {
        this(new xk1(vq2Var));
    }

    public zk1(xk1 xk1Var) {
        this.h = new wk1(this);
        this.j = new er2[4];
        this.k = new er2[4];
        this.l = new BitSet(8);
        this.o = new Matrix();
        this.p = new Path();
        this.q = new Path();
        this.r = new RectF();
        this.s = new RectF();
        this.t = new Region();
        this.u = new Region();
        Paint paint = new Paint(1);
        this.v = paint;
        Paint paint2 = new Paint(1);
        this.w = paint2;
        this.x = new rq2();
        this.z = Looper.getMainLooper().getThread() == Thread.currentThread() ? wq2.a : new xq2();
        this.D = new RectF();
        this.E = true;
        this.F = true;
        this.I = new ou2[4];
        this.i = xk1Var;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        s();
        q(getState());
        this.y = new wk1(this);
    }

    public static float c(RectF rectF, vq2 vq2Var, float[] fArr) {
        if (fArr == null) {
            if (vq2Var.f(rectF)) {
                return vq2Var.e.a(rectF);
            }
            return -1.0f;
        }
        if (fArr.length > 1) {
            float f = fArr[0];
            for (int i = 1; i < fArr.length; i++) {
                if (fArr[i] != f) {
                    return -1.0f;
                }
            }
        }
        if (vq2Var.e()) {
            return fArr[0];
        }
        return -1.0f;
    }

    public final void b(RectF rectF, Path path) {
        xk1 xk1Var = this.i;
        this.z.a(xk1Var.a, this.J, xk1Var.j, rectF, this.y, path);
        if (this.i.i != 1.0f) {
            Matrix matrix = this.o;
            matrix.reset();
            float f = this.i.i;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.D, true);
    }

    public final int d(int i) {
        xk1 xk1Var = this.i;
        float f = xk1Var.n + 0.0f + xk1Var.m;
        sb0 sb0Var = xk1Var.c;
        return sb0Var != null ? sb0Var.a(i, f) : i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0093, code lost:
    
        if (r19.i.a.e() != false) goto L43;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk1.draw(android.graphics.Canvas):void");
    }

    public final void e(Canvas canvas) {
        if (this.l.cardinality() > 0) {
            Log.w("zk1", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.i.p;
        Path path = this.p;
        rq2 rq2Var = this.x;
        if (i != 0) {
            canvas.drawPath(path, rq2Var.a);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            er2 er2Var = this.j[i2];
            int i3 = this.i.o;
            Matrix matrix = er2.b;
            er2Var.a(matrix, rq2Var, i3, canvas);
            this.k[i2].a(matrix, rq2Var, this.i.o, canvas);
        }
        if (this.E) {
            int sin = (int) (Math.sin(Math.toRadians(0.0d)) * this.i.p);
            int cos = (int) (Math.cos(Math.toRadians(0.0d)) * this.i.p);
            canvas.translate(-sin, -cos);
            canvas.drawPath(path, M);
            canvas.translate(sin, cos);
        }
    }

    public final void f(Canvas canvas, Paint paint, Path path, vq2 vq2Var, float[] fArr, RectF rectF) {
        float c = c(rectF, vq2Var, fArr);
        if (c < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f = c * this.i.j;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    public void g(Canvas canvas) {
        vq2 vq2Var = this.G;
        float[] fArr = this.K;
        RectF h = h();
        RectF rectF = this.s;
        rectF.set(h);
        float j = j();
        rectF.inset(j, j);
        f(canvas, this.w, this.q, vq2Var, fArr, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.i.l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.i.getClass();
        RectF h = h();
        if (h.isEmpty()) {
            return;
        }
        float c = c(h, this.i.a, this.J);
        if (c >= 0.0f) {
            outline.setRoundRect(getBounds(), c * this.i.j);
            return;
        }
        boolean z = this.m;
        Path path = this.p;
        if (z) {
            b(h, path);
            this.m = false;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            r90.a(outline, path);
            return;
        }
        if (i >= 29) {
            try {
                q90.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            q90.a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.i.h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.t;
        region.set(bounds);
        RectF h = h();
        Path path = this.p;
        b(h, path);
        Region region2 = this.u;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final RectF h() {
        Rect bounds = getBounds();
        RectF rectF = this.r;
        rectF.set(bounds);
        return rectF;
    }

    public final float i() {
        float[] fArr = this.J;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF h = h();
        vq2 vq2Var = this.i.a;
        xq2 xq2Var = this.z;
        xq2Var.getClass();
        float a = vq2Var.e.a(h);
        vq2 vq2Var2 = this.i.a;
        xq2Var.getClass();
        float a2 = vq2Var2.h.a(h) + a;
        vq2 vq2Var3 = this.i.a;
        xq2Var.getClass();
        float a3 = a2 - vq2Var3.g.a(h);
        vq2 vq2Var4 = this.i.a;
        xq2Var.getClass();
        return (a3 - vq2Var4.f.a(h)) / 2.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.m = true;
        this.n = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.i.f;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.i.getClass();
        ColorStateList colorStateList2 = this.i.e;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.i.d;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        jx2 jx2Var = this.i.b;
        return jx2Var != null && jx2Var.d();
    }

    public final float j() {
        if (k()) {
            return this.w.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public final boolean k() {
        Paint.Style style = this.i.q;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.w.getStrokeWidth() > 0.0f;
    }

    public final void l(Context context) {
        this.i.c = new sb0(context);
        t();
    }

    public final void m(pu2 pu2Var) {
        if (this.H == pu2Var) {
            return;
        }
        this.H = pu2Var;
        int i = 0;
        while (true) {
            ou2[] ou2VarArr = this.I;
            if (i >= ou2VarArr.length) {
                r(getState(), true);
                invalidateSelf();
                return;
            }
            if (ou2VarArr[i] == null) {
                ou2VarArr[i] = new ou2(this, N[i]);
            }
            ou2 ou2Var = ou2VarArr[i];
            pu2 pu2Var2 = new pu2();
            pu2Var2.a((float) pu2Var.b);
            double d = pu2Var.a;
            pu2Var2.b((float) (d * d));
            ou2Var.m = pu2Var2;
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.i = new xk1(this.i);
        return this;
    }

    public final void n(float f) {
        xk1 xk1Var = this.i;
        if (xk1Var.n != f) {
            xk1Var.n = f;
            t();
        }
    }

    public final void o(ColorStateList colorStateList) {
        xk1 xk1Var = this.i;
        if (xk1Var.d != colorStateList) {
            xk1Var.d = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.m = true;
        this.n = true;
        super.onBoundsChange(rect);
        if (this.i.b != null && !rect.isEmpty()) {
            r(getState(), this.F);
        }
        this.F = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable, defpackage.b23
    public boolean onStateChange(int[] iArr) {
        if (this.i.b != null) {
            r(iArr, false);
        }
        boolean z = q(iArr) || s();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final void p(jx2 jx2Var) {
        xk1 xk1Var = this.i;
        if (xk1Var.b != jx2Var) {
            xk1Var.b = jx2Var;
            r(getState(), true);
            invalidateSelf();
        }
    }

    public final boolean q(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.i.d == null || color2 == (colorForState2 = this.i.d.getColorForState(iArr, (color2 = (paint2 = this.v).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.i.e == null || color == (colorForState = this.i.e.getColorForState(iArr, (color = (paint = this.w).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final void r(int[] iArr, boolean z) {
        vq2 a;
        int i;
        RectF h = h();
        if (this.i.b == null || h.isEmpty()) {
            return;
        }
        boolean z2 = z | (this.H == null);
        if (this.J == null) {
            this.J = new float[4];
        }
        jx2 jx2Var = this.i.b;
        vq2[] vq2VarArr = jx2Var.d;
        int i2 = jx2Var.a;
        int[][] iArr2 = jx2Var.c;
        ix2 ix2Var = jx2Var.h;
        ix2 ix2Var2 = jx2Var.g;
        ix2 ix2Var3 = jx2Var.f;
        ix2 ix2Var4 = jx2Var.e;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            } else if (StateSet.stateSetMatches(iArr2[i3], iArr)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    i = -1;
                    break;
                } else {
                    if (StateSet.stateSetMatches(iArr2[i4], iArr3)) {
                        i = i4;
                        break;
                    }
                    i4++;
                }
            }
            i3 = i;
        }
        if (ix2Var4 == null && ix2Var3 == null && ix2Var2 == null && ix2Var == null) {
            a = vq2VarArr[i3];
        } else {
            uq2 g = vq2VarArr[i3].g();
            if (ix2Var4 != null) {
                g.e = ix2Var4.c(iArr);
            }
            if (ix2Var3 != null) {
                g.f = ix2Var3.c(iArr);
            }
            if (ix2Var2 != null) {
                g.h = ix2Var2.c(iArr);
            }
            if (ix2Var != null) {
                g.g = ix2Var.c(iArr);
            }
            a = g.a();
        }
        int i5 = 0;
        while (i5 < 4) {
            this.z.getClass();
            float a2 = (i5 != 1 ? i5 != 2 ? i5 != 3 ? a.f : a.e : a.h : a.g).a(h);
            if (z2) {
                this.J[i5] = a2;
            }
            ou2[] ou2VarArr = this.I;
            ou2 ou2Var = ou2VarArr[i5];
            if (ou2Var != null) {
                ou2Var.a(a2);
                if (z2) {
                    ou2VarArr[i5].d();
                }
            }
            i5++;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    public final boolean s() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.A;
        PorterDuffColorFilter porterDuffColorFilter3 = this.B;
        xk1 xk1Var = this.i;
        ColorStateList colorStateList = xk1Var.f;
        PorterDuff.Mode mode = xk1Var.g;
        if (colorStateList == null || mode == null) {
            int color = this.v.getColor();
            int d = d(color);
            this.C = d;
            porterDuffColorFilter = d != color ? new PorterDuffColorFilter(d, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int d2 = d(colorStateList.getColorForState(getState(), 0));
            this.C = d2;
            porterDuffColorFilter = new PorterDuffColorFilter(d2, mode);
        }
        this.A = porterDuffColorFilter;
        this.i.getClass();
        this.B = null;
        this.i.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.A) && Objects.equals(porterDuffColorFilter3, this.B)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        xk1 xk1Var = this.i;
        if (xk1Var.l != i) {
            xk1Var.l = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.i.getClass();
        super.invalidateSelf();
    }

    @Override // defpackage.gr2
    public final void setShapeAppearanceModel(vq2 vq2Var) {
        xk1 xk1Var = this.i;
        xk1Var.a = vq2Var;
        xk1Var.b = null;
        this.J = null;
        this.K = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.i.f = colorStateList;
        s();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        xk1 xk1Var = this.i;
        if (xk1Var.g != mode) {
            xk1Var.g = mode;
            s();
            super.invalidateSelf();
        }
    }

    public final void t() {
        xk1 xk1Var = this.i;
        float f = xk1Var.n + 0.0f;
        xk1Var.o = (int) Math.ceil(0.75f * f);
        this.i.p = (int) Math.ceil(f * 0.25f);
        s();
        super.invalidateSelf();
    }
}
