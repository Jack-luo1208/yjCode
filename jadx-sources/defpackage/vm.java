package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vm extends kn implements mj {
    public final /* synthetic */ int e;
    public final Object f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public vm(java.lang.reflect.Constructor r5, java.lang.Object r6, int r7) {
        /*
            r4 = this;
            r4.e = r7
            r0 = 0
            switch(r7) {
                case 1: goto L2b;
                default: goto L6;
            }
        L6:
            java.lang.Class r7 = r5.getDeclaringClass()
            r7.getClass()
            java.lang.reflect.Type[] r1 = r5.getGenericParameterTypes()
            r1.getClass()
            int r2 = r1.length
            r3 = 2
            if (r2 > r3) goto L1c
            r1 = 0
            java.lang.reflect.Type[] r1 = new java.lang.reflect.Type[r1]
            goto L23
        L1c:
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
            java.lang.Object[] r1 = defpackage.mc.j0(r1, r3, r2)
        L23:
            java.lang.reflect.Type[] r1 = (java.lang.reflect.Type[]) r1
            r4.<init>(r5, r7, r0, r1)
            r4.f = r6
            return
        L2b:
            java.lang.Class r7 = r5.getDeclaringClass()
            r7.getClass()
            java.lang.reflect.Type[] r1 = r5.getGenericParameterTypes()
            r1.getClass()
            r4.<init>(r5, r7, r0, r1)
            r4.f = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm.<init>(java.lang.reflect.Constructor, java.lang.Object, int):void");
    }

    @Override // defpackage.um
    public final Object call(Object[] objArr) {
        int i = this.e;
        Object obj = this.f;
        Member member = this.a;
        objArr.getClass();
        switch (i) {
            case 0:
                d(objArr);
                wu0 wu0Var = new wu0(3);
                wu0Var.a(obj);
                wu0Var.e(objArr);
                wu0Var.a(null);
                ArrayList arrayList = wu0Var.a;
                return ((Constructor) member).newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                d(objArr);
                wu0 wu0Var2 = new wu0(2);
                wu0Var2.a(obj);
                wu0Var2.e(objArr);
                ArrayList arrayList2 = wu0Var2.a;
                return ((Constructor) member).newInstance(arrayList2.toArray(new Object[arrayList2.size()]));
        }
    }
}
