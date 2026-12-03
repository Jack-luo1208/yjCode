package defpackage;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class od0 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ pd0 i;

    public /* synthetic */ od0(pd0 pd0Var, int i) {
        this.h = i;
        this.i = pd0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        hs1 hs1Var = hs1.m;
        pd0 pd0Var = this.i;
        switch (i) {
            case 0:
                gp1 gp1Var = (gp1) obj;
                if (gp1Var != null) {
                    return pd0Var.j(gp1Var, pd0Var.i().b(gp1Var, hs1Var));
                }
                pd0.h(8);
                throw null;
            default:
                gp1 gp1Var2 = (gp1) obj;
                if (gp1Var2 != null) {
                    return pd0Var.j(gp1Var2, pd0Var.i().c(gp1Var2, hs1Var));
                }
                pd0.h(4);
                throw null;
        }
    }
}
