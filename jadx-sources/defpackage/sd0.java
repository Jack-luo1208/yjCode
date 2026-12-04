package defpackage;

import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sd0 extends bv {
    public final lq b;
    public final gp1 c;

    public sd0(lq lqVar, gp1 gp1Var) {
        super(new Pair(lqVar, gp1Var));
        this.b = lqVar;
        this.c = gp1Var;
    }

    @Override // defpackage.bv
    public final ed1 a(vn1 vn1Var) {
        ks2 J;
        vn1Var.getClass();
        lq lqVar = this.b;
        rn1 A = tx2.A(vn1Var, lqVar);
        if (A != null) {
            int i = r40.a;
            if (!r40.m(A, nq.j)) {
                A = null;
            }
            if (A != null && (J = A.J()) != null) {
                return J;
            }
        }
        return he0.c(ge0.H, lqVar.toString(), this.c.h);
    }

    @Override // defpackage.bv
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.f());
        sb.append('.');
        sb.append(this.c);
        return sb.toString();
    }
}
