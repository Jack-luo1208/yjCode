package defpackage;

import kotlin.Lazy;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class u91 extends ca1 implements Function2 {
    public final Lazy u;
    public final Lazy v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u91(i81 i81Var, r02 r02Var) {
        super(i81Var, r02Var);
        r02Var.getClass();
        s91 s91Var = new s91(this, 0);
        xe1 xe1Var = xe1.i;
        this.u = n20.N(xe1Var, s91Var);
        this.v = n20.N(xe1Var, new s91(this, 1));
    }

    @Override // defpackage.v91, defpackage.o91
    public final z91 b() {
        return (t91) this.u.getValue();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((t91) this.u.getValue()).call(obj, obj2);
    }

    @Override // defpackage.ca1
    public final z91 y() {
        return (t91) this.u.getValue();
    }
}
