package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jz0 implements he2 {
    public final rn1 h;

    public jz0(rn1 rn1Var) {
        this.h = rn1Var;
    }

    public final boolean equals(Object obj) {
        jz0 jz0Var = obj instanceof jz0 ? (jz0) obj : null;
        return this.h.equals(jz0Var != null ? jz0Var.h : null);
    }

    @Override // defpackage.he2, defpackage.wa3
    public final ed1 getType() {
        ks2 J = this.h.J();
        J.getClass();
        return J;
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Class{");
        ks2 J = this.h.J();
        J.getClass();
        sb.append(J);
        sb.append('}');
        return sb.toString();
    }
}
