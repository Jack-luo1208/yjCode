package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o11 extends p11 {
    @Override // defpackage.um
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        Object obj = objArr[0];
        Object[] j0 = objArr.length <= 1 ? new Object[0] : mc.j0(objArr, 1, objArr.length);
        return this.a.invoke(obj, Arrays.copyOf(j0, j0.length));
    }
}
