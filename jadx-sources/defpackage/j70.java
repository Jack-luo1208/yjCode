package defpackage;

import expo.modules.filesystem.DirectoryInfo;
import expo.modules.kotlin.records.Field;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j70 implements pv1 {
    public static final mv1 a;

    static {
        j70 j70Var = new j70();
        int i = 22;
        ad0 ad0Var = ad0.h;
        jp0[] jp0VarArr = {new jp0(av1.class, i, ad0Var)};
        Class<Field> cls = Field.class;
        ov1 ov1Var = new ov1("exists", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.k, 0, j70Var);
        jp0[] jp0VarArr2 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var = wv1.j;
        ov1 ov1Var2 = new ov1("uri", jp0VarArr2, rv1Var, 1, j70Var);
        ov1 ov1Var3 = new ov1("files", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.b(List.class, true, vs.P(wv1.i)), 2, j70Var);
        ov1 ov1Var4 = new ov1("md5", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var, 3, j70Var);
        jp0[] jp0VarArr3 = {new jp0(cls, i, ad0Var)};
        rv1 rv1Var2 = wv1.d;
        a = new mv1(DirectoryInfo.class, jp0VarArr, new ov1[]{ov1Var, ov1Var2, ov1Var3, ov1Var4, new ov1("size", jp0VarArr3, rv1Var2, 4, j70Var), new ov1("modificationTime", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var2, 5, j70Var), new ov1("creationTime", new jp0[]{new jp0(cls, i, ad0Var)}, rv1Var2, 6, j70Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        switch (i) {
            case 0:
                obj2.getClass();
                ((DirectoryInfo) obj).setExists(((Boolean) obj2).booleanValue());
                break;
            case 1:
                ((DirectoryInfo) obj).setUri((String) obj2);
                break;
            case 2:
                ((DirectoryInfo) obj).setFiles((List) obj2);
                break;
            case 3:
                ((DirectoryInfo) obj).setMd5((String) obj2);
                break;
            case 4:
                ((DirectoryInfo) obj).setSize((Long) obj2);
                break;
            case BinaryTag.DOUBLE /* 5 */:
                ((DirectoryInfo) obj).setModificationTime((Long) obj2);
                break;
            case BinaryTag.LIST /* 6 */:
                ((DirectoryInfo) obj).setCreationTime((Long) obj2);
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
                return Boolean.valueOf(((DirectoryInfo) obj).getExists());
            case 1:
                obj.getClass();
                return ((DirectoryInfo) obj).getUri();
            case 2:
                obj.getClass();
                return ((DirectoryInfo) obj).getFiles();
            case 3:
                obj.getClass();
                return ((DirectoryInfo) obj).getMd5();
            case 4:
                obj.getClass();
                return ((DirectoryInfo) obj).getSize();
            case BinaryTag.DOUBLE /* 5 */:
                obj.getClass();
                return ((DirectoryInfo) obj).getModificationTime();
            case BinaryTag.LIST /* 6 */:
                obj.getClass();
                return ((DirectoryInfo) obj).getCreationTime();
            default:
                ya.q(String.valueOf(i));
                return null;
        }
    }
}
