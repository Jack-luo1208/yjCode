package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mi extends Drawable {
    public static final /* synthetic */ v91[] z = {ah2.a.d(new cp1(mi.class, "borderStyle", "getBorderStyle()Lcom/facebook/react/uimanager/style/BorderStyle;", 0))};
    public final Context a;
    public final yt2 b;
    public oi c;
    public tw2 d;
    public Integer[] f;
    public hu h;
    public Path k;
    public Path n;
    public Path o;
    public Path p;
    public Path q;
    public Path r;
    public PointF s;
    public PointF t;
    public PointF u;
    public PointF v;
    public RectF w;
    public RectF x;
    public RectF y;
    public final li e = new li(this);
    public ft g = new ft(-16777216, -16777216, -16777216, -16777216);
    public int i = 255;
    public final float j = 0.8f;
    public final Paint l = new Paint(1);
    public boolean m = true;

    public mi(Context context, yt2 yt2Var, oi oiVar, tw2 tw2Var) {
        this.a = context;
        this.b = yt2Var;
        this.c = oiVar;
        this.d = tw2Var;
    }

    public static void d(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, PointF pointF) {
        double d9 = (d + d3) / 2.0d;
        double d10 = (d2 + d4) / 2.0d;
        double d11 = d5 - d9;
        double d12 = d6 - d10;
        double abs = Math.abs(d3 - d) / 2.0d;
        double abs2 = Math.abs(d4 - d2) / 2.0d;
        double d13 = ((d8 - d10) - d12) / ((d7 - d9) - d11);
        double d14 = d12 - (d11 * d13);
        double d15 = abs2 * abs2;
        double d16 = abs * abs;
        double d17 = (d16 * d13 * d13) + d15;
        double d18 = 2.0d * abs * abs * d14 * d13;
        double d19 = (-(d16 * ((d14 * d14) - d15))) / d17;
        double d20 = d17 * 2.0d;
        double sqrt = ((-d18) / d20) - Math.sqrt(Math.pow(d18 / d20, 2.0d) + d19);
        double d21 = (d13 * sqrt) + d14;
        double d22 = sqrt + d9;
        double d23 = d21 + d10;
        if (Double.isNaN(d22) || Double.isNaN(d23)) {
            return;
        }
        pointF.x = (float) d22;
        pointF.y = (float) d23;
    }

    public static float e(float f, float f2) {
        float f3 = f - f2;
        if (f3 < 0.0f) {
            return 0.0f;
        }
        return f3;
    }

    public static DashPathEffect f(pi piVar, float f) {
        int ordinal = piVar.ordinal();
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

    public static int g(int i, int i2) {
        if (i2 == 255) {
            return i;
        }
        if (i2 == 0) {
            return i & 16777215;
        }
        return (i & 16777215) | ((((i >>> 24) * ((i2 + (i2 >> 7)) >> 7)) >> 8) << 24);
    }

    public final RectF a() {
        tw2 tw2Var = this.d;
        if (tw2Var == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        RectF I = tw2Var.I(this.a, getLayoutDirection());
        return new RectF(Float.isNaN(I.left) ? 0.0f : jo0.c0(I.left), Float.isNaN(I.top) ? 0.0f : jo0.c0(I.top), Float.isNaN(I.right) ? 0.0f : jo0.c0(I.right), Float.isNaN(I.bottom) ? 0.0f : jo0.c0(I.bottom));
    }

    public final void b(Canvas canvas, int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (i == 0) {
            return;
        }
        if (this.k == null) {
            this.k = new Path();
        }
        int g = g(i, this.i);
        Paint paint = this.l;
        paint.setColor(g);
        Path path = this.k;
        if (path != null) {
            path.reset();
        }
        Path path2 = this.k;
        if (path2 != null) {
            path2.moveTo(f, f2);
        }
        Path path3 = this.k;
        if (path3 != null) {
            path3.lineTo(f3, f4);
        }
        Path path4 = this.k;
        if (path4 != null) {
            path4.lineTo(f5, f6);
        }
        Path path5 = this.k;
        if (path5 != null) {
            path5.lineTo(f7, f8);
        }
        Path path6 = this.k;
        if (path6 != null) {
            path6.lineTo(f, f2);
        }
        Path path7 = this.k;
        if (path7 != null) {
            canvas.drawPath(path7, paint);
        }
    }

    public final pi c() {
        v91 v91Var = z[0];
        li liVar = this.e;
        liVar.getClass();
        v91Var.getClass();
        return (pi) liVar.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:340:0x086a, code lost:
    
        if (r6 == (r7 | r16)) goto L521;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r63) {
        /*
            Method dump skipped, instructions count: 2557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = Color.alpha(g(this.g.a, this.i));
        int[] iArr = {Color.alpha(g(this.g.b, this.i)), Color.alpha(g(this.g.c, this.i)), Color.alpha(g(this.g.d, this.i))};
        for (int i = 0; i < 3; i++) {
            alpha = Math.max(alpha, iArr[i]);
        }
        if (alpha == 0) {
            return -2;
        }
        int alpha2 = Color.alpha(g(this.g.a, this.i));
        int[] iArr2 = {Color.alpha(g(this.g.b, this.i)), Color.alpha(g(this.g.c, this.i)), Color.alpha(g(this.g.d, this.i))};
        for (int i2 = 0; i2 < 3; i2++) {
            alpha2 = Math.min(alpha2, iArr2[i2]);
        }
        return alpha2 == 255 ? -1 : -3;
    }

    public final void h(int i) {
        pi c = c();
        if (c != null) {
            this.l.setPathEffect(c() != null ? f(c, i) : null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.m = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        this.m = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.i = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
