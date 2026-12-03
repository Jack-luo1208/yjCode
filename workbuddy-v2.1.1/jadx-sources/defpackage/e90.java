package defpackage;

import expo.modules.filesystem.DownloadOptions;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e90 implements pv1 {
    public static final mv1 a;

    static {
        e90 e90Var = new e90();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.i;
        a = new mv1(DownloadOptions.class, jp0VarArr, new ov1[]{new ov1("headers", jp0VarArr2, wv1.b(Map.class, false, vs.P(rv1Var, rv1Var)), 0, e90Var), new ov1("idempotent", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.k, 1, e90Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((DownloadOptions) obj).headers = (Map) obj2;
        } else {
            if (i != 1) {
                ya.q(String.valueOf(i));
                return;
            }
            obj2.getClass();
            ((DownloadOptions) obj).idempotent = ((Boolean) obj2).booleanValue();
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((DownloadOptions) obj).getHeaders();
        }
        if (i == 1) {
            obj.getClass();
            return Boolean.valueOf(((DownloadOptions) obj).getIdempotent());
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
