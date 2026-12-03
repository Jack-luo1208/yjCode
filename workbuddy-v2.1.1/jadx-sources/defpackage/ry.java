package defpackage;

import expo.modules.filesystem.CreateOptions;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ry implements pv1 {
    public static final mv1 a;

    static {
        ry ryVar = new ry();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.k;
        int i2 = 24;
        a = new mv1(CreateOptions.class, jp0VarArr, new ov1[]{new ov1("intermediates", jp0VarArr2, rv1Var, 0, ryVar), new ov1("overwrite", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 1, ryVar), new ov1("idempotent", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 2, ryVar)}, new h10[]{new h10(i2), new h10(i2), new h10(i2), new h10(i2), new h10(i2), new h10(i2), new h10(i2)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((CreateOptions) obj).intermediates = ((Boolean) obj2).booleanValue();
        } else if (i == 1) {
            obj2.getClass();
            ((CreateOptions) obj).overwrite = ((Boolean) obj2).booleanValue();
        } else {
            if (i != 2) {
                ya.q(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((CreateOptions) obj).idempotent = ((Boolean) obj2).booleanValue();
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((CreateOptions) obj).getIntermediates());
        }
        if (i == 1) {
            obj.getClass();
            return Boolean.valueOf(((CreateOptions) obj).getOverwrite());
        }
        if (i == 2) {
            obj.getClass();
            return Boolean.valueOf(((CreateOptions) obj).getIdempotent());
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
