package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class jd3 {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public static final void a() {
        yd3.a.clear();
        yd3.b.clear();
        a.clear();
        b.clear();
    }

    public static Object b(Class cls) {
        String name = cls.getName();
        try {
            return Class.forName(name.concat("$$PropsSetter")).newInstance();
        } catch (ClassNotFoundException unused) {
            wg0.t("ViewManagerPropertyUpdater", "Could not find generated setter for " + cls);
            return null;
        } catch (IllegalAccessException e) {
            w82.l("Unable to instantiate methods getter for ".concat(name), e);
            return null;
        } catch (InstantiationException e2) {
            w82.l("Unable to instantiate methods getter for ".concat(name), e2);
            return null;
        }
    }

    public static id3 c(Class cls) {
        HashMap hashMap = a;
        id3 id3Var = (id3) hashMap.get(cls);
        if (id3Var == null) {
            id3Var = (id3) b(cls);
            if (id3Var == null) {
                id3Var = new id3(cls);
            }
            hashMap.put(cls, id3Var);
        }
        return id3Var;
    }
}
