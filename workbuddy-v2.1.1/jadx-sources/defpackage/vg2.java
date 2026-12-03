package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vg2 extends sg2 {
    public final WildcardType a;

    public vg2(WildcardType wildcardType) {
        this.a = wildcardType;
    }

    @Override // defpackage.sg2
    public final Type b() {
        return this.a;
    }

    public final sg2 c() {
        WildcardType wildcardType = this.a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            w82.s("Wildcard types with many bounds are not yet supported: ", wildcardType);
            return null;
        }
        if (lowerBounds.length == 1) {
            Object x0 = mc.x0(lowerBounds);
            x0.getClass();
            Type type = (Type) x0;
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new qg2(cls);
                }
            }
            return ((type instanceof GenericArrayType) || (z && ((Class) type).isArray())) ? new yf2(type) : type instanceof WildcardType ? new vg2((WildcardType) type) : new hg2(type);
        }
        if (upperBounds.length == 1) {
            Type type2 = (Type) mc.x0(upperBounds);
            if (!a21.h(type2, Object.class)) {
                type2.getClass();
                boolean z2 = type2 instanceof Class;
                if (z2) {
                    Class cls2 = (Class) type2;
                    if (cls2.isPrimitive()) {
                        return new qg2(cls2);
                    }
                }
                return ((type2 instanceof GenericArrayType) || (z2 && ((Class) type2).isArray())) ? new yf2(type2) : type2 instanceof WildcardType ? new vg2((WildcardType) type2) : new hg2(type2);
            }
        }
        return null;
    }

    @Override // defpackage.e31
    public final Collection getAnnotations() {
        return zc0.h;
    }
}
