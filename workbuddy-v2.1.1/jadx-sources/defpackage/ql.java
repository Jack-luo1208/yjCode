package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ql {
    public static final qz2 c = new qz2(new s5(2));
    public final int a;
    public final int b;

    public ql(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ql.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        ql qlVar = (ql) obj;
        return this.a == qlVar.a && this.b == qlVar.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return String.format(null, "%s-%s", Arrays.copyOf(new Object[]{jj1.k(this.a), jj1.k(this.b)}, 2));
    }
}
