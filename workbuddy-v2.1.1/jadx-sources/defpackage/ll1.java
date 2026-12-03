package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class ll1 implements jr0 {
    public final nl1 h;
    public final boolean i;
    public final g22 j;

    public ll1(nl1 nl1Var, boolean z, g22 g22Var) {
        this.h = nl1Var;
        this.i = z;
        this.j = g22Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        List list;
        nl1 nl1Var = this.h;
        ib ibVar = nl1Var.a;
        h32 a = nl1Var.a((k00) ibVar.c);
        if (a != null) {
            w40 w40Var = (w40) ibVar.a;
            boolean z = this.i;
            g22 g22Var = this.j;
            list = z ? us.G0(w40Var.e.e(a, g22Var)) : us.G0(w40Var.e.d(a, g22Var));
        } else {
            list = null;
        }
        return list == null ? zc0.h : list;
    }
}
