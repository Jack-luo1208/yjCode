package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zq2 extends er2 {
    public final br2 c;

    public zq2(br2 br2Var) {
        this.c = br2Var;
    }

    @Override // defpackage.er2
    public final void a(Matrix matrix, rq2 rq2Var, int i, Canvas canvas) {
        br2 br2Var = this.c;
        float f = br2Var.f;
        float f2 = br2Var.g;
        RectF rectF = new RectF(br2Var.b, br2Var.c, br2Var.d, br2Var.e);
        Paint paint = rq2Var.b;
        boolean z = f2 < 0.0f;
        Path path = rq2Var.g;
        int[] iArr = rq2.k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = rq2Var.f;
            iArr[2] = rq2Var.e;
            iArr[3] = rq2Var.d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = rq2Var.d;
            iArr[2] = rq2Var.e;
            iArr[3] = rq2Var.f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / width);
        float[] fArr = rq2.l;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, rq2Var.h);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}
