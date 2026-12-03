package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class di2 {
    public c9 a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof di2) && a21.h(this.a, ((di2) obj).a);
    }

    public final int hashCode() {
        c9 c9Var = this.a;
        if (c9Var == null) {
            return 0;
        }
        return c9Var.hashCode();
    }

    public final String toString() {
        return "RequestHolder(request=" + this.a + ")";
    }
}
