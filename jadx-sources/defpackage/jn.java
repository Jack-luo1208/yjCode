package defpackage;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jn extends en {
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn(Method method) {
        super(method, false, 6);
        this.g = 0;
        method.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jn(Method method, boolean z, int i, int i2) {
        super(method, z, i);
        this.g = i2;
    }

    @Override // defpackage.en, defpackage.um
    public final Object call(Object[] objArr) {
        int i = this.g;
        objArr.getClass();
        switch (i) {
            case 0:
                d(objArr);
                return f(objArr[0], objArr.length <= 1 ? new Object[0] : mc.j0(objArr, 1, objArr.length));
            case 1:
                d(objArr);
                e(mc.p0(objArr));
                return f(null, objArr.length <= 1 ? new Object[0] : mc.j0(objArr, 1, objArr.length));
            default:
                d(objArr);
                return f(null, objArr);
        }
    }
}
