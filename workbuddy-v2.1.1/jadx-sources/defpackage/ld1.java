package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ld1 implements Comparable {
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    static {
        new ld1(2, 2, 20);
    }

    public ld1(int i, int i2, int i3) {
        this.h = i;
        this.i = i2;
        this.j = i3;
        if (i >= 0 && i < 256 && i2 >= 0 && i2 < 256 && i3 >= 0 && i3 < 256) {
            this.k = (i << 16) + (i2 << 8) + i3;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ld1 ld1Var = (ld1) obj;
        ld1Var.getClass();
        return this.k - ld1Var.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        ld1 ld1Var = obj instanceof ld1 ? (ld1) obj : null;
        return ld1Var != null && this.k == ld1Var.k;
    }

    public final int hashCode() {
        return this.k;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.h);
        sb.append('.');
        sb.append(this.i);
        sb.append('.');
        sb.append(this.j);
        return sb.toString();
    }
}
