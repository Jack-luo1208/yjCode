package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class cg extends ss1 {
    public final Function1 a;

    public cg(Function1 function1) {
        function1.getClass();
        this.a = function1;
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        return new ExpectedType(qy.v);
    }

    @Override // defpackage.ss1, defpackage.n63
    public boolean c() {
        return this instanceof z73;
    }

    @Override // defpackage.ss1
    public final Object d(Object obj, xa xaVar, boolean z) {
        return (y73) this.a.invoke((JavaScriptTypedArray) obj);
    }
}
