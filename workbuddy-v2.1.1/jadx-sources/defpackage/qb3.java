package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qb3 {
    public static final Matrix p = new Matrix();
    public final Path a;
    public final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final nb3 g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final fc o;

    public qb3() {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        this.o = new fc(0);
        this.g = new nb3();
        this.a = new Path();
        this.b = new Path();
    }

    public qb3(qb3 qb3Var) {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        fc fcVar = new fc(0);
        this.o = fcVar;
        this.g = new nb3(qb3Var.g, fcVar);
        this.a = new Path(qb3Var.a);
        this.b = new Path(qb3Var.b);
        this.h = qb3Var.h;
        this.i = qb3Var.i;
        this.j = qb3Var.j;
        this.k = qb3Var.k;
        this.l = qb3Var.l;
        this.m = qb3Var.m;
        String str = qb3Var.m;
        if (str != null) {
            fcVar.put(str, this);
        }
        this.n = qb3Var.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(nb3 nb3Var, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        float f;
        int i4;
        float f2;
        Matrix matrix2 = nb3Var.a;
        ArrayList arrayList = nb3Var.b;
        matrix2.set(matrix);
        Matrix matrix3 = nb3Var.a;
        matrix3.preConcat(nb3Var.j);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            ob3 ob3Var = (ob3) arrayList.get(i5);
            if (ob3Var instanceof nb3) {
                a((nb3) ob3Var, matrix3, canvas, i, i2);
            } else if (ob3Var instanceof pb3) {
                pb3 pb3Var = (pb3) ob3Var;
                float f3 = i / this.j;
                float f4 = i2 / this.k;
                float min = Math.min(f3, f4);
                Matrix matrix4 = this.c;
                matrix4.set(matrix3);
                matrix4.postScale(f3, f4);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix3.mapVectors(fArr);
                float hypot = (float) Math.hypot(fArr[c], fArr[1]);
                boolean z = c;
                i3 = i5;
                float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f5 = (fArr[z ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                float max = Math.max(hypot, hypot2);
                float abs = max > 0.0f ? Math.abs(f5) / max : 0.0f;
                if (abs != 0.0f) {
                    Path path = this.a;
                    path.reset();
                    uw1[] uw1VarArr = pb3Var.a;
                    if (uw1VarArr != null) {
                        uw1.b(uw1VarArr, path);
                    }
                    Path path2 = this.b;
                    path2.reset();
                    if (pb3Var instanceof lb3) {
                        path2.setFillType(pb3Var.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        path2.addPath(path, matrix4);
                        canvas.clipPath(path2);
                    } else {
                        mb3 mb3Var = (mb3) pb3Var;
                        float f6 = mb3Var.i;
                        if (f6 != 0.0f || mb3Var.j != 1.0f) {
                            float f7 = mb3Var.k;
                            float f8 = (f6 + f7) % 1.0f;
                            float f9 = (mb3Var.j + f7) % 1.0f;
                            if (this.f == null) {
                                this.f = new PathMeasure();
                            }
                            this.f.setPath(path, z);
                            float length = this.f.getLength();
                            float f10 = f8 * length;
                            float f11 = f9 * length;
                            path.reset();
                            PathMeasure pathMeasure = this.f;
                            if (f10 > f11) {
                                pathMeasure.getSegment(f10, length, path, true);
                                f = 0.0f;
                                this.f.getSegment(0.0f, f11, path, true);
                            } else {
                                f = 0.0f;
                                pathMeasure.getSegment(f10, f11, path, true);
                            }
                            path.rLineTo(f, f);
                        }
                        path2.addPath(path, matrix4);
                        i9 i9Var = mb3Var.f;
                        if (((Shader) i9Var.c) == null && i9Var.b == 0) {
                            f2 = 255.0f;
                            i4 = 16777215;
                        } else {
                            if (this.e == null) {
                                i4 = 16777215;
                                Paint paint = new Paint(1);
                                this.e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            } else {
                                i4 = 16777215;
                            }
                            Paint paint2 = this.e;
                            Shader shader = (Shader) i9Var.c;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(mb3Var.h * 255.0f));
                                f2 = 255.0f;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i6 = i9Var.b;
                                float f12 = mb3Var.h;
                                PorterDuff.Mode mode = tb3.q;
                                f2 = 255.0f;
                                paint2.setColor((i6 & i4) | (((int) (Color.alpha(i6) * f12)) << 24));
                            }
                            paint2.setColorFilter(null);
                            path2.setFillType(mb3Var.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(path2, paint2);
                        }
                        i9 i9Var2 = mb3Var.d;
                        if (((Shader) i9Var2.c) != null || i9Var2.b != 0) {
                            if (this.d == null) {
                                Paint paint3 = new Paint(1);
                                this.d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.d;
                            Paint.Join join = mb3Var.m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = mb3Var.l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(mb3Var.n);
                            Shader shader2 = (Shader) i9Var2.c;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(mb3Var.g * f2));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i7 = i9Var2.b;
                                float f13 = mb3Var.g;
                                PorterDuff.Mode mode2 = tb3.q;
                                paint4.setColor((i7 & i4) | (((int) (Color.alpha(i7) * f13)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(mb3Var.e * min * abs);
                            canvas.drawPath(path2, paint4);
                        }
                    }
                }
                i5 = i3 + 1;
                c = 0;
            }
            i3 = i5;
            i5 = i3 + 1;
            c = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.l;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.l = i;
    }
}
