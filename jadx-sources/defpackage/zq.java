package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zq {
    public static final zq c = new zq();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, yq yqVar, hf1 hf1Var, Class cls) {
        hf1 hf1Var2 = (hf1) hashMap.get(yqVar);
        if (hf1Var2 == null || hf1Var == hf1Var2) {
            if (hf1Var2 == null) {
                hashMap.put(yqVar, hf1Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + yqVar.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + hf1Var2 + ", new value " + hf1Var);
    }

    public final xq a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            xq xqVar = (xq) hashMap2.get(superclass);
            if (xqVar == null) {
                xqVar = a(superclass, null);
            }
            hashMap.putAll(xqVar.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            xq xqVar2 = (xq) hashMap2.get(cls2);
            if (xqVar2 == null) {
                xqVar2 = a(cls2, null);
            }
            for (Map.Entry entry : xqVar2.b.entrySet()) {
                b(hashMap, (yq) entry.getKey(), (hf1) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            ou1 ou1Var = (ou1) method.getAnnotation(ou1.class);
            if (ou1Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!nf1.class.isAssignableFrom(parameterTypes[0])) {
                        ya.i("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                hf1 value = ou1Var.value();
                if (parameterTypes.length > 1) {
                    if (!hf1.class.isAssignableFrom(parameterTypes[1])) {
                        ya.i("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != hf1.ON_ANY) {
                        ya.i("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    ya.i("cannot have more than 2 params");
                    return null;
                }
                b(hashMap, new yq(i, method), value, cls);
                z = true;
            }
        }
        xq xqVar3 = new xq(hashMap);
        hashMap2.put(cls, xqVar3);
        this.b.put(cls, Boolean.valueOf(z));
        return xqVar3;
    }
}
