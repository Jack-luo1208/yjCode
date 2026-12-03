package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nm {
    public final xo0 a;
    public final gp1 b;

    static {
        gp1 gp1Var = lu2.f;
        xo0 xo0Var = xo0.c;
        fr0.L(gp1Var);
    }

    public nm(xo0 xo0Var, gp1 gp1Var) {
        xo0Var.getClass();
        this.a = xo0Var;
        this.b = gp1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nm)) {
            return false;
        }
        nm nmVar = (nm) obj;
        return a21.h(this.a, nmVar.a) && this.b.equals(nmVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 527) * 961);
    }

    public final String toString() {
        return gy2.A0(this.a.a.a, '.', '/') + "/" + this.b;
    }
}
