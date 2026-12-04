package defpackage;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v73 implements TypeVariable, Type {
    public final ga1 h;

    public v73(ga1 ga1Var) {
        this.h = ga1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable) || !getName().equals(((TypeVariable) obj).getName())) {
            return false;
        }
        getGenericDeclaration();
        throw null;
    }

    @Override // java.lang.reflect.TypeVariable
    public final Type[] getBounds() {
        zg2 zg2Var = this.h.i;
        v91 v91Var = ga1.k[0];
        Object invoke = zg2Var.invoke();
        invoke.getClass();
        List list = (List) invoke;
        ArrayList arrayList = new ArrayList(ws.T(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m83.k((da1) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public final GenericDeclaration getGenericDeclaration() {
        throw new iy("An operation is not implemented: ".concat("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.h));
    }

    @Override // java.lang.reflect.TypeVariable
    public final String getName() {
        return this.h.a();
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return getName();
    }

    public final int hashCode() {
        getName();
        getGenericDeclaration();
        throw null;
    }

    public final String toString() {
        return getName();
    }
}
