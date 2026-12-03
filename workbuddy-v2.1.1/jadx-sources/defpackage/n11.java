package defpackage;

import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n11 extends p11 implements mj {
    public final Object d;

    public n11(Method method, Object obj) {
        super(method, zc0.h);
        this.d = obj;
    }

    @Override // defpackage.um
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return this.a.invoke(this.d, Arrays.copyOf(objArr, objArr.length));
    }
}
