package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bz2 extends jf {
    public final xr0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz2(String str, d7[] d7VarArr, xr0 xr0Var) {
        super(str, d7VarArr);
        str.getClass();
        this.h = xr0Var;
    }

    @Override // defpackage.b7
    public final void a(xa xaVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str) {
        str.getClass();
        WeakReference weakReference = new WeakReference(xaVar);
        boolean d = d();
        boolean z = this.e;
        d7[] d7VarArr = this.b;
        ArrayList arrayList = new ArrayList(d7VarArr.length);
        for (d7 d7Var : d7VarArr) {
            arrayList.add(((n63) d7Var.c.getValue()).b());
        }
        jSDecoratorsBridgingObject.registerAsyncFunction(this.a, d, z, (ExpectedType[]) arrayList.toArray(new ExpectedType[0]), new dd(weakReference, str, this, xaVar, 3));
    }
}
