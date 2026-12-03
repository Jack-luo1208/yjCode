package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class he0 {
    public static final he0 a = new he0();
    public static final zd0 b = zd0.h;
    public static final vd0 c = new vd0(gp1.g(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{"unknown class"}, 1))));
    public static final ee0 d = c(ge0.o, new String[0]);
    public static final ee0 e = c(ge0.B, new String[0]);
    public static final Set f = f73.W(new ae0());

    public static final ce0 a(de0 de0Var, boolean z, String... strArr) {
        if (!z) {
            return new ce0(de0Var, (String[]) Arrays.copyOf(strArr, strArr.length));
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return new f33(de0Var, (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }

    public static final ce0 b(de0 de0Var, String... strArr) {
        return a(de0Var, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final ee0 c(ge0 ge0Var, String... strArr) {
        ge0Var.getClass();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return e(ge0Var, zc0.h, d(ge0Var, (String[]) Arrays.copyOf(strArr2, strArr2.length)), (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }

    public static fe0 d(ge0 ge0Var, String... strArr) {
        ge0Var.getClass();
        return new fe0(ge0Var, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static ee0 e(ge0 ge0Var, List list, k63 k63Var, String... strArr) {
        ge0Var.getClass();
        return new ee0(k63Var, b(de0.ERROR_TYPE_SCOPE, k63Var.toString()), ge0Var, list, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final boolean f(k00 k00Var) {
        if (k00Var != null) {
            return (k00Var instanceof vd0) || (k00Var.i() instanceof vd0) || k00Var == b;
        }
        return false;
    }
}
