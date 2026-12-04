package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class in extends en implements mj {
    public final Object[] g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public in(java.lang.reflect.Method r7, java.lang.Object[] r8) {
        /*
            r6 = this;
            r7.getClass()
            r8.getClass()
            java.lang.reflect.Type[] r0 = r7.getGenericParameterTypes()
            r0.getClass()
            int r1 = r8.length
            r2 = 0
            java.lang.String r3 = " is less than zero."
            java.lang.String r4 = "Requested element count "
            if (r1 < 0) goto L5d
            int r5 = r0.length
            int r5 = r5 - r1
            r1 = 0
            if (r5 >= 0) goto L1b
            r5 = r1
        L1b:
            if (r5 < 0) goto L55
            if (r5 != 0) goto L22
            zc0 r0 = defpackage.zc0.h
            goto L47
        L22:
            int r2 = r0.length
            if (r5 < r2) goto L2a
            java.util.List r0 = defpackage.mc.C0(r0)
            goto L47
        L2a:
            r3 = 1
            if (r5 != r3) goto L35
            int r2 = r2 - r3
            r0 = r0[r2]
            java.util.List r0 = defpackage.zk2.w(r0)
            goto L47
        L35:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r5)
            int r4 = r2 - r5
        L3c:
            if (r4 >= r2) goto L46
            r5 = r0[r4]
            r3.add(r5)
            int r4 = r4 + 1
            goto L3c
        L46:
            r0 = r3
        L47:
            java.lang.reflect.Type[] r2 = new java.lang.reflect.Type[r1]
            java.lang.Object[] r0 = r0.toArray(r2)
            java.lang.reflect.Type[] r0 = (java.lang.reflect.Type[]) r0
            r6.<init>(r7, r1, r0)
            r6.g = r8
            return
        L55:
            java.lang.String r6 = defpackage.st2.g(r4, r5, r3)
            defpackage.ya.f(r6)
            throw r2
        L5d:
            java.lang.String r6 = defpackage.st2.g(r4, r1, r3)
            defpackage.ya.f(r6)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in.<init>(java.lang.reflect.Method, java.lang.Object[]):void");
    }

    @Override // defpackage.en, defpackage.um
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        wu0 wu0Var = new wu0(2);
        wu0Var.e(this.g);
        wu0Var.e(objArr);
        ArrayList arrayList = wu0Var.a;
        return f(null, arrayList.toArray(new Object[arrayList.size()]));
    }
}
