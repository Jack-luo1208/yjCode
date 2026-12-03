package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xq2 {
    public final fr2[] a = new fr2[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final fr2 g = new fr2();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public final boolean l = true;

    public xq2() {
        for (int i = 0; i < 4; i++) {
            this.a[i] = new fr2();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final void a(vq2 vq2Var, float[] fArr, float f, RectF rectF, wk1 wk1Var, Path path) {
        Matrix[] matrixArr;
        float[] fArr2;
        int i;
        fr2[] fr2VarArr;
        Matrix[] matrixArr2;
        boolean z;
        float f2;
        boolean z2;
        int i2;
        path.rewind();
        Path path2 = this.e;
        path2.rewind();
        Path path3 = this.f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            matrixArr = this.c;
            fArr2 = this.h;
            fr2VarArr = this.a;
            matrixArr2 = this.b;
            z = 0;
            if (i3 >= 4) {
                break;
            }
            sx vpVar = fArr == null ? i3 != 1 ? i3 != 2 ? i3 != 3 ? vq2Var.f : vq2Var.e : vq2Var.h : vq2Var.g : new vp(fArr[i3]);
            ir0 ir0Var = i3 != 1 ? i3 != 2 ? i3 != 3 ? vq2Var.b : vq2Var.a : vq2Var.d : vq2Var.c;
            fr2 fr2Var = fr2VarArr[i3];
            ir0Var.getClass();
            ir0Var.w(fr2Var, f, vpVar.a(rectF));
            int i4 = i3 + 1;
            float f3 = (i4 % 4) * 90;
            matrixArr2[i3].reset();
            PointF pointF = this.d;
            if (i3 == 1) {
                i2 = i3;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i3 == 2) {
                i2 = i3;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i3 != 3) {
                i2 = i3;
                pointF.set(rectF.right, rectF.top);
            } else {
                i2 = i3;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f3);
            fr2 fr2Var2 = fr2VarArr[i2];
            fArr2[0] = fr2Var2.b;
            fArr2[1] = fr2Var2.c;
            matrixArr2[i2].mapPoints(fArr2);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr2[0], fArr2[1]);
            matrixArr[i2].preRotate(f3);
            i3 = i4;
        }
        int i5 = 0;
        for (i = 4; i5 < i; i = 4) {
            fr2 fr2Var3 = fr2VarArr[i5];
            fr2Var3.getClass();
            fArr2[z] = 0.0f;
            fArr2[1] = fr2Var3.a;
            matrixArr2[i5].mapPoints(fArr2);
            if (i5 == 0) {
                path.moveTo(fArr2[z], fArr2[1]);
            } else {
                path.lineTo(fArr2[z], fArr2[1]);
            }
            fr2VarArr[i5].b(matrixArr2[i5], path);
            if (wk1Var != null) {
                fr2 fr2Var4 = fr2VarArr[i5];
                Matrix matrix = matrixArr2[i5];
                zk1 zk1Var = wk1Var.a;
                f2 = 0.0f;
                BitSet bitSet = zk1Var.l;
                fr2Var4.getClass();
                bitSet.set(i5, z);
                er2[] er2VarArr = zk1Var.j;
                fr2Var4.a(fr2Var4.e);
                er2VarArr[i5] = new yq2(new ArrayList(fr2Var4.g), new Matrix(matrix));
            } else {
                f2 = 0.0f;
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            fr2 fr2Var5 = fr2VarArr[i5];
            fArr2[0] = fr2Var5.b;
            fArr2[1] = fr2Var5.c;
            matrixArr2[i5].mapPoints(fArr2);
            fr2 fr2Var6 = fr2VarArr[i7];
            fr2Var6.getClass();
            float[] fArr3 = this.i;
            fArr3[0] = f2;
            fArr3[1] = fr2Var6.a;
            matrixArr2[i7].mapPoints(fArr3);
            Matrix[] matrixArr3 = matrixArr;
            fr2[] fr2VarArr2 = fr2VarArr;
            float max = Math.max(((float) Math.hypot(fArr2[0] - fArr3[0], fArr2[1] - fArr3[1])) - 0.001f, f2);
            fr2 fr2Var7 = fr2VarArr2[i5];
            fArr2[0] = fr2Var7.b;
            fArr2[1] = fr2Var7.c;
            matrixArr2[i5].mapPoints(fArr2);
            if (i5 == 1 || i5 == 3) {
                Math.abs(rectF.centerX() - fArr2[0]);
            } else {
                Math.abs(rectF.centerY() - fArr2[1]);
            }
            fr2 fr2Var8 = this.g;
            fr2Var8.d(0.0f, 270.0f, 0.0f);
            (i5 != 1 ? i5 != 2 ? i5 != 3 ? vq2Var.j : vq2Var.i : vq2Var.l : vq2Var.k).getClass();
            fr2Var8.c(max, 0.0f);
            Path path4 = this.j;
            path4.reset();
            fr2Var8.b(matrixArr3[i5], path4);
            if (this.l && (b(path4, i5) || b(path4, i7))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr2[0] = 0.0f;
                fArr2[1] = fr2Var8.a;
                matrixArr3[i5].mapPoints(fArr2);
                path2.moveTo(fArr2[0], fArr2[1]);
                fr2Var8.b(matrixArr3[i5], path2);
            } else {
                fr2Var8.b(matrixArr3[i5], path);
            }
            if (wk1Var != null) {
                Matrix matrix2 = matrixArr3[i5];
                zk1 zk1Var2 = wk1Var.a;
                z2 = false;
                zk1Var2.l.set(i5 + 4, false);
                er2[] er2VarArr2 = zk1Var2.k;
                fr2Var8.a(fr2Var8.e);
                er2VarArr2[i5] = new yq2(new ArrayList(fr2Var8.g), new Matrix(matrix2));
            } else {
                z2 = false;
            }
            matrixArr = matrixArr3;
            i5 = i6;
            z = z2;
            fr2VarArr = fr2VarArr2;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i) {
        Path path2 = this.k;
        path2.reset();
        this.a[i].b(this.b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
