package defpackage;

import expo.modules.clipboard.SetStringOptions;
import expo.modules.clipboard.StringFormat;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lq2 implements pv1 {
    public static final mv1 a;

    static {
        lq2 lq2Var = new lq2();
        int i = 22;
        ad0 ad0Var = ad0.h;
        Class<Field> cls = Field.class;
        a = new mv1(SetStringOptions.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("inputFormat", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(StringFormat.class, false, null), 0, lq2Var), new ov1("isSensitive", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.k, 1, lq2Var)}, ij.e);
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((SetStringOptions) obj).setInputFormat((StringFormat) obj2);
        } else if (i != 1) {
            ya.q(String.valueOf(i));
        } else {
            obj2.getClass();
            ((SetStringOptions) obj).setSensitive(((Boolean) obj2).booleanValue());
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((SetStringOptions) obj).getInputFormat();
        }
        if (i == 1) {
            obj.getClass();
            return Boolean.valueOf(((SetStringOptions) obj).getIsSensitive());
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
