package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import com.facebook.imageutils.BitmapUtil;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class rx1 implements xr0 {
    public final /* synthetic */ int h;

    @Override // defpackage.xr0
    public final Object f(Object obj, Object obj2, Object obj3) {
        Bitmap.Config config;
        switch (this.h) {
            case 0:
                int intValue = ((Integer) obj).intValue();
                int intValue2 = ((Integer) obj2).intValue();
                BitmapFactory.Options options = (BitmapFactory.Options) obj3;
                options.getClass();
                config = options.outConfig;
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                return Integer.valueOf(BitmapUtil.getSizeInByteForBitmap(intValue, intValue2, config));
            case 1:
                int intValue3 = ((Integer) obj).intValue();
                int intValue4 = ((Integer) obj2).intValue();
                BitmapFactory.Options options2 = (BitmapFactory.Options) obj3;
                options2.getClass();
                return Integer.valueOf(BitmapUtil.getSizeInByteForBitmap(intValue3, intValue4, options2.inPreferredConfig));
            case 2:
                Paint paint = (Paint) obj;
                float floatValue = ((Float) obj2).floatValue();
                ((Float) obj3).floatValue();
                paint.getClass();
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                return Float.valueOf(((fontMetrics.ascent + fontMetrics.descent) / 2.0f) + floatValue + 1.0f);
            default:
                float floatValue2 = ((Float) obj2).floatValue();
                float floatValue3 = ((Float) obj3).floatValue();
                ((Paint) obj).getClass();
                return Float.valueOf(floatValue3 + floatValue2 + 1.0f);
        }
    }
}
