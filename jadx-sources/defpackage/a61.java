package defpackage;

import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a61 extends ij {
    public final Constructor j;

    public a61(Constructor constructor) {
        constructor.getClass();
        this.j = constructor;
    }

    @Override // defpackage.ij
    public final String a() {
        Class<?>[] parameterTypes = this.j.getParameterTypes();
        parameterTypes.getClass();
        return mc.u0(parameterTypes, "", "<init>(", ")V", k6.J, 24);
    }
}
