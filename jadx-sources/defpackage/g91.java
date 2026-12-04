package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g91 implements Type {
    public final Type[] h;
    public final int i;

    public g91(Type[] typeArr) {
        this.h = typeArr;
        this.i = Arrays.hashCode(typeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g91) {
            return Arrays.equals(this.h, ((g91) obj).h);
        }
        return false;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return mc.u0(this.h, ", ", "[", "]", null, 56);
    }

    public final int hashCode() {
        return this.i;
    }

    public final String toString() {
        return getTypeName();
    }
}
