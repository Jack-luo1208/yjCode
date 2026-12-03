package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class gd extends jf {
    public final /* synthetic */ int h;
    public final es0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gd(String str, d7[] d7VarArr, es0 es0Var, int i) {
        super(str, d7VarArr);
        this.h = i;
        this.i = es0Var;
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
        jSDecoratorsBridgingObject.registerAsyncFunction(this.a, d, z, (ExpectedType[]) arrayList.toArray(new ExpectedType[0]), new dd(weakReference, str, this, xaVar, 0));
    }

    public void g(Object[] objArr, h02 h02Var, xa xaVar) {
        int i = this.h;
        es0 es0Var = this.i;
        switch (i) {
            case 0:
                ((Function2) es0Var).invoke(b7.b(this, objArr, xaVar), h02Var);
                break;
            default:
                h02Var.resolve(((Function1) es0Var).invoke(b7.b(this, objArr, xaVar)));
                break;
        }
    }
}
