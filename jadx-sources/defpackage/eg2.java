package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class eg2 extends jg2 implements e31, i31, j41 {
    public final Class a;

    public eg2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override // defpackage.e31
    public final uf2 a(xo0 xo0Var) {
        Annotation[] declaredAnnotations;
        xo0Var.getClass();
        Class cls = this.a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return jo0.q(declaredAnnotations, xo0Var);
    }

    public final List b() {
        Field[] declaredFields = this.a.getDeclaredFields();
        declaredFields.getClass();
        return bq2.U(new d53(new bl0(mc.a0(declaredFields), false, bg2.h), cg2.h));
    }

    public final xo0 c() {
        return tf2.a(this.a).a();
    }

    public final List d() {
        Method[] declaredMethods = this.a.getDeclaredMethods();
        declaredMethods.getClass();
        return bq2.U(new d53(new bl0(mc.a0(declaredMethods), true, new j(26, this)), dg2.h));
    }

    public final gp1 e() {
        Class cls = this.a;
        if (!cls.isAnonymousClass()) {
            return gp1.e(cls.getSimpleName());
        }
        String name = cls.getName();
        int N0 = yx2.N0(0, 6, name, ".");
        if (N0 != -1) {
            name = name.substring(1 + N0, name.length());
        }
        return gp1.e(name);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eg2) {
            return a21.h(this.a, ((eg2) obj).a);
        }
        return false;
    }

    public final ArrayList f() {
        Class cls = this.a;
        cls.getClass();
        l lVar = wu1.f;
        if (lVar == null) {
            try {
                lVar = new l(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 11);
            } catch (NoSuchMethodException unused) {
                lVar = new l(r2, r2, r2, r2, 11);
            }
            wu1.f = lVar;
        }
        Method method = (Method) lVar.l;
        r2 = method != null ? (Object[]) method.invoke(cls, null) : null;
        if (r2 == null) {
            r2 = new Object[0];
        }
        ArrayList arrayList = new ArrayList(r2.length);
        for (Object obj : r2) {
            arrayList.add(new rg2(obj));
        }
        return arrayList;
    }

    public final boolean g() {
        Class cls = this.a;
        cls.getClass();
        l lVar = wu1.f;
        Boolean bool = null;
        if (lVar == null) {
            try {
                lVar = new l(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 11);
            } catch (NoSuchMethodException unused) {
                lVar = new l(bool, bool, bool, bool, 11);
            }
            wu1.f = lVar;
        }
        Method method = (Method) lVar.k;
        if (method != null) {
            Object invoke = method.invoke(cls, null);
            invoke.getClass();
            bool = (Boolean) invoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // defpackage.e31
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class cls = this.a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? zc0.h : jo0.v(declaredAnnotations);
    }

    @Override // defpackage.j41
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.a.getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new tg2(typeVariable));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return eg2.class.getName() + ": " + this.a;
    }
}
