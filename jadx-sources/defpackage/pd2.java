package defpackage;

import expo.modules.filesystem.legacy.EncodingType;
import expo.modules.filesystem.legacy.ReadingOptions;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pd2 implements pv1 {
    public static final mv1 a;

    static {
        pd2 pd2Var = new pd2();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        ov1 ov1Var = new ov1("encoding", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(EncodingType.class, false, null), 0, pd2Var);
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.b;
        a = new mv1(ReadingOptions.class, jp0VarArr, new ov1[]{ov1Var, new ov1("position", jp0VarArr2, rv1Var, 1, pd2Var), new ov1("length", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 2, pd2Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((ReadingOptions) obj).encoding = (EncodingType) obj2;
        } else if (i == 1) {
            ((ReadingOptions) obj).position = (Integer) obj2;
        } else if (i != 2) {
            ya.q(String.valueOf(i));
        } else {
            ((ReadingOptions) obj).length = (Integer) obj2;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((ReadingOptions) obj).getEncoding();
        }
        if (i == 1) {
            obj.getClass();
            return ((ReadingOptions) obj).getPosition();
        }
        if (i == 2) {
            obj.getClass();
            return ((ReadingOptions) obj).getLength();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
