package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ce1 {
    public final gp1 a;
    public final eg2 b;

    public ce1(gp1 gp1Var, eg2 eg2Var) {
        gp1Var.getClass();
        this.a = gp1Var;
        this.b = eg2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ce1) {
            return a21.h(this.a, ((ce1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
