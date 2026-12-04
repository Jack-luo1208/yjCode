package defpackage;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gv1 extends Drawable {
    public final Context a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public oi f;
    public final Paint g;

    public gv1(Context context, int i, float f, float f2, float f3, float f4, oi oiVar) {
        this.a = context;
        this.b = i;
        this.c = f;
        this.d = f2;
        this.e = f4;
        this.f = oiVar;
        Paint paint = new Paint();
        paint.setColor(i);
        float c0 = jo0.c0(f3 * 0.5f);
        float f5 = c0 > 0.5f ? (c0 - 0.5f) / 0.57735f : 0.0f;
        if (f5 > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(f5, BlurMaskFilter.Blur.NORMAL));
        }
        this.g = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        hu huVar;
        canvas.getClass();
        float b0 = jo0.b0(getBounds().width());
        float b02 = jo0.b0(getBounds().height());
        oi oiVar = this.f;
        if (oiVar != null) {
            hu c = oiVar.c(getLayoutDirection(), this.a, b0, b02);
            rx rxVar = c.d;
            rx rxVar2 = c.c;
            rx rxVar3 = c.b;
            rx rxVar4 = c.a;
            huVar = new hu(new rx(jo0.c0(rxVar4.a), jo0.c0(rxVar4.b)), new rx(jo0.c0(rxVar3.a), jo0.c0(rxVar3.b)), new rx(jo0.c0(rxVar2.a), jo0.c0(rxVar2.b)), new rx(jo0.c0(rxVar.a), jo0.c0(rxVar.b)));
        } else {
            huVar = null;
        }
        float c0 = jo0.c0(this.e);
        RectF rectF = new RectF(getBounds());
        float f = -c0;
        rectF.inset(f, f);
        rectF.offset(jo0.c0(this.c), jo0.c0(this.d));
        int save = canvas.save();
        Paint paint = this.g;
        if (huVar != null) {
            rx rxVar5 = huVar.a;
            if (huVar.a()) {
                RectF rectF2 = new RectF(getBounds());
                rectF2.inset(0.4f, 0.4f);
                Path path = new Path();
                float f2 = rxVar5.a;
                float f3 = rxVar5.b;
                rx rxVar6 = huVar.b;
                float f4 = rxVar6.a;
                float f5 = rxVar6.b;
                rx rxVar7 = huVar.d;
                float f6 = rxVar7.a;
                float f7 = rxVar7.b;
                rx rxVar8 = huVar.c;
                float[] fArr = {f2, f3, f4, f5, f6, f7, rxVar8.a, rxVar8.b};
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF2, fArr, direction);
                canvas.clipOutPath(path);
                Path path2 = new Path();
                path2.addRoundRect(rectF, new float[]{wu1.c(rxVar5.a, c0), wu1.c(rxVar5.b, c0), wu1.c(rxVar6.a, c0), wu1.c(rxVar6.b, c0), wu1.c(rxVar7.a, c0), wu1.c(rxVar7.b, c0), wu1.c(rxVar8.a, c0), wu1.c(rxVar8.b, c0)}, direction);
                canvas.drawPath(path2, paint);
                canvas.restoreToCount(save);
            }
        }
        canvas.clipOutRect(getBounds());
        canvas.drawRect(rectF, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.g.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.g.setAlpha(jo0.X((Color.alpha(this.b) / 255.0f) * (i / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.g.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
