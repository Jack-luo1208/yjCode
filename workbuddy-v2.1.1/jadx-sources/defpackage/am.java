package defpackage;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class am {
    public static final boolean a;

    static {
        Object cj2Var;
        try {
            cj2Var = Class.forName("java.lang.ClassValue");
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        if (!(cj2Var instanceof cj2)) {
            cj2Var = Boolean.TRUE;
        }
        Object obj = Boolean.FALSE;
        if (cj2Var instanceof cj2) {
            cj2Var = obj;
        }
        a = ((Boolean) cj2Var).booleanValue();
    }

    public static final jo0 a(Function1 function1) {
        return a ? new wq(function1) : new mu(function1);
    }
}
