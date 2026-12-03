package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class us1 implements Function1 {
    public final /* synthetic */ int h;
    public final l i;

    public /* synthetic */ us1(l lVar, int i) {
        this.h = i;
        this.i = lVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        l lVar = this.i;
        switch (i) {
            case 0:
                xo0 xo0Var = (xo0) obj;
                xo0Var.getClass();
                return new bd0((vn1) lVar.j, xo0Var, 0);
            default:
                vs1 vs1Var = (vs1) obj;
                vs1Var.getClass();
                lq lqVar = vs1Var.a;
                List list = vs1Var.b;
                if (lqVar.c) {
                    w82.s("Unresolved local class: ", lqVar);
                    return null;
                }
                lq e = lqVar.e();
                qq r = e != null ? lVar.r(e, us.e0(1, list)) : (qq) ((nh1) lVar.k).invoke(lqVar.a);
                boolean g = lqVar.g();
                sh1 sh1Var = (sh1) lVar.i;
                gp1 f = lqVar.f();
                Integer num = (Integer) us.k0(list);
                return new ws1(sh1Var, r, f, g, num != null ? num.intValue() : 0);
        }
    }
}
