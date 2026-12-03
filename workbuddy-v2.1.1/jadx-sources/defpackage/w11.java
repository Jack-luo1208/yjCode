package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w11 implements k63, l63 {
    public ed1 a;
    public final LinkedHashSet b;
    public final int c;

    public w11(AbstractCollection abstractCollection) {
        abstractCollection.getClass();
        abstractCollection.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(abstractCollection);
        this.b = linkedHashSet;
        this.c = linkedHashSet.hashCode();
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
        return this.b;
    }

    public final ks2 e() {
        f63.i.getClass();
        return m83.e0(f63.j, this, zc0.h, false, zk2.e("member scope for intersection type", this.b), new j(15, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w11)) {
            return false;
        }
        return a21.h(this.b, ((w11) obj).b);
    }

    public final String f(Function1 function1) {
        function1.getClass();
        return us.o0(us.C0(this.b, new v11(0, function1)), " & ", "{", "}", new j(14, function1), 24);
    }

    @Override // defpackage.k63
    public final List getParameters() {
        return zc0.h;
    }

    @Override // defpackage.k63
    public final vc1 h() {
        vc1 h = ((ed1) this.b.iterator().next()).h0().h();
        h.getClass();
        return h;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return f(k6.F);
    }
}
