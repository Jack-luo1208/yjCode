package defpackage;

import expo.modules.font.FontFaceRecord;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mm0 implements pv1 {
    public static final mv1 a;

    static {
        mm0 mm0Var = new mm0();
        int i = 22;
        ad0 ad0Var = ad0.h;
        Class<Field> cls = Field.class;
        a = new mv1(FontFaceRecord.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("localUri", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.i, 0, mm0Var), new ov1("weight", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.b, 1, mm0Var), new ov1("style", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.j, 2, mm0Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((FontFaceRecord) obj).localUri = (String) obj2;
        } else if (i == 1) {
            ((FontFaceRecord) obj).weight = (Integer) obj2;
        } else if (i != 2) {
            ya.q(String.valueOf(i));
        } else {
            ((FontFaceRecord) obj).style = (String) obj2;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((FontFaceRecord) obj).getLocalUri();
        }
        if (i == 1) {
            obj.getClass();
            return ((FontFaceRecord) obj).getWeight();
        }
        if (i == 2) {
            obj.getClass();
            return ((FontFaceRecord) obj).getStyle();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
