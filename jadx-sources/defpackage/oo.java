package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oo {
    public static final oo c = new oo(us.K0(new ArrayList()), null);
    public final Set a;
    public final tx2 b;

    public oo(Set set, tx2 tx2Var) {
        this.a = set;
        this.b = tx2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oo)) {
            return false;
        }
        oo ooVar = (oo) obj;
        return ooVar.a.equals(this.a) && a21.h(ooVar.b, this.b);
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() + 1517) * 41;
        tx2 tx2Var = this.b;
        return hashCode + (tx2Var != null ? tx2Var.hashCode() : 0);
    }
}
