package defpackage;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.yoga.YogaValue;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class yd3 {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();

    public static xd3 a(qa2 qa2Var, Method method, Class cls) {
        String str = "mixed";
        if (cls.equals(Dynamic.class)) {
            return new rd3(qa2Var, str, method, 5);
        }
        if (cls.equals(Boolean.TYPE)) {
            return new sd3(qa2Var, method, qa2Var.defaultBoolean());
        }
        int i = 1;
        int i2 = 0;
        if (cls.equals(Integer.TYPE)) {
            return "Color".equals(qa2Var.customType()) ? new td3(qa2Var, method, qa2Var.defaultInt(), 0) : new td3(qa2Var, method, qa2Var.defaultInt(), 1);
        }
        if (cls.equals(Float.TYPE)) {
            return new wd3(qa2Var, method, qa2Var.defaultFloat());
        }
        if (cls.equals(Double.TYPE)) {
            return new vd3(qa2Var, method, qa2Var.defaultDouble());
        }
        if (cls.equals(String.class)) {
            return new rd3(qa2Var, "String", method, 7);
        }
        if (cls.equals(Boolean.class)) {
            return new rd3(qa2Var, "boolean", method, i);
        }
        String str2 = "number";
        if (cls.equals(Float.class)) {
            return new rd3(qa2Var, str2, method, 3);
        }
        if (cls.equals(Integer.class)) {
            return "Color".equals(qa2Var.customType()) ? new rd3(qa2Var, str, method, 2) : new rd3(qa2Var, str2, method, 4);
        }
        if (cls.equals(ReadableArray.class)) {
            return new rd3(qa2Var, "Array", method, i2);
        }
        if (cls.equals(ReadableMap.class)) {
            return new rd3(qa2Var, "Map", method, 6);
        }
        if (cls.equals(YogaValue.class)) {
            return new ud3(qa2Var, "mixed", method);
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    public static void b(ra2 ra2Var, Method method, Class cls, HashMap hashMap) {
        String str;
        rd3 rd3Var;
        String[] names = ra2Var.names();
        String str2 = "mixed";
        if (cls.equals(Dynamic.class)) {
            int length = names.length;
            for (int i = 0; i < length; i++) {
                hashMap.put(names[i], new rd3(ra2Var, str2, method, i, 5));
            }
            return;
        }
        String str3 = "Color";
        if (cls.equals(Integer.TYPE)) {
            int length2 = names.length;
            for (int i2 = 0; i2 < length2; i2++) {
                hashMap.put(names[i2], "Color".equals(ra2Var.customType()) ? new td3(ra2Var, method, i2, ra2Var.defaultInt(), 0) : new td3(ra2Var, method, i2, ra2Var.defaultInt(), 1));
            }
            return;
        }
        if (cls.equals(Float.TYPE)) {
            int length3 = names.length;
            for (int i3 = 0; i3 < length3; i3++) {
                hashMap.put(names[i3], new wd3(ra2Var, method, i3, ra2Var.defaultFloat()));
            }
            return;
        }
        ra2 ra2Var2 = ra2Var;
        Method method2 = method;
        if (cls.equals(Double.TYPE)) {
            int length4 = names.length;
            int i4 = 0;
            while (i4 < length4) {
                hashMap.put(names[i4], new vd3(ra2Var2, method2, i4, ra2Var2.defaultDouble()));
                i4++;
                ra2Var2 = ra2Var;
                method2 = method;
            }
            return;
        }
        if (!cls.equals(Integer.class)) {
            throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
        }
        int length5 = names.length;
        int i5 = 0;
        while (i5 < length5) {
            String str4 = names[i5];
            if (str3.equals(ra2Var.customType())) {
                str = str3;
                rd3Var = new rd3(ra2Var, str2, method, i5, 2);
            } else {
                str = str3;
                rd3Var = new rd3(ra2Var, "number", method, i5, 4);
            }
            hashMap.put(str4, rd3Var);
            i5++;
            str3 = str;
        }
    }

    public static final Map c(Class cls) {
        Map map;
        cls.getClass();
        e0 F = wa2.F(cls.getInterfaces());
        do {
            boolean hasNext = F.hasNext();
            map = b;
            if (!hasNext) {
                HashMap hashMap = a;
                Map map2 = (Map) hashMap.get(cls);
                if (map2 != null) {
                    return map2;
                }
                Class superclass = cls.getSuperclass();
                if (superclass == null) {
                    superclass = null;
                }
                if (superclass != null) {
                    map = c(superclass);
                }
                HashMap hashMap2 = new HashMap(map);
                e0 F2 = wa2.F(cls.getDeclaredMethods());
                while (F2.hasNext()) {
                    Method method = (Method) F2.next();
                    qa2 qa2Var = (qa2) method.getAnnotation(qa2.class);
                    if (qa2Var != null) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length != 1) {
                            wc3.c(cls.getName(), method.getName(), "Wrong number of args for prop setter: ");
                            return null;
                        }
                        String name = qa2Var.name();
                        Class<?> cls2 = parameterTypes[0];
                        cls2.getClass();
                        hashMap2.put(name, a(qa2Var, method, cls2));
                    }
                    ra2 ra2Var = (ra2) method.getAnnotation(ra2.class);
                    if (ra2Var != null) {
                        Class<?>[] parameterTypes2 = method.getParameterTypes();
                        if (parameterTypes2.length != 2) {
                            wc3.c(cls.getName(), method.getName(), "Wrong number of args for group prop setter: ");
                            return null;
                        }
                        if (!a21.h(parameterTypes2[0], Integer.TYPE)) {
                            wc3.c(cls.getName(), method.getName(), "Second argument should be property index: ");
                            return null;
                        }
                        Class<?> cls3 = parameterTypes2[1];
                        cls3.getClass();
                        b(ra2Var, method, cls3, hashMap2);
                    }
                }
                hashMap.put(cls, hashMap2);
                return hashMap2;
            }
        } while (!a21.h((Class) F.next(), qb2.class));
        return map;
    }

    public static final Map d(Class cls) {
        if (cls.equals(ViewManager.class)) {
            return b;
        }
        HashMap hashMap = a;
        Map map = (Map) hashMap.get(cls);
        if (map != null) {
            return map;
        }
        Class superclass = cls.getSuperclass();
        superclass.getClass();
        HashMap hashMap2 = new HashMap(d(superclass));
        e0 F = wa2.F(cls.getDeclaredMethods());
        while (F.hasNext()) {
            Method method = (Method) F.next();
            qa2 qa2Var = (qa2) method.getAnnotation(qa2.class);
            if (qa2Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 2) {
                    wc3.c(cls.getName(), method.getName(), "Wrong number of args for prop setter: ");
                    return null;
                }
                if (!View.class.isAssignableFrom(parameterTypes[0])) {
                    wc3.c(cls.getName(), method.getName(), "First param should be a view subclass to be updated: ");
                    return null;
                }
                String name = qa2Var.name();
                Class<?> cls2 = parameterTypes[1];
                cls2.getClass();
                hashMap2.put(name, a(qa2Var, method, cls2));
            }
            ra2 ra2Var = (ra2) method.getAnnotation(ra2.class);
            if (ra2Var != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 3) {
                    wc3.c(cls.getName(), method.getName(), "Wrong number of args for group prop setter: ");
                    return null;
                }
                if (!View.class.isAssignableFrom(parameterTypes2[0])) {
                    wc3.c(cls.getName(), method.getName(), "First param should be a view subclass to be updated: ");
                    return null;
                }
                if (!a21.h(parameterTypes2[1], Integer.TYPE)) {
                    wc3.c(cls.getName(), method.getName(), "Second argument should be property index: ");
                    return null;
                }
                Class<?> cls3 = parameterTypes2[2];
                cls3.getClass();
                b(ra2Var, method, cls3, hashMap2);
            }
        }
        hashMap.put(cls, hashMap2);
        return hashMap2;
    }
}
