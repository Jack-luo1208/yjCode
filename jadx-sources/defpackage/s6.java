package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class s6 implements Function1 {
    public final /* synthetic */ int h;
    public final vc1 i;

    public /* synthetic */ s6(vc1 vc1Var, int i) {
        this.h = i;
        this.i = vc1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        vc1 vc1Var = this.i;
        switch (i) {
            case 0:
                vn1 vn1Var = (vn1) obj;
                vn1Var.getClass();
                return vn1Var.h().h(vc1Var.u());
            default:
                gp1 gp1Var = (gp1) obj;
                wn1 l = vc1Var.l();
                xo0 xo0Var = ax2.l;
                se1 se1Var = l.Q(xo0Var).n;
                if (se1Var == null) {
                    vc1.a(11);
                    throw null;
                }
                cr a = se1Var.a(gp1Var, hs1.h);
                if (a == null) {
                    ka1.c(xo0Var.a(gp1Var), " is not found", "Built-in class ");
                    return null;
                }
                if (a instanceof rn1) {
                    return (rn1) a;
                }
                throw new AssertionError("Must be a class descriptor " + gp1Var + ", but was " + a);
        }
    }
}
