package defpackage;

import expo.modules.filesystem.UploadTaskOptions;
import expo.modules.filesystem.UploadType;
import expo.modules.kotlin.records.Field;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fa3 implements pv1 {
    public static final mv1 a;

    static {
        fa3 fa3Var = new fa3();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.i;
        ov1 ov1Var = new ov1("headers", jp0VarArr2, wv1.b(Map.class, true, vs.P(rv1Var, rv1Var)), 0, fa3Var);
        ov1 ov1Var2 = new ov1("httpMethod", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 1, fa3Var);
        ov1 ov1Var3 = new ov1("uploadType", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(UploadType.class, false, null), 2, fa3Var);
        jp0[] jp0VarArr3 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var2 = wv1.j;
        a = new mv1(UploadTaskOptions.class, jp0VarArr, new ov1[]{ov1Var, ov1Var2, ov1Var3, new ov1("fieldName", jp0VarArr3, rv1Var2, 3, fa3Var), new ov1("mimeType", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var2, 4, fa3Var), new ov1("parameters", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.b(Map.class, true, vs.P(rv1Var, rv1Var)), 5, fa3Var)}, ij.e);
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            ((UploadTaskOptions) obj).setHeaders((Map) obj2);
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((UploadTaskOptions) obj).setHttpMethod((String) obj2);
            return;
        }
        if (i == 2) {
            obj2.getClass();
            ((UploadTaskOptions) obj).setUploadType((UploadType) obj2);
        } else {
            if (i == 3) {
                ((UploadTaskOptions) obj).setFieldName((String) obj2);
                return;
            }
            if (i == 4) {
                ((UploadTaskOptions) obj).setMimeType((String) obj2);
            } else if (i == 5) {
                ((UploadTaskOptions) obj).setParameters((Map) obj2);
            } else {
                ya.q(String.valueOf(i));
            }
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getHeaders();
        }
        if (i == 1) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getHttpMethod();
        }
        if (i == 2) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getUploadType();
        }
        if (i == 3) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getFieldName();
        }
        if (i == 4) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getMimeType();
        }
        if (i == 5) {
            obj.getClass();
            return ((UploadTaskOptions) obj).getParameters();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
