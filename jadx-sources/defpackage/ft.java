package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ft {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public ft(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ft)) {
            return false;
        }
        ft ftVar = (ft) obj;
        return this.a == ftVar.a && this.b == ftVar.b && this.c == ftVar.c && this.d == ftVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + st2.b(this.c, st2.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder p = st2.p("ColorEdges(left=", this.a, ", top=", this.b, ", right=");
        p.append(this.c);
        p.append(", bottom=");
        p.append(this.d);
        p.append(")");
        return p.toString();
    }
}
