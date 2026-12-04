package defpackage;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class l91 implements jr0 {
    public final /* synthetic */ int h;
    public final n91 i;

    public /* synthetic */ l91(n91 n91Var, int i) {
        this.h = i;
        this.i = n91Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        n91 n91Var = this.i;
        switch (i) {
            case 0:
                return new m91(n91Var);
            default:
                Object v = n91Var.v();
                try {
                    Object obj = ca1.t;
                    Object w = n91Var.u() ? n91Var.w() : null;
                    if (w == obj) {
                        w = null;
                    }
                    n91Var.u();
                    AccessibleObject accessibleObject = v != null ? (AccessibleObject) v : null;
                    if (accessibleObject != null) {
                        accessibleObject.setAccessible(jo0.C(n91Var));
                    }
                    if (v == null) {
                        return null;
                    }
                    if (v instanceof Field) {
                        return ((Field) v).get(w);
                    }
                    if (!(v instanceof Method)) {
                        throw new AssertionError("delegate field/method " + v + " neither field nor method");
                    }
                    int length = ((Method) v).getParameterTypes().length;
                    if (length == 0) {
                        return ((Method) v).invoke(null, null);
                    }
                    if (length == 1) {
                        Method method = (Method) v;
                        if (w == null) {
                            Class<?> cls = ((Method) v).getParameterTypes()[0];
                            cls.getClass();
                            w = ma3.e(cls);
                        }
                        return method.invoke(null, w);
                    }
                    if (length == 2) {
                        Method method2 = (Method) v;
                        Class<?> cls2 = ((Method) v).getParameterTypes()[1];
                        cls2.getClass();
                        return method2.invoke(null, w, ma3.e(cls2));
                    }
                    throw new AssertionError("delegate method " + v + " should take 0, 1, or 2 parameters");
                } catch (IllegalAccessException e) {
                    throw new n70("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", e);
                }
        }
    }
}
