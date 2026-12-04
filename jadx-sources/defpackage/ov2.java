package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ov2 implements qv2 {
    public final xv2 a;

    public ov2(xv2 xv2Var) {
        this.a = xv2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ov2) && this.a.equals(((ov2) obj).a);
    }

    @Override // defpackage.qv2
    public final xv2 getItem() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MenuItem(item=" + this.a + ")";
    }
}
