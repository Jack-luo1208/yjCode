package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ki2 {
    public final int a;
    public final int b;

    public ki2(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i <= 0) {
            w82.r("Check failed.");
            throw null;
        }
        if (i2 > 0) {
            return;
        }
        w82.r("Check failed.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ki2)) {
            return false;
        }
        ki2 ki2Var = (ki2) obj;
        return this.a == ki2Var.a && this.b == ki2Var.b;
    }

    public final int hashCode() {
        return ((this.a + 31) * 31) + this.b;
    }

    public final String toString() {
        return String.format(null, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)}, 2));
    }
}
