package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c11 implements k63 {
    public final Set a;
    public final qz2 b;

    public c11(Set set) {
        f63.i.getClass();
        f63 f63Var = f63.j;
        f63Var.getClass();
        m83.d0(he0.a(de0.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), f63Var, this, zc0.h, false);
        this.b = new qz2(new gp2(this));
        this.a = set;
    }

    @Override // defpackage.k63
    public final boolean a() {
        return false;
    }

    @Override // defpackage.k63
    public final cr c() {
        return null;
    }

    @Override // defpackage.k63
    public final Collection d() {
        return (List) this.b.getValue();
    }

    @Override // defpackage.k63
    public final List getParameters() {
        return zc0.h;
    }

    @Override // defpackage.k63
    public final vc1 h() {
        throw null;
    }

    public final String toString() {
        return "IntegerLiteralType".concat("[" + us.o0(this.a, ",", null, null, k6.E, 30) + ']');
    }
}
