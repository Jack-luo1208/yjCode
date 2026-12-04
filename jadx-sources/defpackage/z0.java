package defpackage;

import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z0 implements k63 {
    public final /* synthetic */ u50 a;

    public z0(u50 u50Var) {
        this.a = u50Var;
    }

    @Override // defpackage.k63
    public final boolean a() {
        return true;
    }

    @Override // defpackage.k63
    public final cr c() {
        return this.a;
    }

    @Override // defpackage.k63
    public final Collection d() {
        Collection d = this.a.K0().h0().d();
        d.getClass();
        return d;
    }

    @Override // defpackage.k63
    public final List getParameters() {
        List list = this.a.w;
        if (list != null) {
            return list;
        }
        a21.Z("typeConstructorParameters");
        throw null;
    }

    @Override // defpackage.k63
    public final vc1 h() {
        return t40.e(this.a);
    }

    public final String toString() {
        return "[typealias " + this.a.getName().b() + ']';
    }
}
