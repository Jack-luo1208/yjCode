package defpackage;

import java.lang.reflect.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class an extends kn {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public an(java.lang.reflect.Field r3, boolean r4) {
        /*
            r2 = this;
            java.lang.reflect.Type r0 = r3.getGenericType()
            r0.getClass()
            if (r4 == 0) goto Le
            java.lang.Class r4 = r3.getDeclaringClass()
            goto Lf
        Le:
            r4 = 0
        Lf:
            r1 = 0
            java.lang.reflect.Type[] r1 = new java.lang.reflect.Type[r1]
            r2.<init>(r3, r0, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an.<init>(java.lang.reflect.Field, boolean):void");
    }

    @Override // defpackage.um
    public Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return ((Field) this.a).get(this.c != null ? mc.o0(objArr) : null);
    }
}
