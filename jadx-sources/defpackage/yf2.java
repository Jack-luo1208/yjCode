package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yf2 extends sg2 {
    public final Type a;
    public final sg2 b;
    public final zc0 c;

    /* JADX WARN: Multi-variable type inference failed */
    public yf2(Type type) {
        sg2 qg2Var;
        sg2 sg2Var;
        this.a = type;
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    componentType.getClass();
                    qg2Var = componentType.isPrimitive() ? new qg2(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new yf2(componentType) : componentType instanceof WildcardType ? new vg2((WildcardType) componentType) : new hg2(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + type.getClass() + "): " + type);
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        genericComponentType.getClass();
        boolean z = genericComponentType instanceof Class;
        if (z) {
            Class cls2 = (Class) genericComponentType;
            if (cls2.isPrimitive()) {
                sg2Var = new qg2(cls2);
                this.b = sg2Var;
                this.c = zc0.h;
            }
        }
        qg2Var = ((genericComponentType instanceof GenericArrayType) || (z && ((Class) genericComponentType).isArray())) ? new yf2(genericComponentType) : genericComponentType instanceof WildcardType ? new vg2((WildcardType) genericComponentType) : new hg2(genericComponentType);
        sg2Var = qg2Var;
        this.b = sg2Var;
        this.c = zc0.h;
    }

    @Override // defpackage.sg2
    public final Type b() {
        return this.a;
    }

    @Override // defpackage.e31
    public final Collection getAnnotations() {
        return this.c;
    }
}
