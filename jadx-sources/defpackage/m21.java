package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m21 implements ap {
    public static final m21 b = new m21(0);
    public static final m21 c = new m21(1);
    public final /* synthetic */ int a;

    public /* synthetic */ m21(int i) {
        this.a = i;
    }

    @Override // defpackage.ap
    public final String b() {
        switch (this.a) {
            case 0:
                return "second parameter must be of type KProperty<*> or its supertype";
            default:
                return "should not have varargs or parameters with default values";
        }
    }

    @Override // defpackage.ap
    public final boolean c(r31 r31Var) {
        ks2 b0;
        switch (this.a) {
            case 0:
                eb3 eb3Var = (eb3) r31Var.f0().get(1);
                js1 js1Var = fh2.d;
                eb3Var.getClass();
                int i = t40.a;
                vn1 d = r40.d(eb3Var);
                d.getClass();
                js1Var.getClass();
                rn1 A = tx2.A(d, zw2.R);
                if (A == null) {
                    b0 = null;
                } else {
                    f63.i.getClass();
                    f63 f63Var = f63.j;
                    List parameters = A.s().getParameters();
                    parameters.getClass();
                    Object x0 = us.x0(parameters);
                    x0.getClass();
                    b0 = m83.b0(f63Var, A, zk2.w(new cx2((h73) x0)));
                }
                if (b0 == null) {
                    return false;
                }
                ed1 type = eb3Var.getType();
                type.getClass();
                return gd1.a.b(b0, u73.g(type, false));
            default:
                List<eb3> f0 = r31Var.f0();
                f0.getClass();
                if (!f0.isEmpty()) {
                    for (eb3 eb3Var2 : f0) {
                        eb3Var2.getClass();
                        if (t40.a(eb3Var2) || eb3Var2.q != null) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // defpackage.ap
    public final String d(r31 r31Var) {
        switch (this.a) {
        }
        return ij.y(this, r31Var);
    }
}
