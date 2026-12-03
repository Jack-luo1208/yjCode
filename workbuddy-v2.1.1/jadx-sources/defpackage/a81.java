package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a81 extends bv {
    public a81(lq lqVar, int i) {
        super(new y71(new oq(lqVar, i)));
    }

    @Override // defpackage.bv
    public final ed1 a(vn1 vn1Var) {
        ed1 ed1Var;
        vn1Var.getClass();
        f63.i.getClass();
        f63 f63Var = f63.j;
        vc1 h = vn1Var.h();
        h.getClass();
        rn1 j = h.j(zw2.Q.g());
        Object obj = this.a;
        z71 z71Var = (z71) obj;
        if (z71Var instanceof x71) {
            ed1Var = ((x71) obj).a;
        } else {
            if (!(z71Var instanceof y71)) {
                ka1.a();
                return null;
            }
            oq oqVar = ((y71) obj).a;
            lq lqVar = oqVar.a;
            int i = oqVar.b;
            rn1 A = tx2.A(vn1Var, lqVar);
            if (A == null) {
                ed1Var = he0.c(ge0.k, lqVar.toString(), String.valueOf(i));
            } else {
                ks2 J = A.J();
                J.getClass();
                ea3 P = ij.P(J);
                for (int i2 = 0; i2 < i; i2++) {
                    P = vn1Var.h().h(P);
                }
                ed1Var = P;
            }
        }
        return m83.b0(f63Var, j, zk2.w(new cx2(ed1Var)));
    }
}
