package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q81 extends ba1 implements Function1 {
    public final r81 q;

    public q81(r81 r81Var) {
        this.q = r81Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((q81) this.q.w.getValue()).call(obj);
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
