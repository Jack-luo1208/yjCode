package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;

/* loaded from: classes.dex */
public final class qd1 implements jr0 {
    public final /* synthetic */ int h;
    public final rd1 i;

    public /* synthetic */ qd1(rd1 rd1Var, int i) {
        this.h = i;
        this.i = rd1Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        rd1 rd1Var = this.i;
        switch (i) {
            case 0:
                return tf2.a(pa3.F(pa3.A(rd1Var.b.a))).a();
            case 1:
                xo0 e = rd1Var.e();
                uf2 uf2Var = rd1Var.b;
                l lVar = rd1Var.a;
                if (e == null) {
                    return he0.c(ge0.L, uf2Var.toString());
                }
                v31 v31Var = (v31) lVar.i;
                vn1 vn1Var = v31Var.o;
                vc1 h = vn1Var.h();
                h.getClass();
                String str = g41.a;
                lq f = g41.f(e);
                rn1 j = f != null ? h.j(f.a()) : null;
                if (j == null) {
                    eg2 eg2Var = new eg2(pa3.F(pa3.A(uf2Var.a)));
                    uz1 uz1Var = v31Var.k;
                    uz1Var.getClass();
                    oc0 oc0Var = (oc0) uz1Var.i;
                    if (oc0Var == null) {
                        a21.Z("resolver");
                        throw null;
                    }
                    j = oc0Var.J(eg2Var);
                    if (j == null) {
                        j = tx2.C(vn1Var, new lq(e.b(), e.a.f()), v31Var.d.c().l);
                    }
                }
                return j.J();
            default:
                ArrayList b = rd1Var.b.b();
                ArrayList arrayList = new ArrayList();
                Iterator it = b.iterator();
                while (it.hasNext()) {
                    vf2 vf2Var = (vf2) it.next();
                    gp1 gp1Var = vf2Var.a;
                    if (gp1Var == null) {
                        gp1Var = i51.b;
                    }
                    bv a = rd1Var.a(vf2Var);
                    Pair pair = a != null ? new Pair(gp1Var, a) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return tj1.s0(arrayList);
        }
    }
}
