package defpackage;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class cm2 {
    public static final List a = vs.P(Application.class, ul2.class);
    public static final List b = zk2.w(ul2.class);

    public static final Constructor a(Class cls, List list) {
        list.getClass();
        Constructor<?>[] constructors = cls.getConstructors();
        constructors.getClass();
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List C0 = mc.C0(parameterTypes);
            if (list.equals(C0)) {
                return constructor;
            }
            if (list.size() == C0.size() && C0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final zd3 b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (zd3) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            w82.l(jv1.f("Failed to access ", cls), e);
            return null;
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            w82.l(jv1.f("An exception happened in constructor of ", cls), e3.getCause());
            return null;
        }
    }
}
