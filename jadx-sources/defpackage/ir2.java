package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ir2 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof ir2) {
            return this.a == ((ir2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return st2.g("SharedObjectId(value=", this.a, ")");
    }
}
