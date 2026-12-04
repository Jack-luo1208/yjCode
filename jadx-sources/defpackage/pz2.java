package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pz2 extends b7 {
    public final fj2 g;
    public final Function1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz2(String str, d7[] d7VarArr, fj2 fj2Var, Function1 function1) {
        super(str, d7VarArr);
        str.getClass();
        this.g = fj2Var;
        this.h = function1;
    }

    @Override // defpackage.b7
    public final void a(xa xaVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str) {
        str.getClass();
        jSDecoratorsBridgingObject.registerSyncFunction(this.a, d(), this.e, (ExpectedType[]) c().toArray(new ExpectedType[0]), this.g.a.getReturnType().h, new dd(this, str, xaVar));
    }
}
