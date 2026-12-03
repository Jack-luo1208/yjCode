package defpackage;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class z13 {
    public static final Path a = new Path();
    public static final Paint b = new Paint();
    public static final y13 c = new y13(4, 0.75f, true, 1);
    public static final y13 d = new y13(4, 0.75f, true, 0);

    public static final void a(int i, int i2, Canvas canvas, Layout layout, int i3, x13 x13Var, xr0 xr0Var) {
        int color;
        float f;
        int i4;
        int i5;
        int i6;
        float f2;
        Canvas canvas2 = canvas;
        Layout layout2 = layout;
        canvas2.getClass();
        x13Var.getClass();
        if (layout2.getLineCount() == 0) {
            return;
        }
        int lineCount = layout2.getLineCount() - 1;
        int lineStart = layout2.getLineStart(lineCount);
        int lineEnd = layout2.getLineEnd(lineCount);
        int ellipsisStart = layout2.getEllipsisStart(lineCount);
        int ellipsisCount = layout2.getEllipsisCount(lineCount);
        if (ellipsisCount > 0 && ellipsisCount + ellipsisStart == lineEnd - lineStart) {
            lineEnd = lineStart + ellipsisStart;
        }
        int min = Math.min(i, lineEnd);
        int min2 = Math.min(i2, lineEnd);
        if (min >= min2) {
            return;
        }
        TextPaint paint = layout2.getPaint();
        paint.getClass();
        if (i3 != 0) {
            color = i3;
        } else {
            CharSequence text = layout2.getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            ForegroundColorSpan[] foregroundColorSpanArr = spanned != null ? (ForegroundColorSpan[]) spanned.getSpans(i, i + 1, ForegroundColorSpan.class) : null;
            color = (foregroundColorSpanArr == null || foregroundColorSpanArr.length == 0) ? paint.getColor() : ((ForegroundColorSpan) mc.v0(foregroundColorSpanArr)).getForegroundColor();
        }
        if (x13Var == x13.i || x13Var == x13.j) {
            f = Build.VERSION.SDK_INT >= 29 ? paint.underlineThickness : paint.getFontMetrics().descent * 0.1f;
        } else {
            float f3 = paint.density * 1.5f;
            if (Build.VERSION.SDK_INT >= 29) {
                f2 = paint.underlineThickness;
                f = Math.max(f2, f3);
            } else {
                f = Math.max(paint.getFontMetrics().descent * 0.1f, f3);
            }
        }
        float f4 = f;
        Paint paint2 = b;
        paint2.set(paint);
        paint2.setColor(color);
        paint2.setStrokeWidth(f4);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        float f5 = 2.0f;
        x13 x13Var2 = x13.k;
        if (x13Var == x13Var2 || x13Var == x13.l) {
            y13 y13Var = x13Var == x13Var2 ? c : d;
            Float valueOf = Float.valueOf(f4);
            Object obj = y13Var.get(valueOf);
            if (obj == null) {
                obj = new DashPathEffect(x13Var == x13Var2 ? new float[]{f4, f4 * 2.0f} : new float[]{4.0f * f4, f4 * 2.0f}, 0.0f);
                y13Var.put(valueOf, obj);
            }
            paint2.setPathEffect((PathEffect) obj);
        }
        int lineForOffset = layout2.getLineForOffset(min);
        int lineForOffset2 = layout2.getLineForOffset(min2);
        if (lineForOffset > lineForOffset2) {
            return;
        }
        int i7 = lineForOffset;
        while (true) {
            float lineBaseline = layout2.getLineBaseline(i7);
            float primaryHorizontal = i7 == lineForOffset ? layout2.getPrimaryHorizontal(min) : layout2.getLineLeft(i7);
            float f6 = f5;
            float primaryHorizontal2 = i7 == lineForOffset2 ? layout2.getPrimaryHorizontal(min2) : layout2.getLineRight(i7);
            float min3 = Math.min(primaryHorizontal, primaryHorizontal2);
            float max = Math.max(primaryHorizontal, primaryHorizontal2);
            float floatValue = ((Number) xr0Var.f(paint2, Float.valueOf(lineBaseline), Float.valueOf(f4))).floatValue();
            float f7 = paint.density;
            int i8 = lineForOffset2;
            int ordinal = x13Var.ordinal();
            if (ordinal == 0) {
                i4 = i8;
                i5 = i7;
                canvas.drawLine(min3, floatValue, max, floatValue, paint2);
            } else if (ordinal != 1) {
                Path path = a;
                if (ordinal == 2 || ordinal == 3) {
                    i6 = i7;
                    path.reset();
                    path.moveTo(min3, floatValue);
                    path.lineTo(max, floatValue);
                    canvas2.drawPath(path, paint2);
                } else {
                    if (ordinal != 4) {
                        ka1.a();
                        return;
                    }
                    float max2 = Math.max(1.0f, f4);
                    float X = (jo0.X((max2 * f6) + 0.5f) * f6) + 1.0f;
                    float X2 = jo0.X((max2 * 3.0f) + 0.5f) + 0.5f;
                    path.reset();
                    path.moveTo(min3, floatValue);
                    while (min3 < max) {
                        float f8 = (X / f6) + min3;
                        float f9 = min3 + X;
                        float f10 = floatValue;
                        path.cubicTo(f8, floatValue + X2, f8, floatValue - X2, f9, f10);
                        min3 = f9;
                        floatValue = f10;
                    }
                    i6 = i7;
                    canvas2.drawPath(path, paint2);
                }
                i4 = i8;
                i5 = i6;
            } else {
                i5 = i7;
                i4 = i8;
                canvas2.drawLine(min3, floatValue, max, floatValue, paint2);
                float f11 = floatValue + (f7 * f6) + f4;
                canvas.drawLine(min3, f11, max, f11, paint2);
            }
            if (i5 == i4) {
                return;
            }
            i7 = i5 + 1;
            f5 = f6;
            canvas2 = canvas;
            lineForOffset2 = i4;
            layout2 = layout;
        }
    }
}
