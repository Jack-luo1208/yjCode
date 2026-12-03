package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cs1 implements ao {
    public final m73 a;
    public jr0 b;
    public final cs1 c;
    public final h73 d;
    public final Lazy e;

    public /* synthetic */ cs1(m73 m73Var, b50 b50Var, h73 h73Var, int i) {
        this(m73Var, (i & 2) != 0 ? null : b50Var, (cs1) null, (i & 8) != 0 ? null : h73Var);
    }

    public cs1(m73 m73Var, jr0 jr0Var, cs1 cs1Var, h73 h73Var) {
        m73Var.getClass();
        this.a = m73Var;
        this.b = jr0Var;
        this.c = cs1Var;
        this.d = h73Var;
        this.e = n20.N(xe1.i, new y0(25, this));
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
    public final cr c() {
        return null;
    }

    @Override // defpackage.k63
    public final Collection d() {
        List list = (List) this.e.getValue();
        return list == null ? zc0.h : list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!cs1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        cs1 cs1Var = (cs1) obj;
        cs1 cs1Var2 = this.c;
        if (cs1Var2 != null) {
            this = cs1Var2;
        }
        cs1 cs1Var3 = cs1Var.c;
        if (cs1Var3 != null) {
            obj = cs1Var3;
        }
        return this == obj;
    }

    @Override // defpackage.k63
    public final List getParameters() {
        return zc0.h;
    }

    @Override // defpackage.k63
    public final vc1 h() {
        ed1 b = this.a.b();
        b.getClass();
        return ij.o(b);
    }

    public final int hashCode() {
        cs1 cs1Var = this.c;
        return cs1Var != null ? cs1Var.hashCode() : super.hashCode();
    }

    public final String toString() {
        return "CapturedType(" + this.a + ')';
    }
}
