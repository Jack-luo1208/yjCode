package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q3 implements za, y7 {
    public final ib h;
    public final AtomicInteger i = new AtomicInteger();
    public final m9 j = new m9(7);

    /* JADX WARN: Multi-variable type inference failed */
    public q3(xa xaVar) {
        this.h = new ib(xaVar);
        o3 o3Var = new o3(0, 0 == true ? 1 : 0, this);
        boolean z = 3 & 1;
        xc0 xc0Var = xc0.h;
        xc0 xc0Var2 = z != 0 ? xc0Var : null;
        hy hyVar = (3 & 2) != 0 ? hy.h : null;
        vx v = a21.v(xc0Var, xc0Var2, true);
        l20 l20Var = k80.a;
        if (v != l20Var && v.get(is1.l) == null) {
            v = v.plus(l20Var);
        }
        r te1Var = hyVar == hy.i ? new te1(v, o3Var) : new vw2(v, true);
        te1Var.U(hyVar, te1Var, o3Var);
    }

    @Override // defpackage.za
    public final Object a(oc0 oc0Var, ya yaVar, mj0 mj0Var) {
        sn snVar = new sn(1, a21.G(mj0Var));
        snVar.u();
        p3 p3Var = new p3(snVar, this, this, oc0Var, yaVar);
        this.j.s(p3Var);
        snVar.w(new w0(this, 3, p3Var));
        return snVar.s();
    }

    @Override // defpackage.y7
    public final void h(yt1 yt1Var) {
        m9 m9Var = this.j;
        m9Var.getClass();
        ((CopyOnWriteArrayList) m9Var.i).remove(yt1Var);
    }
}
