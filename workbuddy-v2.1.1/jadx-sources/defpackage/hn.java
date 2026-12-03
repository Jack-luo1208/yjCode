package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hn extends en implements mj {
    public final boolean g;
    public final Object h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public hn(java.lang.reflect.Method r5, boolean r6, java.lang.Object r7) {
        /*
            r4 = this;
            java.lang.reflect.Type[] r0 = r5.getGenericParameterTypes()
            r0.getClass()
            int r1 = r0.length
            r2 = 0
            r3 = 1
            if (r1 > r3) goto Lf
            java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r2]
            goto L14
        Lf:
            int r1 = r0.length
            java.lang.Object[] r0 = defpackage.mc.j0(r0, r3, r1)
        L14:
            java.lang.reflect.Type[] r0 = (java.lang.reflect.Type[]) r0
            r4.<init>(r5, r2, r0)
            r4.g = r6
            r4.h = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn.<init>(java.lang.reflect.Method, boolean, java.lang.Object):void");
    }

    @Override // defpackage.en, defpackage.um
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        wu0 wu0Var = new wu0(2);
        wu0Var.a(this.h);
        wu0Var.e(objArr);
        ArrayList arrayList = wu0Var.a;
        return f(null, arrayList.toArray(new Object[arrayList.size()]));
    }
}
