package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uf2 extends jg2 {
    public final Annotation a;

    public uf2(Annotation annotation) {
        annotation.getClass();
        this.a = annotation;
    }

    public final ArrayList b() {
        Annotation annotation = this.a;
        Method[] declaredMethods = pa3.F(pa3.A(annotation)).getDeclaredMethods();
        declaredMethods.getClass();
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object invoke = method.invoke(annotation, null);
            invoke.getClass();
            gp1 e = gp1.e(method.getName());
            Class<?> cls = invoke.getClass();
            List list = tf2.a;
            arrayList.add(Enum.class.isAssignableFrom(cls) ? new kg2(e, (Enum) invoke) : invoke instanceof Annotation ? new wf2(e, (Annotation) invoke) : invoke instanceof Object[] ? new xf2(e, (Object[]) invoke) : invoke instanceof Class ? new gg2(e, (Class) invoke) : new mg2(e, invoke));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uf2) {
            return this.a == ((uf2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.a);
    }

    public final String toString() {
        return uf2.class.getName() + ": " + this.a;
    }
}
