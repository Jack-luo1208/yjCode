package defpackage;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JNIAsyncFunctionBody;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.PromiseImpl;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class dd implements JNIAsyncFunctionBody, q92, JNIFunctionBody, y93 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ dd(Object obj, Object obj2, Object obj3, int i) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    public /* synthetic */ dd(WeakReference weakReference, String str, jf jfVar, xa xaVar, int i) {
        this.h = i;
        this.i = str;
        this.j = jfVar;
        this.k = xaVar;
    }

    public /* synthetic */ dd(pz2 pz2Var, String str, xa xaVar) {
        this.h = 4;
        this.j = pz2Var;
        this.i = str;
        this.k = xaVar;
    }

    @Override // defpackage.y93
    public Object b() {
        return ((Method) this.i).invoke(this.j, (Class) this.k);
    }

    @Override // expo.modules.kotlin.jni.JNIFunctionBody
    public Object invoke(Object[] objArr) {
        pz2 pz2Var = (pz2) this.j;
        String str = (String) this.i;
        xa xaVar = (xa) this.k;
        objArr.getClass();
        try {
            return pz2Var.g.a.s(pz2Var.h.invoke(b7.b(pz2Var, objArr, xaVar)));
        } catch (Throwable th) {
            throw new tb(pz2Var.a, str, !(th instanceof CodedException) ? new UnexpectedException(th) : th);
        }
    }

    @Override // expo.modules.kotlin.jni.JNIAsyncFunctionBody
    public void invoke(Object[] objArr, PromiseImpl promiseImpl) {
        mw mwVar;
        int i = this.h;
        r32 r32Var = r32.i;
        r32 r32Var2 = r32.h;
        Object obj = this.k;
        Object obj2 = this.j;
        Object obj3 = this.i;
        pw pwVar = null;
        switch (i) {
            case 0:
                gd gdVar = (gd) obj2;
                xa xaVar = (xa) obj;
                objArr.getClass();
                promiseImpl.getClass();
                ed edVar = new ed(promiseImpl, gdVar, (String) obj3, objArr, xaVar);
                r32 r32Var3 = gdVar.g;
                if (r32Var3 != r32Var) {
                    if (r32Var3 != r32Var2) {
                        ka1.a();
                        break;
                    } else {
                        wa2.G(xaVar.h, null, null, new fd(edVar, pwVar, 1), 3);
                        break;
                    }
                } else {
                    wa2.G(xaVar.g, null, null, new fd(edVar, pwVar, 0), 3);
                    break;
                }
            default:
                String str = (String) obj3;
                bz2 bz2Var = (bz2) obj2;
                xa xaVar2 = (xa) obj;
                objArr.getClass();
                promiseImpl.getClass();
                r32 r32Var4 = bz2Var.g;
                if (r32Var4 != r32Var2) {
                    if (r32Var4 != r32Var) {
                        ka1.a();
                        break;
                    } else {
                        mwVar = xaVar2.g;
                    }
                } else {
                    mwVar = xaVar2.h;
                }
                wa2.G(mwVar, null, null, new az2(promiseImpl, bz2Var, str, objArr, xaVar2, null), 3);
                break;
        }
    }
}
