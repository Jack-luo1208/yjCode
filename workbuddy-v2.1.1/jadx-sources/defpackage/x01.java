package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class x01 implements Iterable, n81 {
    public final int h;
    public final int i;
    public final int j;

    public x01(int i, int i2, int i3) {
        if (i3 == 0) {
            ya.i("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            ya.i("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.h = i;
        this.i = wu1.y(i, i2, i3);
        this.j = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof x01)) {
            return false;
        }
        if (isEmpty() && ((x01) obj).isEmpty()) {
            return true;
        }
        x01 x01Var = (x01) obj;
        return this.h == x01Var.h && this.i == x01Var.i && this.j == x01Var.j;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.h * 31) + this.i) * 31) + this.j;
    }

    public boolean isEmpty() {
        int i = this.i;
        int i2 = this.j;
        int i3 = this.h;
        return i2 > 0 ? i3 > i : i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new y01(this.h, this.i, this.j);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.i;
        int i2 = this.j;
        int i3 = this.h;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
