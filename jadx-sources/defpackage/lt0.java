package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lt0 implements GenericArrayType, Type {
    public final Type h;

    public lt0(Type type) {
        type.getClass();
        this.h = type;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return a21.h(this.h, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.h;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return m83.a(this.h) + "[]";
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}
