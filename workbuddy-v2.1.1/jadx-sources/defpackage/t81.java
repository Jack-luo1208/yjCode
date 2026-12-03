package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t81 extends ba1 implements Function2 {
    public final u81 q;

    public t81(u81 u81Var) {
        this.q = u81Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((t81) this.q.w.getValue()).call(obj, obj2);
        return Unit.INSTANCE;
    }

    @Override // defpackage.j91
    public final v91 m() {
        return this.q;
    }

    @Override // defpackage.x91
    public final ca1 w() {
        return this.q;
    }
}
