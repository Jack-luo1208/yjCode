package defpackage;

import expo.modules.kotlin.types.Either;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ah2 {
    public static final bh2 a;

    static {
        bh2 bh2Var = null;
        try {
            bh2Var = (bh2) ch2.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (bh2Var == null) {
            bh2Var = new bh2();
        }
        a = bh2Var;
    }

    public static p71 a(Class cls) {
        return a.b(cls);
    }

    public static da1 b(Class cls) {
        bh2 bh2Var = a;
        return bh2Var.i(bh2Var.b(cls), Collections.EMPTY_LIST, true);
    }

    public static da1 c(ja1 ja1Var, ja1 ja1Var2) {
        bh2 bh2Var = a;
        return bh2Var.i(bh2Var.b(Either.class), Arrays.asList(ja1Var, ja1Var2), false);
    }

    public static da1 d(Class cls) {
        bh2 bh2Var = a;
        return bh2Var.i(bh2Var.b(cls), Collections.EMPTY_LIST, false);
    }
}
