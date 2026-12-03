package defpackage;

import expo.modules.clipboard.GetImageOptions;
import expo.modules.clipboard.ImageFormat;
import expo.modules.kotlin.records.Field;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yt0 implements pv1 {
    public static final mv1 a;

    static {
        yt0 yt0Var = new yt0();
        int i = 22;
        ad0 ad0Var = ad0.h;
        Class<Field> cls = Field.class;
        a = new mv1(GetImageOptions.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("imageFormat", new jp0[]{new jp0(cls, i, tj1.n0(new Pair("key", "format")))}, wv1.a(ImageFormat.class, false, null), 0, yt0Var), new ov1("jpegQuality", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.g, 1, yt0Var)}, ij.e);
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((GetImageOptions) obj).setImageFormat((ImageFormat) obj2);
        } else if (i != 1) {
            ya.q(String.valueOf(i));
        } else {
            obj2.getClass();
            ((GetImageOptions) obj).setJpegQuality(((Double) obj2).doubleValue());
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((GetImageOptions) obj).getImageFormat();
        }
        if (i == 1) {
            obj.getClass();
            return Double.valueOf(((GetImageOptions) obj).getJpegQuality());
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
