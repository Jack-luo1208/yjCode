package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gc1 {
    public final p71 a;

    public gc1(p71 p71Var) {
        p71Var.getClass();
        this.a = p71Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gc1) {
            return a21.h(this.a, ((gc1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return pa3.F(this.a).getName();
    }
}
