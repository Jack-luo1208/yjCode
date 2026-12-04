package defpackage;

import android.graphics.Insets;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m01 {
    public static final m01 e = new m01(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public m01(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static m01 a(m01 m01Var, m01 m01Var2) {
        return b(Math.max(m01Var.a, m01Var2.a), Math.max(m01Var.b, m01Var2.b), Math.max(m01Var.c, m01Var2.c), Math.max(m01Var.d, m01Var2.d));
    }

    public static m01 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new m01(i, i2, i3, i4);
    }

    public static m01 c(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return b(i, i2, i3, i4);
    }

    public final Insets d() {
        return lb.h(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m01.class != obj.getClass()) {
            return false;
        }
        m01 m01Var = (m01) obj;
        return this.d == m01Var.d && this.a == m01Var.a && this.c == m01Var.c && this.b == m01Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
