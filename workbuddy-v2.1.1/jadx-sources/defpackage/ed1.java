package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ed1 implements d6, id1 {
    public int h;

    public abstract sl1 c0();

    public abstract List d0();

    public abstract f63 e0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ed1)) {
            return false;
        }
        ed1 ed1Var = (ed1) obj;
        if (k0() == ed1Var.k0()) {
            return f73.c0(h10.s, m0(), ed1Var.m0());
        }
        return false;
    }

    @Override // defpackage.d6
    public final w6 getAnnotations() {
        return a7.a(e0());
    }

    public abstract k63 h0();

    public final int hashCode() {
        int hashCode;
        int i = this.h;
        if (i != 0) {
            return i;
        }
        if (pa3.S(this)) {
            hashCode = super.hashCode();
        } else {
            hashCode = (k0() ? 1 : 0) + ((d0().hashCode() + (h0().hashCode() * 31)) * 31);
        }
        this.h = hashCode;
        return hashCode;
    }

    public abstract boolean k0();

    public abstract ed1 l0(kd1 kd1Var);

    public abstract ea3 m0();
}
