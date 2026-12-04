package defpackage;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.PromiseImpl;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class ed implements jr0 {
    public final /* synthetic */ PromiseImpl h;
    public final /* synthetic */ gd i;
    public final /* synthetic */ String j;
    public final /* synthetic */ Object[] k;
    public final /* synthetic */ xa l;

    public /* synthetic */ ed(PromiseImpl promiseImpl, gd gdVar, String str, Object[] objArr, xa xaVar) {
        this.h = promiseImpl;
        this.i = gdVar;
        this.j = str;
        this.k = objArr;
        this.l = xaVar;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        PromiseImpl promiseImpl = this.h;
        gd gdVar = this.i;
        String str = this.j;
        try {
            gdVar.g(this.k, promiseImpl, this.l);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            try {
                throw new tb(gdVar.a, str, !(th instanceof CodedException) ? new UnexpectedException(th) : th);
            } catch (Throwable th2) {
                if (promiseImpl.a.get()) {
                    throw th2;
                }
                promiseImpl.f(th2 instanceof CodedException ? th2 : new UnexpectedException(th2));
            }
        }
    }
}
