package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fg2 {
    public final ClassLoader a;

    public /* synthetic */ fg2(ClassLoader classLoader) {
        this.a = classLoader;
    }

    public oc0 a(String str) {
        Class<?> cls;
        wg2 p;
        ClassLoader classLoader = this.a;
        str.getClass();
        try {
            cls = Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null || (p = ir0.p(cls)) == null) {
            return null;
        }
        return new oc0(15, p);
    }
}
