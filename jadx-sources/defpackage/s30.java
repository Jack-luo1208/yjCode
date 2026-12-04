package defpackage;

import expo.modules.filesystem.legacy.DeletingOptions;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s30 implements pv1 {
    public static final mv1 a;

    static {
        s30 s30Var = new s30();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        ov1[] ov1VarArr = {new ov1("idempotent", new jp0[]{new jp0(Field.class, i, ad0Var)}, wv1.k, 0, s30Var)};
        int i2 = 24;
        a = new mv1(DeletingOptions.class, jp0VarArr, ov1VarArr, new h10[]{new h10(i2), new h10(i2), new h10(i2), new h10(i2), new h10(i2)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i != 0) {
            ya.q(String.valueOf(i));
            return;
        }
        obj2.getClass();
        ((DeletingOptions) obj).idempotent = ((Boolean) obj2).booleanValue();
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((DeletingOptions) obj).getIdempotent());
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
