package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hz0 {
    public static final hz0 d;
    public int a;
    public boolean b;
    public boolean c;

    static {
        hz0 hz0Var = new hz0();
        hz0Var.a = Integer.MAX_VALUE;
        hz0Var.b = true;
        hz0Var.c = true;
        d = hz0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hz0)) {
            return false;
        }
        hz0 hz0Var = (hz0) obj;
        return this.a == hz0Var.a && this.b == hz0Var.b && this.c == hz0Var.c;
    }

    public final int hashCode() {
        return (this.a ^ (this.b ? 4194304 : 0)) ^ (this.c ? 8388608 : 0);
    }
}
