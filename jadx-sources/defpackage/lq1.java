package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lq1 {
    public final boolean a;
    public final int b;
    public final int c;

    public lq1(int i, int i2, boolean z) {
        this.a = z;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lq1)) {
            return false;
        }
        lq1 lq1Var = (lq1) obj;
        return this.a == lq1Var.a && this.b == lq1Var.b && this.c == lq1Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + st2.b(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActiveUpdateSnapshot(pointerInside=");
        sb.append(this.a);
        sb.append(", numberOfPointers=");
        sb.append(this.b);
        sb.append(", pointerType=");
        return st2.m(sb, this.c, ")");
    }
}
