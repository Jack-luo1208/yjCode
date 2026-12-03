package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qw1 implements ParameterizedType, Type {
    public final Class h;
    public final Type i;
    public final Type[] j;

    public qw1(Class cls, Type type, ArrayList arrayList) {
        this.h = cls;
        this.i = type;
        this.j = (Type[]) arrayList.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return this.h.equals(parameterizedType.getRawType()) && a21.h(this.i, parameterizedType.getOwnerType()) && Arrays.equals(this.j, parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.j;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.i;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.h;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        StringBuilder sb = new StringBuilder();
        Class cls = this.h;
        Type type = this.i;
        if (type != null) {
            sb.append(m83.a(type));
            sb.append("$");
            sb.append(cls.getSimpleName());
        } else {
            sb.append(m83.a(cls));
        }
        Type[] typeArr = this.j;
        if (typeArr.length != 0) {
            mc.s0(typeArr, sb, ", ", "<", ">", "...", pw1.h);
        }
        return sb.toString();
    }

    public final int hashCode() {
        int hashCode = this.h.hashCode();
        Type type = this.i;
        return Arrays.hashCode(this.j) ^ (hashCode ^ (type != null ? type.hashCode() : 0));
    }

    public final String toString() {
        return getTypeName();
    }
}
