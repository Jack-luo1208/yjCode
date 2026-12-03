package defpackage;

import expo.modules.clipboard.GetStringOptions;
import expo.modules.clipboard.StringFormat;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zt0 implements pv1 {
    public static final mv1 a;

    static {
        zt0 zt0Var = new zt0();
        int i = 22;
        ad0 ad0Var = ad0.h;
        a = new mv1(GetStringOptions.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("preferredFormat", new jp0[]{new jp0(Field.class, i, ad0Var)}, wv1.a(StringFormat.class, false, null), 0, zt0Var)}, ij.e);
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i != 0) {
            ya.q(String.valueOf(i));
        } else {
            obj2.getClass();
            ((GetStringOptions) obj).setPreferredFormat((StringFormat) obj2);
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((GetStringOptions) obj).getPreferredFormat();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
