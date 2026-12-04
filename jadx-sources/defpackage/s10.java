package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class s10 {
    public static final o30 a;

    static {
        String str;
        o30 o30Var;
        int i = wz2.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            l20 l20Var = k80.a;
            nu0 nu0Var = zi1.a;
            nu0 nu0Var2 = nu0Var.j;
            o30Var = nu0Var;
            if (nu0Var == null) {
                o30Var = r10.q;
            }
        } else {
            o30Var = r10.q;
        }
        a = o30Var;
    }
}
