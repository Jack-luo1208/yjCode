package defpackage;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class qc extends px1 {
    public final yh a;
    public final tw2 b;

    public qc(yh yhVar, tw2 tw2Var) {
        yhVar.getClass();
        tw2Var.getClass();
        this.a = yhVar;
        this.b = tw2Var;
    }

    @Override // defpackage.px1
    public final j10 a(int i, int i2, Bitmap.Config config) {
        config.getClass();
        j10 K = j10.K(b(i, i2, config), this.a, (tw2) this.b.i);
        K.getClass();
        return K;
    }

    public Bitmap b(int i, int i2, Bitmap.Config config) {
        config.getClass();
        Bitmap bitmap = (Bitmap) this.a.get(BitmapUtil.getSizeInByteForBitmap(i, i2, config));
        if (bitmap.getAllocationByteCount() >= BitmapUtil.getPixelSizeForBitmapConfig(config) * i * i2) {
            bitmap.reconfigure(i, i2, config);
            return bitmap;
        }
        w82.r("Check failed.");
        return null;
    }
}
