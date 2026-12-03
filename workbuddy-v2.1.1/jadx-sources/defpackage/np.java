package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class np extends zk1 implements Drawable.Callback, b23 {
    public static final int[] W0 = {R.attr.state_enabled};
    public static final ShapeDrawable X0 = new ShapeDrawable(new OvalShape());
    public final Path A0;
    public final c23 B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public boolean I0;
    public int J0;
    public int K0;
    public ColorFilter L0;
    public PorterDuffColorFilter M0;
    public ColorStateList N0;
    public ColorStateList O;
    public PorterDuff.Mode O0;
    public ColorStateList P;
    public int[] P0;
    public float Q;
    public ColorStateList Q0;
    public float R;
    public WeakReference R0;
    public ColorStateList S;
    public TextUtils.TruncateAt S0;
    public float T;
    public boolean T0;
    public ColorStateList U;
    public int U0;
    public CharSequence V;
    public boolean V0;
    public boolean W;
    public Drawable X;
    public ColorStateList Y;
    public float Z;
    public boolean a0;
    public boolean b0;
    public Drawable c0;
    public RippleDrawable d0;
    public ColorStateList e0;
    public float f0;
    public SpannableStringBuilder g0;
    public boolean h0;
    public boolean i0;
    public Drawable j0;
    public ColorStateList k0;
    public mo1 l0;
    public mo1 m0;
    public float n0;
    public float o0;
    public float p0;
    public float q0;
    public float r0;
    public float s0;
    public float t0;
    public float u0;
    public final Context v0;
    public final Paint w0;
    public final Paint.FontMetrics x0;
    public final RectF y0;
    public final PointF z0;

    public np(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, ai.workbuddy.mobile.R.attr.chipStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Chip_Action);
        this.R = -1.0f;
        this.w0 = new Paint(1);
        this.x0 = new Paint.FontMetrics();
        this.y0 = new RectF();
        this.z0 = new PointF();
        this.A0 = new Path();
        this.K0 = 255;
        this.O0 = PorterDuff.Mode.SRC_IN;
        this.R0 = new WeakReference(null);
        l(context);
        this.v0 = context;
        c23 c23Var = new c23(this);
        this.B0 = c23Var;
        this.V = "";
        c23Var.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = W0;
        setState(iArr);
        S(iArr);
        this.T0 = true;
        X0.setTint(-1);
    }

    public static boolean A(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static void b0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean z(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public final void B() {
        Chip chip = (Chip) this.R0.get();
        if (chip != null) {
            chip.c(chip.w);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean C(int[] r10, int[] r11) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np.C(int[], int[]):boolean");
    }

    public final void D(boolean z) {
        if (this.h0 != z) {
            this.h0 = z;
            float w = w();
            if (!z && this.I0) {
                this.I0 = false;
            }
            float w2 = w();
            invalidateSelf();
            if (w != w2) {
                B();
            }
        }
    }

    public final void E(Drawable drawable) {
        if (this.j0 != drawable) {
            float w = w();
            this.j0 = drawable;
            float w2 = w();
            b0(this.j0);
            u(this.j0);
            invalidateSelf();
            if (w != w2) {
                B();
            }
        }
    }

    public final void F(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.k0 != colorStateList) {
            this.k0 = colorStateList;
            if (this.i0 && (drawable = this.j0) != null && this.h0) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void G(boolean z) {
        if (this.i0 != z) {
            boolean Y = Y();
            this.i0 = z;
            boolean Y2 = Y();
            if (Y != Y2) {
                Drawable drawable = this.j0;
                if (Y2) {
                    u(drawable);
                } else {
                    b0(drawable);
                }
                invalidateSelf();
                B();
            }
        }
    }

    public final void H(float f) {
        if (this.R != f) {
            this.R = f;
            uq2 g = this.i.a.g();
            g.e = new i(f);
            g.f = new i(f);
            g.g = new i(f);
            g.h = new i(f);
            setShapeAppearanceModel(g.a());
        }
    }

    public final void I(Drawable drawable) {
        Drawable drawable2 = this.X;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float w = w();
            this.X = drawable != null ? drawable.mutate() : null;
            float w2 = w();
            b0(drawable2);
            if (Z()) {
                u(this.X);
            }
            invalidateSelf();
            if (w != w2) {
                B();
            }
        }
    }

    public final void J(float f) {
        if (this.Z != f) {
            float w = w();
            this.Z = f;
            float w2 = w();
            invalidateSelf();
            if (w != w2) {
                B();
            }
        }
    }

    public final void K(ColorStateList colorStateList) {
        this.a0 = true;
        if (this.Y != colorStateList) {
            this.Y = colorStateList;
            if (Z()) {
                this.X.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void L(boolean z) {
        if (this.W != z) {
            boolean Z = Z();
            this.W = z;
            boolean Z2 = Z();
            if (Z != Z2) {
                Drawable drawable = this.X;
                if (Z2) {
                    u(drawable);
                } else {
                    b0(drawable);
                }
                invalidateSelf();
                B();
            }
        }
    }

    public final void M(ColorStateList colorStateList) {
        if (this.S != colorStateList) {
            this.S = colorStateList;
            if (this.V0) {
                xk1 xk1Var = this.i;
                if (xk1Var.e != colorStateList) {
                    xk1Var.e = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void N(float f) {
        if (this.T != f) {
            this.T = f;
            this.w0.setStrokeWidth(f);
            if (this.V0) {
                this.i.k = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public final void O(Drawable drawable) {
        Drawable drawable2 = this.c0;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float x = x();
            this.c0 = drawable != null ? drawable.mutate() : null;
            this.d0 = new RippleDrawable(rj2.b(this.U), this.c0, X0);
            float x2 = x();
            b0(drawable2);
            if (a0()) {
                u(this.c0);
            }
            invalidateSelf();
            if (x != x2) {
                B();
            }
        }
    }

    public final void P(float f) {
        if (this.t0 != f) {
            this.t0 = f;
            invalidateSelf();
            if (a0()) {
                B();
            }
        }
    }

    public final void Q(float f) {
        if (this.f0 != f) {
            this.f0 = f;
            invalidateSelf();
            if (a0()) {
                B();
            }
        }
    }

    public final void R(float f) {
        if (this.s0 != f) {
            this.s0 = f;
            invalidateSelf();
            if (a0()) {
                B();
            }
        }
    }

    public final boolean S(int[] iArr) {
        if (Arrays.equals(this.P0, iArr)) {
            return false;
        }
        this.P0 = iArr;
        if (a0()) {
            return C(getState(), iArr);
        }
        return false;
    }

    public final void T(ColorStateList colorStateList) {
        if (this.e0 != colorStateList) {
            this.e0 = colorStateList;
            if (a0()) {
                this.c0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void U(boolean z) {
        if (this.b0 != z) {
            boolean a0 = a0();
            this.b0 = z;
            boolean a02 = a0();
            if (a0 != a02) {
                Drawable drawable = this.c0;
                if (a02) {
                    u(drawable);
                } else {
                    b0(drawable);
                }
                invalidateSelf();
                B();
            }
        }
    }

    public final void V(float f) {
        if (this.p0 != f) {
            float w = w();
            this.p0 = f;
            float w2 = w();
            invalidateSelf();
            if (w != w2) {
                B();
            }
        }
    }

    public final void W(float f) {
        if (this.o0 != f) {
            float w = w();
            this.o0 = f;
            float w2 = w();
            invalidateSelf();
            if (w != w2) {
                B();
            }
        }
    }

    public final void X(ColorStateList colorStateList) {
        if (this.U != colorStateList) {
            this.U = colorStateList;
            this.Q0 = null;
            onStateChange(getState());
        }
    }

    public final boolean Y() {
        return this.i0 && this.j0 != null && this.I0;
    }

    public final boolean Z() {
        return this.W && this.X != null;
    }

    @Override // defpackage.b23
    public final void a() {
        B();
        invalidateSelf();
    }

    public final boolean a0() {
        return this.b0 && this.c0 != null;
    }

    @Override // defpackage.zk1, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Canvas canvas2;
        int i2;
        float f;
        float f2;
        int i3;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.K0) == 0) {
            return;
        }
        if (i < 255) {
            canvas2 = canvas;
            i2 = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            i2 = 0;
        }
        boolean z = this.V0;
        Paint paint = this.w0;
        RectF rectF = this.y0;
        if (!z) {
            paint.setColor(this.C0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, y(), y(), paint);
        }
        if (!this.V0) {
            paint.setColor(this.D0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.L0;
            if (colorFilter == null) {
                colorFilter = this.M0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, y(), y(), paint);
        }
        if (this.V0) {
            super.draw(canvas);
        }
        if (this.T > 0.0f && !this.V0) {
            paint.setColor(this.F0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.V0) {
                ColorFilter colorFilter2 = this.L0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.M0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f3 = bounds.left;
            float f4 = this.T / 2.0f;
            rectF.set(f3 + f4, bounds.top + f4, bounds.right - f4, bounds.bottom - f4);
            float f5 = this.R - (this.T / 2.0f);
            canvas2.drawRoundRect(rectF, f5, f5, paint);
        }
        paint.setColor(this.G0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.V0) {
            RectF rectF2 = new RectF(bounds);
            xk1 xk1Var = this.i;
            vq2 vq2Var = xk1Var.a;
            float[] fArr = this.J;
            float f6 = xk1Var.j;
            wk1 wk1Var = this.y;
            xq2 xq2Var = this.z;
            f = 2.0f;
            Path path = this.A0;
            xq2Var.a(vq2Var, fArr, f6, rectF2, wk1Var, path);
            f(canvas2, paint, path, this.i.a, this.J, h());
        } else {
            canvas2.drawRoundRect(rectF, y(), y(), paint);
            f = 2.0f;
        }
        if (Z()) {
            v(bounds, rectF);
            float f7 = rectF.left;
            float f8 = rectF.top;
            canvas2.translate(f7, f8);
            this.X.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.X.draw(canvas2);
            canvas2.translate(-f7, -f8);
        }
        if (Y()) {
            v(bounds, rectF);
            float f9 = rectF.left;
            float f10 = rectF.top;
            canvas2.translate(f9, f10);
            this.j0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.j0.draw(canvas2);
            canvas2.translate(-f9, -f10);
        }
        if (this.T0 && this.V != null) {
            PointF pointF = this.z0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.V;
            c23 c23Var = this.B0;
            if (charSequence != null) {
                float w = w() + this.n0 + this.q0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + w;
                } else {
                    pointF.x = bounds.right - w;
                    align = Paint.Align.RIGHT;
                }
                float centerY = bounds.centerY();
                TextPaint textPaint = c23Var.a;
                Paint.FontMetrics fontMetrics = this.x0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = centerY - ((fontMetrics.descent + fontMetrics.ascent) / f);
            }
            rectF.setEmpty();
            if (this.V != null) {
                float w2 = w() + this.n0 + this.q0;
                float x = x() + this.u0 + this.r0;
                int layoutDirection = getLayoutDirection();
                int i4 = bounds.left;
                if (layoutDirection == 0) {
                    rectF.left = i4 + w2;
                    rectF.right = bounds.right - x;
                } else {
                    rectF.left = i4 + x;
                    rectF.right = bounds.right - w2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            t13 t13Var = c23Var.g;
            TextPaint textPaint2 = c23Var.a;
            if (t13Var != null) {
                textPaint2.drawableState = getState();
                c23Var.g.d(this.v0, textPaint2, c23Var.b);
            }
            textPaint2.setTextAlign(align);
            String charSequence2 = this.V.toString();
            if (c23Var.e) {
                c23Var.a(charSequence2);
                f2 = c23Var.c;
            } else {
                f2 = c23Var.c;
            }
            boolean z2 = Math.round(f2) > Math.round(rectF.width());
            if (z2) {
                int save = canvas2.save();
                canvas2.clipRect(rectF);
                i3 = save;
            } else {
                i3 = 0;
            }
            CharSequence charSequence3 = this.V;
            if (z2 && this.S0 != null) {
                charSequence3 = TextUtils.ellipsize(charSequence3, textPaint2, rectF.width(), this.S0);
            }
            canvas.drawText(charSequence3, 0, charSequence3.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z2) {
                canvas2.restoreToCount(i3);
            }
        }
        if (a0()) {
            rectF.setEmpty();
            if (a0()) {
                float f11 = this.u0 + this.t0;
                if (getLayoutDirection() == 0) {
                    float f12 = bounds.right - f11;
                    rectF.right = f12;
                    rectF.left = f12 - this.f0;
                } else {
                    float f13 = bounds.left + f11;
                    rectF.left = f13;
                    rectF.right = f13 + this.f0;
                }
                float exactCenterY = bounds.exactCenterY();
                float f14 = this.f0;
                float f15 = exactCenterY - (f14 / f);
                rectF.top = f15;
                rectF.bottom = f15 + f14;
            }
            float f16 = rectF.left;
            float f17 = rectF.top;
            canvas2.translate(f16, f17);
            this.c0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.d0.setBounds(this.c0.getBounds());
            this.d0.jumpToCurrentState();
            this.d0.draw(canvas2);
            canvas2.translate(-f16, -f17);
        }
        if (this.K0 < 255) {
            canvas2.restoreToCount(i2);
        }
    }

    @Override // defpackage.zk1, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.K0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.L0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.Q;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float w = w() + this.n0 + this.q0;
        String charSequence = this.V.toString();
        c23 c23Var = this.B0;
        if (c23Var.e) {
            c23Var.a(charSequence);
        }
        return Math.min(Math.round(x() + c23Var.c + w + this.r0 + this.u0), this.U0);
    }

    @Override // defpackage.zk1, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // defpackage.zk1, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.V0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.Q, this.R);
        } else {
            outline.setRoundRect(bounds, this.R);
            outline2 = outline;
        }
        outline2.setAlpha(this.K0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // defpackage.zk1, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (z(this.O) || z(this.P) || z(this.S)) {
            return true;
        }
        t13 t13Var = this.B0.g;
        if (t13Var == null || (colorStateList = t13Var.k) == null || !colorStateList.isStateful()) {
            return (this.i0 && this.j0 != null && this.h0) || A(this.X) || A(this.j0) || z(this.N0);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (Z()) {
            onLayoutDirectionChanged |= this.X.setLayoutDirection(i);
        }
        if (Y()) {
            onLayoutDirectionChanged |= this.j0.setLayoutDirection(i);
        }
        if (a0()) {
            onLayoutDirectionChanged |= this.c0.setLayoutDirection(i);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        if (Z()) {
            onLevelChange |= this.X.setLevel(i);
        }
        if (Y()) {
            onLevelChange |= this.j0.setLevel(i);
        }
        if (a0()) {
            onLevelChange |= this.c0.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // defpackage.zk1, android.graphics.drawable.Drawable, defpackage.b23
    public final boolean onStateChange(int[] iArr) {
        if (this.V0) {
            super.onStateChange(iArr);
        }
        return C(iArr, this.P0);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // defpackage.zk1, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.K0 != i) {
            this.K0 = i;
            invalidateSelf();
        }
    }

    @Override // defpackage.zk1, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.L0 != colorFilter) {
            this.L0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // defpackage.zk1, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.N0 != colorStateList) {
            this.N0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // defpackage.zk1, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.O0 != mode) {
            this.O0 = mode;
            ColorStateList colorStateList = this.N0;
            this.M0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (Z()) {
            visible |= this.X.setVisible(z, z2);
        }
        if (Y()) {
            visible |= this.j0.setVisible(z, z2);
        }
        if (a0()) {
            visible |= this.c0.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void u(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.c0) {
            if (drawable.isStateful()) {
                drawable.setState(this.P0);
            }
            drawable.setTintList(this.e0);
            return;
        }
        Drawable drawable2 = this.X;
        if (drawable == drawable2 && this.a0) {
            drawable2.setTintList(this.Y);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void v(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (Z() || Y()) {
            float f = this.n0 + this.o0;
            Drawable drawable = this.I0 ? this.j0 : this.X;
            float f2 = this.Z;
            if (f2 <= 0.0f && drawable != null) {
                f2 = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + f2;
            } else {
                float f4 = rect.right - f;
                rectF.right = f4;
                rectF.left = f4 - f2;
            }
            Drawable drawable2 = this.I0 ? this.j0 : this.X;
            float f5 = this.Z;
            if (f5 <= 0.0f && drawable2 != null) {
                f5 = (float) Math.ceil(TypedValue.applyDimension(1, 24.0f, this.v0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= f5) {
                    f5 = drawable2.getIntrinsicHeight();
                }
            }
            float exactCenterY = rect.exactCenterY() - (f5 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + f5;
        }
    }

    public final float w() {
        if (!Z() && !Y()) {
            return 0.0f;
        }
        float f = this.o0;
        Drawable drawable = this.I0 ? this.j0 : this.X;
        float f2 = this.Z;
        if (f2 <= 0.0f && drawable != null) {
            f2 = drawable.getIntrinsicWidth();
        }
        return f2 + f + this.p0;
    }

    public final float x() {
        if (a0()) {
            return this.s0 + this.f0 + this.t0;
        }
        return 0.0f;
    }

    public final float y() {
        if (!this.V0) {
            return this.R;
        }
        float[] fArr = this.J;
        return fArr != null ? fArr[3] : this.i.a.e.a(h());
    }
}
