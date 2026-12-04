package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c01 extends va3 {
    public final gp1 a;
    public final qj2 b;

    public c01(gp1 gp1Var, qj2 qj2Var) {
        qj2Var.getClass();
        this.a = gp1Var;
        this.b = qj2Var;
    }

    @Override // defpackage.va3
    public final boolean a(gp1 gp1Var) {
        return this.a.equals(gp1Var);
    }

    public final String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.a + ", underlyingType=" + this.b + ')';
    }
}
