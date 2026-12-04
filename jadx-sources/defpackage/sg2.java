package defpackage;

import java.lang.reflect.Type;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class sg2 implements e31 {
    @Override // defpackage.e31
    public uf2 a(xo0 xo0Var) {
        Object obj;
        xo0Var.getClass();
        Iterator it = getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (a21.h(tf2.a(pa3.F(pa3.A(((uf2) obj).a))).a(), xo0Var)) {
                break;
            }
        }
        return (uf2) obj;
    }

    public abstract Type b();

    public final boolean equals(Object obj) {
        return (obj instanceof sg2) && a21.h(b(), ((sg2) obj).b());
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + b();
    }
}
