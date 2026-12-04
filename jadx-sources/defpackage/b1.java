package defpackage;

import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class b1 implements k63 {
    public int a;
    public final mh1 b;

    public b1(sh1 sh1Var) {
        sh1Var.getClass();
        this.b = new mh1(sh1Var, new y0(1, this), new j(5, this));
    }

    public abstract Collection e();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k63) && obj.hashCode() == hashCode()) {
            k63 k63Var = (k63) obj;
            if (k63Var.getParameters().size() == getParameters().size()) {
                cr c = c();
                cr c2 = k63Var.c();
                if (c2 == null || he0.f(c) || r40.n(c) || he0.f(c2) || r40.n(c2)) {
                    return false;
                }
                return j(c2);
            }
        }
        return false;
    }

    public abstract ed1 f();

    public abstract is1 g();

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        cr c = c();
        int identityHashCode = (he0.f(c) || r40.n(c)) ? System.identityHashCode(this) : r40.g(c).a.hashCode();
        this.a = identityHashCode;
        return identityHashCode;
    }

    @Override // defpackage.k63
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final List d() {
        return ((a1) this.b.invoke()).b;
    }

    public abstract boolean j(cr crVar);

    public List k(List list) {
        return list;
    }
}
