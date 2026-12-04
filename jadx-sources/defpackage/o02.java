package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o02 {
    public final String a;
    public final pz2 b;
    public final pz2 c;

    public o02(String str, pz2 pz2Var, pz2 pz2Var2) {
        this.a = str;
        this.b = pz2Var;
        this.c = pz2Var2;
    }

    public final void a(final xa xaVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject) {
        ExpectedType[] expectedTypeArr;
        ExpectedType[] expectedTypeArr2;
        final int i = 0;
        pz2 pz2Var = this.b;
        JNIFunctionBody jNIFunctionBody = pz2Var != null ? new JNIFunctionBody(this) { // from class: n02
            public final /* synthetic */ o02 i;

            {
                this.i = this;
            }

            @Override // expo.modules.kotlin.jni.JNIFunctionBody
            public final Object invoke(Object[] objArr) {
                int i2 = i;
                xa xaVar2 = xaVar;
                o02 o02Var = this.i;
                switch (i2) {
                    case 0:
                        objArr.getClass();
                        pz2 pz2Var2 = o02Var.b;
                        return is1.f(2, pz2Var2.h.invoke(b7.b(pz2Var2, objArr, xaVar2)));
                    default:
                        objArr.getClass();
                        pz2 pz2Var3 = o02Var.c;
                        pz2Var3.h.invoke(b7.b(pz2Var3, objArr, xaVar2));
                        return null;
                }
            }
        } : null;
        pz2 pz2Var2 = this.c;
        final int i2 = 1;
        JNIFunctionBody jNIFunctionBody2 = pz2Var2 != null ? new JNIFunctionBody(this) { // from class: n02
            public final /* synthetic */ o02 i;

            {
                this.i = this;
            }

            @Override // expo.modules.kotlin.jni.JNIFunctionBody
            public final Object invoke(Object[] objArr) {
                int i22 = i2;
                xa xaVar2 = xaVar;
                o02 o02Var = this.i;
                switch (i22) {
                    case 0:
                        objArr.getClass();
                        pz2 pz2Var22 = o02Var.b;
                        return is1.f(2, pz2Var22.h.invoke(b7.b(pz2Var22, objArr, xaVar2)));
                    default:
                        objArr.getClass();
                        pz2 pz2Var3 = o02Var.c;
                        pz2Var3.h.invoke(b7.b(pz2Var3, objArr, xaVar2));
                        return null;
                }
            }
        } : null;
        boolean z = pz2Var != null && pz2Var.d();
        if (pz2Var == null || (expectedTypeArr = (ExpectedType[]) pz2Var.c().toArray(new ExpectedType[0])) == null) {
            expectedTypeArr = new ExpectedType[0];
        }
        ExpectedType[] expectedTypeArr3 = expectedTypeArr;
        boolean z2 = pz2Var2 != null && pz2Var2.d();
        if (pz2Var2 == null || (expectedTypeArr2 = (ExpectedType[]) pz2Var2.c().toArray(new ExpectedType[0])) == null) {
            expectedTypeArr2 = new ExpectedType[0];
        }
        jSDecoratorsBridgingObject.registerProperty(this.a, z, expectedTypeArr3, jNIFunctionBody, z2, expectedTypeArr2, jNIFunctionBody2);
    }
}
