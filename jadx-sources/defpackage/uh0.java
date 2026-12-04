package defpackage;

import expo.modules.filesystem.FileInfo;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uh0 implements pv1 {
    public static final mv1 a;

    static {
        uh0 uh0Var = new uh0();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        ov1 ov1Var = new ov1("exists", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.k, 0, uh0Var);
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.j;
        ov1 ov1Var2 = new ov1("uri", jp0VarArr2, rv1Var, 1, uh0Var);
        ov1 ov1Var3 = new ov1("md5", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 2, uh0Var);
        jp0[] jp0VarArr3 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var2 = wv1.d;
        a = new mv1(FileInfo.class, jp0VarArr, new ov1[]{ov1Var, ov1Var2, ov1Var3, new ov1("size", jp0VarArr3, rv1Var2, 3, uh0Var), new ov1("modificationTime", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var2, 4, uh0Var), new ov1("creationTime", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var2, 5, uh0Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((FileInfo) obj).setExists(((Boolean) obj2).booleanValue());
            return;
        }
        if (i == 1) {
            ((FileInfo) obj).setUri((String) obj2);
            return;
        }
        if (i == 2) {
            ((FileInfo) obj).setMd5((String) obj2);
            return;
        }
        if (i == 3) {
            ((FileInfo) obj).setSize((Long) obj2);
            return;
        }
        if (i == 4) {
            ((FileInfo) obj).setModificationTime((Long) obj2);
        } else if (i == 5) {
            ((FileInfo) obj).setCreationTime((Long) obj2);
        } else {
            ya.q(String.valueOf(i));
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((FileInfo) obj).getExists());
        }
        if (i == 1) {
            obj.getClass();
            return ((FileInfo) obj).getUri();
        }
        if (i == 2) {
            obj.getClass();
            return ((FileInfo) obj).getMd5();
        }
        if (i == 3) {
            obj.getClass();
            return ((FileInfo) obj).getSize();
        }
        if (i == 4) {
            obj.getClass();
            return ((FileInfo) obj).getModificationTime();
        }
        if (i == 5) {
            obj.getClass();
            return ((FileInfo) obj).getCreationTime();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
