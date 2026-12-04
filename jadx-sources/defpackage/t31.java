package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t31 {
    public static final t31 d = new t31(wh2.STRICT, 6);
    public final wh2 a;
    public final ld1 b;
    public final wh2 c;

    public t31(wh2 wh2Var, int i) {
        this(wh2Var, (i & 2) != 0 ? new ld1(1, 0, 0) : null, wh2Var);
    }

    public t31(wh2 wh2Var, ld1 ld1Var, wh2 wh2Var2) {
        this.a = wh2Var;
        this.b = ld1Var;
        this.c = wh2Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t31)) {
            return false;
        }
        t31 t31Var = (t31) obj;
        return this.a == t31Var.a && a21.h(this.b, t31Var.b) && this.c == t31Var.c;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        ld1 ld1Var = this.b;
        return this.c.hashCode() + ((hashCode + (ld1Var == null ? 0 : ld1Var.k)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.a + ", sinceVersion=" + this.b + ", reportLevelAfter=" + this.c + ')';
    }
}
