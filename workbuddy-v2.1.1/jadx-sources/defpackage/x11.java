package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x11 {
    public final int a;
    public final int b;
    public final String c;

    public x11(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x11)) {
            return false;
        }
        x11 x11Var = (x11) obj;
        return this.a == x11Var.a && this.b == x11Var.b && this.c.equals(x11Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + st2.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return st2.o(st2.p("Interval(start=", this.a, ", end=", this.b, ", id="), this.c, ")");
    }
}
