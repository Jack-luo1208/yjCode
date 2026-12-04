package defpackage;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q91 extends z91 implements Function1 {
    public final r91 q;

    public q91(r91 r91Var) {
        this.q = r91Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.q.get(obj);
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
