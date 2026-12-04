package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b92 extends sf {
    public final /* synthetic */ e92 c;

    public b92(e92 e92Var) {
        this.c = e92Var;
    }

    @Override // defpackage.sf, defpackage.py1
    public final j10 a(Bitmap bitmap, px1 px1Var) {
        px1Var.getClass();
        e92 e92Var = this.c;
        Rect rect = new Rect(0, 0, e92Var.getWidth(), e92Var.getHeight());
        gm2 gm2Var = e92Var.w;
        Matrix matrix = e92.I;
        gm2Var.c(matrix, rect, bitmap.getWidth(), bitmap.getHeight(), 0.0f, 0.0f);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = e92Var.x;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        j10 a = px1Var.a(e92Var.getWidth(), e92Var.getHeight(), Bitmap.Config.ARGB_8888);
        try {
            new Canvas((Bitmap) a.u()).drawRect(rect, paint);
            return a.clone();
        } finally {
            a.close();
        }
    }
}
