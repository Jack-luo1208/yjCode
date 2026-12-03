package defpackage;

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class op0 {
    public static final cs2 b = new cs2(0);
    public final /* synthetic */ up0 a;

    public op0(up0 up0Var) {
        this.a = up0Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        cs2 cs2Var = b;
        cs2 cs2Var2 = (cs2) cs2Var.get(classLoader);
        if (cs2Var2 == null) {
            cs2Var2 = new cs2(0);
            cs2Var.put(classLoader, cs2Var2);
        }
        Class cls = (Class) cs2Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        cs2Var2.put(str, cls2);
        return cls2;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new qf(jv1.g("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new qf(jv1.g("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final dp0 a(String str) {
        try {
            return (dp0) c(this.a.w.v.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new qf(jv1.g("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new qf(jv1.g("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new qf(jv1.g("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new qf(jv1.g("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
