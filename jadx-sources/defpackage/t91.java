package defpackage;

import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t91 extends z91 implements Function2 {
    public final u91 q;

    public t91(u91 u91Var) {
        this.q = u91Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((t91) this.q.u.getValue()).call(obj, obj2);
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
