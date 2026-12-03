package defpackage;

import expo.modules.filesystem.legacy.EncodingType;
import expo.modules.filesystem.legacy.WritingOptions;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zi3 implements pv1 {
    public static final mv1 a;

    static {
        zi3 zi3Var = new zi3();
        int i = 22;
        ad0 ad0Var = ad0.h;
        Class<Field> cls = Field.class;
        int i2 = 24;
        a = new mv1(WritingOptions.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("encoding", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(EncodingType.class, false, null), 0, zi3Var), new ov1("append", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.k, 1, zi3Var)}, new h10[]{new h10(i2), new h10(i2), new h10(i2), new h10(i2), new h10(i2), new h10(i2)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((WritingOptions) obj).encoding = (EncodingType) obj2;
        } else {
            if (i != 1) {
                ya.q(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((WritingOptions) obj).append = ((Boolean) obj2).booleanValue();
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((WritingOptions) obj).getEncoding();
        }
        if (i == 1) {
            obj.getClass();
            return Boolean.valueOf(((WritingOptions) obj).getAppend());
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
