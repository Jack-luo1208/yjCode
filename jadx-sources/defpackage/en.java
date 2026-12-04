package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class en extends kn {
    public final /* synthetic */ int e = 0;
    public final boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public en(java.lang.reflect.Field r5, boolean r6, boolean r7) {
        /*
            r4 = this;
            r0 = 0
            r4.e = r0
            java.lang.Class r1 = java.lang.Void.TYPE
            r1.getClass()
            if (r7 == 0) goto Lf
            java.lang.Class r7 = r5.getDeclaringClass()
            goto L10
        Lf:
            r7 = 0
        L10:
            java.lang.reflect.Type r2 = r5.getGenericType()
            r3 = 1
            java.lang.reflect.Type[] r3 = new java.lang.reflect.Type[r3]
            r3[r0] = r2
            r4.<init>(r5, r1, r7, r3)
            r4.f = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en.<init>(java.lang.reflect.Field, boolean, boolean):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ en(java.lang.reflect.Method r2, boolean r3, int r4) {
        /*
            r1 = this;
            r0 = 1
            r1.e = r0
            r4 = r4 & 2
            if (r4 == 0) goto L10
            int r3 = r2.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isStatic(r3)
            r3 = r3 ^ r0
        L10:
            java.lang.reflect.Type[] r4 = r2.getGenericParameterTypes()
            r4.getClass()
            r1.<init>(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en.<init>(java.lang.reflect.Method, boolean, int):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public en(java.lang.reflect.Method r2, boolean r3, java.lang.reflect.Type[] r4) {
        /*
            r1 = this;
            r0 = 1
            r1.e = r0
            java.lang.reflect.Type r0 = r2.getGenericReturnType()
            r0.getClass()
            if (r3 == 0) goto L11
            java.lang.Class r3 = r2.getDeclaringClass()
            goto L12
        L11:
            r3 = 0
        L12:
            r1.<init>(r2, r0, r3, r4)
            java.lang.Class r2 = java.lang.Void.TYPE
            boolean r2 = r0.equals(r2)
            r1.f = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en.<init>(java.lang.reflect.Method, boolean, java.lang.reflect.Type[]):void");
    }

    @Override // defpackage.um
    public Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        ((Field) this.a).set(this.c != null ? mc.o0(objArr) : null, mc.v0(objArr));
        return Unit.INSTANCE;
    }

    @Override // defpackage.kn
    public void d(Object[] objArr) {
        switch (this.e) {
            case 0:
                objArr.getClass();
                super.d(objArr);
                if (this.f && mc.v0(objArr) == null) {
                    ya.i("null is not allowed as a value for this property.");
                    break;
                }
                break;
            default:
                super.d(objArr);
                break;
        }
    }

    public Object f(Object obj, Object[] objArr) {
        objArr.getClass();
        return this.f ? Unit.INSTANCE : ((Method) this.a).invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }
}
