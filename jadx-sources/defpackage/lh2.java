package defpackage;

import expo.modules.filesystem.legacy.RelocatingOptions;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lh2 implements pv1 {
    public static final mv1 a;

    static {
        lh2 lh2Var = new lh2();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.i;
        a = new mv1(RelocatingOptions.class, jp0VarArr, new ov1[]{new ov1("from", jp0VarArr2, rv1Var, 0, lh2Var), new ov1("to", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 1, lh2Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((RelocatingOptions) obj).from = (String) obj2;
        } else {
            if (i != 1) {
                ya.q(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((RelocatingOptions) obj).to = (String) obj2;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((RelocatingOptions) obj).getFrom();
        }
        if (i == 1) {
            obj.getClass();
            return ((RelocatingOptions) obj).getTo();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
