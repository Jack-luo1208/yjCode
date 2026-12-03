package defpackage;

import expo.modules.filesystem.legacy.InfoOptionsLegacy;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a01 implements pv1 {
    public static final mv1 a;

    static {
        a01 a01Var = new a01();
        int i = 22;
        ad0 ad0Var = ad0.h;
        a = new mv1(InfoOptionsLegacy.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("md5", new jp0[]{new jp0(Field.class, i, ad0Var)}, wv1.l, 0, a01Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i != 0) {
            ya.q(String.valueOf(i));
        } else {
            ((InfoOptionsLegacy) obj).md5 = (Boolean) obj2;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((InfoOptionsLegacy) obj).getMd5();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
