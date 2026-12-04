package defpackage;

import expo.modules.filesystem.legacy.FileSystemUploadOptions;
import expo.modules.filesystem.legacy.FileSystemUploadType;
import expo.modules.filesystem.legacy.HttpMethod;
import expo.modules.filesystem.legacy.SessionType;
import expo.modules.kotlin.records.Field;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zj0 implements pv1 {
    public static final mv1 a;

    static {
        zj0 zj0Var = new zj0();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.i;
        ov1 ov1Var = new ov1("headers", jp0VarArr2, wv1.b(Map.class, true, vs.P(rv1Var, rv1Var)), 0, zj0Var);
        ov1 ov1Var2 = new ov1("httpMethod", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(HttpMethod.class, false, null), 1, zj0Var);
        ov1 ov1Var3 = new ov1("sessionType", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(SessionType.class, false, null), 2, zj0Var);
        ov1 ov1Var4 = new ov1("uploadType", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(FileSystemUploadType.class, false, null), 3, zj0Var);
        jp0[] jp0VarArr3 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var2 = wv1.j;
        a = new mv1(FileSystemUploadOptions.class, jp0VarArr, new ov1[]{ov1Var, ov1Var2, ov1Var3, ov1Var4, new ov1("fieldName", jp0VarArr3, rv1Var2, 4, zj0Var), new ov1("mimeType", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var2, 5, zj0Var), new ov1("parameters", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.b(Map.class, true, vs.P(rv1Var, rv1Var)), 6, zj0Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        switch (i) {
            case 0:
                ((FileSystemUploadOptions) obj).headers = (Map) obj2;
                break;
            case 1:
                obj2.getClass();
                ((FileSystemUploadOptions) obj).httpMethod = (HttpMethod) obj2;
                break;
            case 2:
                obj2.getClass();
                ((FileSystemUploadOptions) obj).sessionType = (SessionType) obj2;
                break;
            case 3:
                obj2.getClass();
                ((FileSystemUploadOptions) obj).uploadType = (FileSystemUploadType) obj2;
                break;
            case 4:
                ((FileSystemUploadOptions) obj).fieldName = (String) obj2;
                break;
            case BinaryTag.DOUBLE /* 5 */:
                ((FileSystemUploadOptions) obj).mimeType = (String) obj2;
                break;
            case BinaryTag.LIST /* 6 */:
                ((FileSystemUploadOptions) obj).parameters = (Map) obj2;
                break;
            default:
                ya.q(String.valueOf(i));
                break;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        switch (i) {
            case 0:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getHeaders();
            case 1:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getHttpMethod();
            case 2:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getSessionType();
            case 3:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getUploadType();
            case 4:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getFieldName();
            case BinaryTag.DOUBLE /* 5 */:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getMimeType();
            case BinaryTag.LIST /* 6 */:
                obj.getClass();
                return ((FileSystemUploadOptions) obj).getParameters();
            default:
                ya.q(String.valueOf(i));
                return null;
        }
    }
}
