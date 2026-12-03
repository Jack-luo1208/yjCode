package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class i81 implements wp {
    public static final gh2 h = new gh2("<v#(\\d+)>");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
    public static void m(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        Class cls;
        cls = DefaultConstructorMarker.class;
        boolean h2 = a21.h(us.r0(arrayList2), cls);
        ArrayList arrayList3 = arrayList2;
        if (h2) {
            arrayList3 = arrayList2.subList(0, arrayList2.size() - 1);
        }
        arrayList.addAll(arrayList3);
        int size = (arrayList3.size() + 31) / 32;
        for (int i = 0; i < size; i++) {
            Class cls2 = Integer.TYPE;
            cls2.getClass();
            arrayList.add(cls2);
        }
        arrayList.add(z ? DefaultConstructorMarker.class : Object.class);
    }

    public static Method v(Class cls, String str, Class[] clsArr, Class cls2, boolean z) {
        Method v;
        if (z) {
            clsArr[0] = cls;
        }
        Method y = y(cls, str, clsArr, cls2);
        if (y != null) {
            return y;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (v = v(superclass, str, clsArr, cls2, z)) != null) {
            return v;
        }
        e0 F = wa2.F(cls.getInterfaces());
        while (true) {
            Class<?> cls3 = null;
            if (!F.hasNext()) {
                return null;
            }
            Class cls4 = (Class) F.next();
            cls4.getClass();
            Method v2 = v(cls4, str, clsArr, cls2, z);
            if (v2 != null) {
                return v2;
            }
            if (z) {
                try {
                    cls3 = Class.forName(cls4.getName().concat("$DefaultImpls"), false, tf2.d(cls4));
                } catch (ClassNotFoundException unused) {
                }
                if (cls3 != null) {
                    clsArr[0] = cls4;
                    Method y2 = y(cls3, str, clsArr, cls2);
                    if (y2 != null) {
                        return y2;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static Method y(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (a21.h(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            declaredMethods.getClass();
            for (Method method : declaredMethods) {
                if (a21.h(method.getName(), str) && a21.h(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final Method n(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        if (str.equals("<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(a());
        }
        jp0 w = w(str2, true);
        m(arrayList, (ArrayList) w.i, false);
        Class t = t();
        String concat = str.concat("$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class cls = (Class) w.j;
        cls.getClass();
        return v(t, concat, clsArr, cls, z);
    }

    public final Method o(String str, String str2) {
        Method v;
        str.getClass();
        str2.getClass();
        if (str.equals("<init>")) {
            return null;
        }
        jp0 w = w(str2, true);
        Class[] clsArr = (Class[]) ((ArrayList) w.i).toArray(new Class[0]);
        Class cls = (Class) w.j;
        cls.getClass();
        Method v2 = v(t(), str, clsArr, cls, false);
        if (v2 != null) {
            return v2;
        }
        if (!t().isInterface() || (v = v(Object.class, str, clsArr, cls, false)) == null) {
            return null;
        }
        return v;
    }

    public abstract Collection p();

    public abstract Collection q(gp1 gp1Var);

    public abstract r02 r(int i);

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0019 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List s(defpackage.sl1 r8, defpackage.g81 r9) {
        /*
            r7 = this;
            r8.getClass()
            h81 r0 = new h81
            r1 = 20
            r0.<init>(r1, r7)
            r7 = 3
            r1 = 0
            java.util.Collection r7 = defpackage.wu1.v(r8, r1, r7)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        L19:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L5c
            java.lang.Object r2 = r7.next()
            k00 r2 = (defpackage.k00) r2
            boolean r3 = r2 instanceof defpackage.om
            if (r3 == 0) goto L55
            r3 = r2
            om r3 = (defpackage.om) r3
            u40 r4 = r3.getVisibility()
            u40 r5 = defpackage.v40.h
            boolean r4 = defpackage.a21.h(r4, r5)
            if (r4 != 0) goto L55
            int r3 = r3.B()
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == r4) goto L43
            r3 = r5
            goto L44
        L43:
            r3 = r6
        L44:
            g81 r4 = defpackage.g81.h
            if (r9 != r4) goto L49
            goto L4a
        L49:
            r5 = r6
        L4a:
            if (r3 != r5) goto L55
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.q(r0, r3)
            o71 r2 = (defpackage.o71) r2
            goto L56
        L55:
            r2 = r1
        L56:
            if (r2 == 0) goto L19
            r8.add(r2)
            goto L19
        L5c:
            java.util.List r7 = defpackage.us.G0(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i81.s(sl1, g81):java.util.List");
    }

    public Class t() {
        Class a = a();
        List list = tf2.a;
        a.getClass();
        Class cls = (Class) tf2.c.get(a);
        return cls == null ? a() : cls;
    }

    public abstract Collection u(gp1 gp1Var);

    public final jp0 w(String str, boolean z) {
        int J0;
        ArrayList arrayList = new ArrayList();
        int i = 1;
        while (str.charAt(i) != ')') {
            int i2 = i;
            while (str.charAt(i2) == '[') {
                i2++;
            }
            char charAt = str.charAt(i2);
            if (yx2.E0("VZCBSIFJD", charAt)) {
                J0 = i2 + 1;
            } else {
                if (charAt != 'L') {
                    throw new iy("Unknown type prefix in the method signature: ".concat(str));
                }
                J0 = yx2.J0(str, ';', i, 4) + 1;
            }
            arrayList.add(x(i, J0, str));
            i = J0;
        }
        return new jp0(arrayList, 9, z ? x(i + 1, str.length(), str) : null);
    }

    public final Class x(int i, int i2, String str) {
        char charAt = str.charAt(i);
        if (charAt == 'F') {
            return Float.TYPE;
        }
        if (charAt == 'L') {
            ClassLoader d = tf2.d(a());
            String replace = str.substring(i + 1, i2 - 1).replace('/', '.');
            replace.getClass();
            Class<?> loadClass = d.loadClass(replace);
            loadClass.getClass();
            return loadClass;
        }
        if (charAt == 'S') {
            return Short.TYPE;
        }
        if (charAt == 'V') {
            Class cls = Void.TYPE;
            cls.getClass();
            return cls;
        }
        if (charAt == 'I') {
            return Integer.TYPE;
        }
        if (charAt == 'J') {
            return Long.TYPE;
        }
        if (charAt == 'Z') {
            return Boolean.TYPE;
        }
        if (charAt == '[') {
            Class x = x(i + 1, i2, str);
            xo0 xo0Var = ma3.a;
            x.getClass();
            return Array.newInstance((Class<?>) x, 0).getClass();
        }
        switch (charAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new iy("Unknown type prefix in the method signature: ".concat(str));
        }
    }
}
