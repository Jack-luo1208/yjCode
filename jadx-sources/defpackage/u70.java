package defpackage;

import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u70 implements sy2 {
    public final ks1 a;
    public final fy1 b;
    public final l c;
    public final ks1 d;
    public final m70 e;
    public final m70 f;
    public final Lazy g;

    public u70(ks1 ks1Var, ty0 ty0Var) {
        fy1 fy1Var = ty0Var.m;
        l lVar = ty0Var.g;
        ks1 ks1Var2 = ty0Var.h;
        m70 m70Var = ty0Var.j;
        m70 m70Var2 = ty0Var.s;
        fy1Var.getClass();
        lVar.getClass();
        ks1Var2.getClass();
        m70Var.getClass();
        m70Var2.getClass();
        this.a = ks1Var;
        this.b = fy1Var;
        this.c = lVar;
        this.d = ks1Var2;
        this.e = m70Var;
        this.f = m70Var2;
        this.g = n20.N(xe1.h, new r70(this, 0));
    }

    @Override // defpackage.sy2
    public final Object get() {
        return (t70) this.g.getValue();
    }
}
