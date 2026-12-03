package defpackage;

import expo.modules.filesystem.UploadTaskResult;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ga3 implements pv1 {
    public static final mv1 a;

    static {
        ga3 ga3Var = new ga3();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.i;
        a = new mv1(UploadTaskResult.class, jp0VarArr, new ov1[]{new ov1("body", jp0VarArr2, rv1Var, 0, ga3Var), new ov1("status", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a, 1, ga3Var), new ov1("headers", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.b(Map.class, false, vs.P(rv1Var, rv1Var)), 2, ga3Var)}, ij.e);
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((UploadTaskResult) obj).setBody((String) obj2);
        } else if (i == 1) {
            obj2.getClass();
            ((UploadTaskResult) obj).setStatus(((Integer) obj2).intValue());
        } else if (i != 2) {
            ya.q(String.valueOf(i));
        } else {
            obj2.getClass();
            ((UploadTaskResult) obj).setHeaders((Map) obj2);
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((UploadTaskResult) obj).getBody();
        }
        if (i == 1) {
            obj.getClass();
            return Integer.valueOf(((UploadTaskResult) obj).getStatus());
        }
        if (i == 2) {
            obj.getClass();
            return ((UploadTaskResult) obj).getHeaders();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
