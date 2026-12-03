package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class y23 {
    public static final ThreadLocal a = new ThreadLocal();

    public static ve0 a() {
        ThreadLocal threadLocal = a;
        ve0 ve0Var = (ve0) threadLocal.get();
        if (ve0Var != null) {
            return ve0Var;
        }
        gi giVar = new gi(Thread.currentThread());
        threadLocal.set(giVar);
        return giVar;
    }
}
