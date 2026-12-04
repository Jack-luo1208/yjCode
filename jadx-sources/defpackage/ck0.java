package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ck0 {
    public final String a;
    public final int b;
    public final boolean c;

    public ck0(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ck0)) {
            return false;
        }
        ck0 ck0Var = (ck0) obj;
        return a21.h(this.a, ck0Var.a) && this.b == ck0Var.b && this.c == ck0Var.c;
    }

    public final int hashCode() {
        String str = this.a;
        return Boolean.hashCode(this.c) + st2.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder h = jv1.h("MergedEvent(changedPath=", this.a, ", flags=", st2.g("WatchEventFlags(rawValue=", this.b, ")"), ", isDirectory=");
        h.append(this.c);
        h.append(")");
        return h.toString();
    }
}
