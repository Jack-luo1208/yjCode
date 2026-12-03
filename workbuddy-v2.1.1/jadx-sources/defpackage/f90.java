package defpackage;

import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import expo.modules.filesystem.legacy.SessionType;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f90 implements pv1 {
    public static final mv1 a;

    static {
        f90 f90Var = new f90();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        ov1 ov1Var = new ov1("md5", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.k, 0, f90Var);
        ov1 ov1Var2 = new ov1("cache", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.l, 1, f90Var);
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.i;
        a = new mv1(DownloadOptionsLegacy.class, jp0VarArr, new ov1[]{ov1Var, ov1Var2, new ov1("headers", jp0VarArr2, wv1.b(Map.class, true, vs.P(rv1Var, rv1Var)), 2, f90Var), new ov1("sessionType", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(SessionType.class, false, null), 3, f90Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((DownloadOptionsLegacy) obj).md5 = ((Boolean) obj2).booleanValue();
        } else if (i == 1) {
            ((DownloadOptionsLegacy) obj).cache = (Boolean) obj2;
        } else if (i == 2) {
            ((DownloadOptionsLegacy) obj).headers = (Map) obj2;
        } else {
            if (i != 3) {
                ya.q(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((DownloadOptionsLegacy) obj).sessionType = (SessionType) obj2;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return Boolean.valueOf(((DownloadOptionsLegacy) obj).getMd5());
        }
        if (i == 1) {
            obj.getClass();
            return ((DownloadOptionsLegacy) obj).getCache();
        }
        if (i == 2) {
            obj.getClass();
            return ((DownloadOptionsLegacy) obj).getHeaders();
        }
        if (i == 3) {
            obj.getClass();
            return ((DownloadOptionsLegacy) obj).getSessionType();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
