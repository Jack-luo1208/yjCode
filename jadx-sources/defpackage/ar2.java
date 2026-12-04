package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ar2 extends er2 {
    public final cr2 c;
    public final float d;
    public final float e;

    public ar2(cr2 cr2Var, float f, float f2) {
        this.c = cr2Var;
        this.d = f;
        this.e = f2;
    }

    @Override // defpackage.er2
    public final void a(Matrix matrix, rq2 rq2Var, int i, Canvas canvas) {
        cr2 cr2Var = this.c;
        float f = cr2Var.c;
        float f2 = this.e;
        float f3 = cr2Var.b;
        float f4 = this.d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = this.a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(b());
        rq2Var.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int i2 = rq2Var.f;
        int[] iArr = rq2.i;
        iArr[0] = i2;
        iArr[1] = rq2Var.e;
        iArr[2] = rq2Var.d;
        Paint paint = rq2Var.c;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, rq2.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        cr2 cr2Var = this.c;
        return (float) Math.toDegrees(Math.atan((cr2Var.c - this.e) / (cr2Var.b - this.d)));
    }
}
