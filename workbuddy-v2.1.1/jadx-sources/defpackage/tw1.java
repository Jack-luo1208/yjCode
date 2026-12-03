package defpackage;

import expo.modules.filesystem.PathInfo;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tw1 implements pv1 {
    public static final mv1 a;

    static {
        tw1 tw1Var = new tw1();
        int i = 22;
        ad0 ad0Var = ad0.h;
        Class<Field> cls = Field.class;
        a = new mv1(PathInfo.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("exists", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.k, 0, tw1Var), new ov1("isDirectory", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.l, 1, tw1Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((PathInfo) obj).setExists(((Boolean) obj2).booleanValue());
        } else if (i == 1) {
            ((PathInfo) obj).setDirectory((Boolean) obj2);
        } else {
            ya.q(String.valueOf(i));
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((PathInfo) obj).getExists());
        }
        if (i == 1) {
            obj.getClass();
            return ((PathInfo) obj).isDirectory();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
