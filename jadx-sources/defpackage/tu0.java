package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tu0 {
    public static final nl d;
    public static final nl e;
    public static final nl f;
    public static final nl g;
    public static final nl h;
    public static final nl i;
    public final int a;
    public final nl b;
    public final nl c;

    static {
        nl nlVar = nl.k;
        d = nb0.m(":");
        e = nb0.m(":status");
        f = nb0.m(":method");
        g = nb0.m(":path");
        h = nb0.m(":scheme");
        i = nb0.m(":authority");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tu0(String str, String str2) {
        this(nb0.m(str), nb0.m(str2));
        str.getClass();
        str2.getClass();
        nl nlVar = nl.k;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tu0(String str, nl nlVar) {
        this(nlVar, nb0.m(str));
        nlVar.getClass();
        str.getClass();
        nl nlVar2 = nl.k;
    }

    public tu0(nl nlVar, nl nlVar2) {
        nlVar.getClass();
        nlVar2.getClass();
        this.b = nlVar;
        this.c = nlVar2;
        this.a = nlVar2.c() + nlVar.c() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tu0)) {
            return false;
        }
        tu0 tu0Var = (tu0) obj;
        return a21.h(this.b, tu0Var.b) && a21.h(this.c, tu0Var.c);
    }

    public final int hashCode() {
        nl nlVar = this.b;
        int hashCode = (nlVar != null ? nlVar.hashCode() : 0) * 31;
        nl nlVar2 = this.c;
        return hashCode + (nlVar2 != null ? nlVar2.hashCode() : 0);
    }

    public final String toString() {
        return this.b.k() + ": " + this.c.k();
    }
}
