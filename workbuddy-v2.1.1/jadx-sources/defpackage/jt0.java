package defpackage;

import java.io.Serializable;
import java.util.Collections;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class jt0 extends j0 implements Serializable {
    public static it0 g(j0 j0Var, j0 j0Var2, int i, li3 li3Var, Class cls) {
        return new it0(j0Var, Collections.EMPTY_LIST, j0Var2, new ht0(i, li3Var, true), cls);
    }

    public static it0 h(j0 j0Var, Object obj, j0 j0Var2, int i, li3 li3Var, Class cls) {
        return new it0(j0Var, obj, j0Var2, new ht0(i, li3Var, false), cls);
    }
}
