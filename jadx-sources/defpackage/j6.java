package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class j6 implements InvocationHandler {
    public final Class a;
    public final Map b;
    public final qz2 c;
    public final qz2 d;
    public final List e;

    public j6(Class cls, Map map, qz2 qz2Var, qz2 qz2Var2, List list) {
        this.a = cls;
        this.b = map;
        this.c = qz2Var;
        this.d = qz2Var2;
        this.e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        boolean h;
        String name = method.getName();
        Class cls = this.a;
        if (name != null) {
            int hashCode = name.hashCode();
            if (hashCode != -1776922004) {
                if (hashCode != 147696667) {
                    if (hashCode == 1444986633 && name.equals("annotationType")) {
                        return cls;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(((Number) this.d.getValue()).intValue());
                }
            } else if (name.equals("toString")) {
                return (String) this.c.getValue();
            }
        }
        boolean h2 = a21.h(name, "equals");
        Map map = this.b;
        boolean z = false;
        if (!h2 || objArr == null || objArr.length != 1) {
            if (map.containsKey(name)) {
                return map.get(name);
            }
            StringBuilder sb = new StringBuilder("Method is not supported: ");
            sb.append(method);
            sb.append(" (args: ");
            if (objArr == null) {
                objArr = new Object[0];
            }
            sb.append(mc.C0(objArr));
            sb.append(')');
            throw new iy(sb.toString());
        }
        Object x0 = mc.x0(objArr);
        Annotation annotation = x0 instanceof Annotation ? (Annotation) x0 : null;
        if (a21.h(annotation != null ? pa3.F(pa3.A(annotation)) : null, cls)) {
            List<Method> list = this.e;
            if (list == null || !list.isEmpty()) {
                for (Method method2 : list) {
                    Object obj2 = map.get(method2.getName());
                    Object invoke = method2.invoke(x0, null);
                    if (obj2 instanceof boolean[]) {
                        invoke.getClass();
                        h = Arrays.equals((boolean[]) obj2, (boolean[]) invoke);
                    } else if (obj2 instanceof char[]) {
                        invoke.getClass();
                        h = Arrays.equals((char[]) obj2, (char[]) invoke);
                    } else if (obj2 instanceof byte[]) {
                        invoke.getClass();
                        h = Arrays.equals((byte[]) obj2, (byte[]) invoke);
                    } else if (obj2 instanceof short[]) {
                        invoke.getClass();
                        h = Arrays.equals((short[]) obj2, (short[]) invoke);
                    } else if (obj2 instanceof int[]) {
                        invoke.getClass();
                        h = Arrays.equals((int[]) obj2, (int[]) invoke);
                    } else if (obj2 instanceof float[]) {
                        invoke.getClass();
                        h = Arrays.equals((float[]) obj2, (float[]) invoke);
                    } else if (obj2 instanceof long[]) {
                        invoke.getClass();
                        h = Arrays.equals((long[]) obj2, (long[]) invoke);
                    } else if (obj2 instanceof double[]) {
                        invoke.getClass();
                        h = Arrays.equals((double[]) obj2, (double[]) invoke);
                    } else if (obj2 instanceof Object[]) {
                        invoke.getClass();
                        h = Arrays.equals((Object[]) obj2, (Object[]) invoke);
                    } else {
                        h = a21.h(obj2, invoke);
                    }
                    if (!h) {
                        break;
                    }
                }
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
