package defpackage;

import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class he1 implements jr0 {
    public final /* synthetic */ int h;
    public final ke1 i;

    public /* synthetic */ he1(ke1 ke1Var, int i) {
        this.h = i;
        this.i = ke1Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        ke1 ke1Var = this.i;
        switch (i) {
            case 0:
                j40 j40Var = j40.m;
                sl1.a.getClass();
                cb1 cb1Var = cb1.o;
                j40Var.getClass();
                List list = j40Var.a;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean a = j40Var.a(j40.l);
                hs1 hs1Var = hs1.k;
                if (a) {
                    for (gp1 gp1Var : ke1Var.h(j40Var, cb1Var)) {
                        cb1Var.invoke(gp1Var);
                        cr a2 = ke1Var.a(gp1Var, hs1Var);
                        if (a2 != null) {
                            linkedHashSet.add(a2);
                        }
                    }
                }
                if (j40Var.a(j40.i) && !list.contains(f40.a)) {
                    for (gp1 gp1Var2 : ke1Var.i(j40Var, cb1Var)) {
                        cb1Var.invoke(gp1Var2);
                        linkedHashSet.addAll(ke1Var.b(gp1Var2, hs1Var));
                    }
                }
                if (j40Var.a(j40.j) && !list.contains(f40.a)) {
                    for (gp1 gp1Var3 : ke1Var.o(j40Var)) {
                        cb1Var.invoke(gp1Var3);
                        linkedHashSet.addAll(ke1Var.c(gp1Var3, hs1Var));
                    }
                }
                return us.G0(linkedHashSet);
            case 1:
                return ke1Var.k();
            case 2:
                return ke1Var.i(j40.p, null);
            case 3:
                return ke1Var.o(j40.q);
            default:
                return ke1Var.h(j40.o, null);
        }
    }
}
