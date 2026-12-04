package defpackage;

import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bo implements ao {
    public final m73 a;
    public cs1 b;

    public bo(m73 m73Var) {
        m73Var.getClass();
        this.a = m73Var;
        m73Var.a();
    }

    @Override // defpackage.k63
    public final boolean a() {
        return false;
    }

    @Override // defpackage.ao
    public final m73 b() {
        return this.a;
    }

    @Override // defpackage.k63
    public final /* bridge */ /* synthetic */ cr c() {
        return null;
    }

    @Override // defpackage.k63
    public final Collection d() {
        m73 m73Var = this.a;
        ed1 b = m73Var.a() == ib3.l ? m73Var.b() : h().o();
        b.getClass();
        return zk2.w(b);
    }

    @Override // defpackage.k63
    public final List getParameters() {
        return zc0.h;
    }

    @Override // defpackage.k63
    public final vc1 h() {
        vc1 h = this.a.b().h0().h();
        h.getClass();
        return h;
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.a + ')';
    }
}
