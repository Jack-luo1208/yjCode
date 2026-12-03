package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class m31 {
    public static final u40 a;
    public static final u40 b;
    public static final u40 c;
    public static final HashMap d;

    static {
        o41 o41Var = o41.k;
        u40 u40Var = new u40(o41Var, 9);
        a = u40Var;
        q41 q41Var = q41.k;
        u40 u40Var2 = new u40(q41Var, 10);
        b = u40Var2;
        p41 p41Var = p41.k;
        u40 u40Var3 = new u40(p41Var, 11);
        c = u40Var3;
        HashMap hashMap = new HashMap();
        d = hashMap;
        hashMap.put(o41Var, u40Var);
        hashMap.put(q41Var, u40Var2);
        hashMap.put(p41Var, u40Var3);
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i == 5 || i == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i == 2 || i == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i != 5 && i != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String format = String.format(str, objArr);
        if (i != 5 && i != 6) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public static boolean b(he2 he2Var, o00 o00Var, k00 k00Var) {
        o00 o00Var2;
        if (k00Var == null) {
            a(1);
            throw null;
        }
        if (o00Var instanceof om) {
            o00Var2 = r40.s((om) o00Var);
        } else {
            int i = r40.a;
            o00Var2 = o00Var;
        }
        if (c(o00Var2, k00Var)) {
            return true;
        }
        return v40.c.a(he2Var, o00Var, k00Var);
    }

    public static boolean c(o00 o00Var, k00 k00Var) {
        if (o00Var == null) {
            a(2);
            throw null;
        }
        if (k00Var == null) {
            a(3);
            throw null;
        }
        zv1 zv1Var = (zv1) r40.i(o00Var, zv1.class, false);
        zv1 zv1Var2 = (zv1) r40.i(k00Var, zv1.class, false);
        return (zv1Var2 == null || zv1Var == null || !((aw1) zv1Var).l.equals(((aw1) zv1Var2).l)) ? false : true;
    }
}
