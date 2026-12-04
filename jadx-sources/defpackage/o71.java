package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class o71 implements k71, ha1 {
    public final zg2 h = a21.L(null, new l71(this, 0));
    public final zg2 i = a21.L(null, new l71(this, 1));
    public final zg2 j = a21.L(null, new l71(this, 2));
    public final zg2 k = a21.L(null, new l71(this, 3));
    public final zg2 l = a21.L(null, new l71(this, 4));
    public final Lazy m = n20.N(xe1.i, new l71(this, 5));

    public static Object n(fa1 fa1Var) {
        Class F = pa3.F(wu1.x(fa1Var));
        if (F.isArray()) {
            Object newInstance = Array.newInstance(F.getComponentType(), 0);
            newInstance.getClass();
            return newInstance;
        }
        throw new iy("Cannot instantiate the default empty array of type " + F.getSimpleName() + ", because it is not an array type");
    }

    @Override // defpackage.k71
    public final Object call(Object... objArr) {
        objArr.getClass();
        try {
            return o().call(objArr);
        } catch (IllegalAccessException e) {
            throw new n70(e);
        }
    }

    @Override // defpackage.k71
    public final Object callBy(Map map) {
        Object n;
        map.getClass();
        boolean z = false;
        if (t()) {
            List<h91> parameters = getParameters();
            ArrayList arrayList = new ArrayList(ws.T(parameters));
            for (h91 h91Var : parameters) {
                if (map.containsKey(h91Var)) {
                    n = map.get(h91Var);
                    if (n == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + h91Var + ')');
                    }
                } else if (h91Var.m()) {
                    n = null;
                } else {
                    if (!h91Var.n()) {
                        w82.o("No argument provided for a required parameter: ", h91Var);
                        return null;
                    }
                    n = n(h91Var.f());
                }
                arrayList.add(n);
            }
            um q = q();
            if (q == null) {
                ya.x("This callable does not support a default call: ", r());
                return null;
            }
            try {
                return q.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e) {
                throw new n70(e);
            }
        }
        List<h91> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return o().call(isSuspend() ? new pw[]{null} : new pw[0]);
            } catch (IllegalAccessException e2) {
                throw new n70(e2);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) ((Object[]) this.l.invoke()).clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        boolean booleanValue = ((Boolean) this.m.getValue()).booleanValue();
        int i = 0;
        for (h91 h91Var2 : parameters2) {
            int s = booleanValue ? s(h91Var2) : 1;
            if (map.containsKey(h91Var2)) {
                objArr[h91Var2.i] = map.get(h91Var2);
            } else if (h91Var2.m()) {
                if (booleanValue) {
                    int i2 = i + s;
                    for (int i3 = i; i3 < i2; i3++) {
                        int i4 = (i3 / 32) + size;
                        Object obj = objArr[i4];
                        obj.getClass();
                        objArr[i4] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i3 % 32)));
                    }
                } else {
                    int i5 = (i / 32) + size;
                    Object obj2 = objArr[i5];
                    obj2.getClass();
                    objArr[i5] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i % 32)));
                }
                z = true;
            } else if (!h91Var2.n()) {
                w82.o("No argument provided for a required parameter: ", h91Var2);
                return null;
            }
            if (h91Var2.j == e91.j) {
                i += s;
            }
        }
        if (!z) {
            try {
                return o().call(Arrays.copyOf(objArr, size));
            } catch (IllegalAccessException e3) {
                throw new n70(e3);
            }
        }
        um q2 = q();
        if (q2 == null) {
            ya.x("This callable does not support a default call: ", r());
            return null;
        }
        try {
            return q2.call(objArr);
        } catch (IllegalAccessException e4) {
            throw new n70(e4);
        }
    }

    @Override // defpackage.j71
    public final List getAnnotations() {
        Object invoke = this.h.invoke();
        invoke.getClass();
        return (List) invoke;
    }

    @Override // defpackage.k71
    public final List getParameters() {
        Object invoke = this.i.invoke();
        invoke.getClass();
        return (List) invoke;
    }

    @Override // defpackage.k71
    public final da1 getReturnType() {
        Object invoke = this.j.invoke();
        invoke.getClass();
        return (da1) invoke;
    }

    @Override // defpackage.k71
    public final List getTypeParameters() {
        Object invoke = this.k.invoke();
        invoke.getClass();
        return (List) invoke;
    }

    @Override // defpackage.k71
    public final ma1 getVisibility() {
        u40 visibility = r().getVisibility();
        visibility.getClass();
        xo0 xo0Var = ma3.a;
        if (visibility.equals(v40.e)) {
            return ma1.h;
        }
        if (visibility.equals(v40.c)) {
            return ma1.i;
        }
        if (visibility.equals(v40.d)) {
            return ma1.j;
        }
        if (visibility.equals(v40.a) || visibility.equals(v40.b)) {
            return ma1.k;
        }
        return null;
    }

    @Override // defpackage.k71
    public final boolean isAbstract() {
        return r().t() == pn1.l;
    }

    @Override // defpackage.k71
    public final boolean isFinal() {
        return r().t() == pn1.i;
    }

    @Override // defpackage.k71
    public final boolean isOpen() {
        return r().t() == pn1.k;
    }

    public abstract um o();

    public abstract i81 p();

    public abstract um q();

    public abstract om r();

    public final int s(h91 h91Var) {
        if (!((Boolean) this.m.getValue()).booleanValue()) {
            ya.i("Check if parametersNeedMFVCFlattening is true before");
            return 0;
        }
        fa1 f = h91Var.f();
        xo0 xo0Var = ma3.a;
        ed1 ed1Var = f.h;
        if (ed1Var == null || !d01.f(ed1Var)) {
            return 1;
        }
        ArrayList J = pa3.J(m83.d(h91Var.f().h));
        J.getClass();
        return J.size();
    }

    public final boolean t() {
        return a21.h(getName(), "<init>") && p().a().isAnnotation();
    }

    public abstract boolean u();
}
