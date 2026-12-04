package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rg2 extends ng2 {
    public final Object a;

    public rg2(Object obj) {
        obj.getClass();
        this.a = obj;
    }

    @Override // defpackage.ng2
    public final Member b() {
        Object obj = this.a;
        obj.getClass();
        b31 b31Var = bq1.s;
        Method method = null;
        if (b31Var == null) {
            Class<?> cls = obj.getClass();
            try {
                b31Var = new b31(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                b31Var = new b31(null, null);
            }
            bq1.s = b31Var;
        }
        Method method2 = b31Var.b;
        if (method2 != null) {
            Object invoke = method2.invoke(obj, null);
            invoke.getClass();
            method = (Method) invoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    public final sg2 f() {
        Object obj = this.a;
        obj.getClass();
        b31 b31Var = bq1.s;
        Class cls = null;
        if (b31Var == null) {
            Class<?> cls2 = obj.getClass();
            try {
                b31Var = new b31(cls2.getMethod("getType", null), cls2.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                b31Var = new b31(null, null);
            }
            bq1.s = b31Var;
        }
        Method method = b31Var.a;
        if (method != null) {
            Object invoke = method.invoke(obj, null);
            invoke.getClass();
            cls = (Class) invoke;
        }
        if (cls != null) {
            return new hg2(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
