package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hg2 extends sg2 {
    public final Type a;
    public final i31 b;

    public hg2(Type type) {
        i31 eg2Var;
        type.getClass();
        this.a = type;
        if (type instanceof Class) {
            eg2Var = new eg2((Class) type);
        } else if (type instanceof TypeVariable) {
            eg2Var = new tg2((TypeVariable) type);
        } else {
            if (!(type instanceof ParameterizedType)) {
                w82.k("Not a classifier type (", type.getClass(), "): ", type);
                throw null;
            }
            Type rawType = ((ParameterizedType) type).getRawType();
            rawType.getClass();
            eg2Var = new eg2((Class) rawType);
        }
        this.b = eg2Var;
    }

    @Override // defpackage.sg2, defpackage.e31
    public final uf2 a(xo0 xo0Var) {
        xo0Var.getClass();
        return null;
    }

    @Override // defpackage.sg2
    public final Type b() {
        return this.a;
    }

    public final ArrayList c() {
        e31 yf2Var;
        List<Type> c = tf2.c(this.a);
        ArrayList arrayList = new ArrayList(ws.T(c));
        for (Type type : c) {
            type.getClass();
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    yf2Var = new qg2(cls);
                    arrayList.add(yf2Var);
                }
            }
            yf2Var = ((type instanceof GenericArrayType) || (z && ((Class) type).isArray())) ? new yf2(type) : type instanceof WildcardType ? new vg2((WildcardType) type) : new hg2(type);
            arrayList.add(yf2Var);
        }
        return arrayList;
    }

    public final boolean d() {
        Type type = this.a;
        if (type instanceof Class) {
            TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
            typeParameters.getClass();
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.e31
    public final Collection getAnnotations() {
        return zc0.h;
    }
}
