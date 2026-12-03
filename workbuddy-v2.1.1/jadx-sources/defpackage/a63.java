package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class a63 implements ce3 {
    public static a63 h;

    @Override // defpackage.ce3
    public zd3 b(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (zd3) newInstance;
        } catch (IllegalAccessException e) {
            w82.l(jv1.f("Cannot create an instance of ", cls), e);
            return null;
        } catch (InstantiationException e2) {
            w82.l(jv1.f("Cannot create an instance of ", cls), e2);
            return null;
        } catch (NoSuchMethodException e3) {
            w82.l(jv1.f("Cannot create an instance of ", cls), e3);
            return null;
        }
    }
}
