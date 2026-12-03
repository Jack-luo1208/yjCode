package defpackage;

import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class xd1 implements Function1 {
    public final /* synthetic */ int h;
    public final yd1 i;

    public /* synthetic */ xd1(yd1 yd1Var, int i) {
        this.h = i;
        this.i = yd1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        yd1 yd1Var = this.i;
        gp1 gp1Var = (gp1) obj;
        switch (i) {
            case 0:
                gp1Var.getClass();
                return yd1Var.N(gp1Var);
            default:
                gp1Var.getClass();
                return yd1Var.O(gp1Var);
        }
    }
}
