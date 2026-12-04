package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p52 extends p73 {
    public static final h41 c;
    public static final h41 d;
    public final qs2 b = new qs2(new jj1(26));

    static {
        s73 s73Var = s73.i;
        c = h41.a(tx2.X(s73Var, false, null, 5), i41.j, false, null, null, 61);
        d = h41.a(tx2.X(s73Var, false, null, 5), i41.i, false, null, null, 61);
    }

    @Override // defpackage.p73
    public final m73 d(ed1 ed1Var) {
        return new cx2(h(ed1Var, new h41(s73.i, false, false, null, 62)));
    }

    public final Pair g(ks2 ks2Var, rn1 rn1Var, h41 h41Var) {
        if (ks2Var.h0().getParameters().isEmpty()) {
            return new Pair(ks2Var, Boolean.FALSE);
        }
        if (vc1.y(ks2Var)) {
            m73 m73Var = (m73) ks2Var.d0().get(0);
            ib3 a = m73Var.a();
            ed1 b = m73Var.b();
            b.getClass();
            return new Pair(m83.c0(ks2Var.e0(), ks2Var.h0(), zk2.w(new cx2(h(b, h41Var), a)), ks2Var.k0()), Boolean.FALSE);
        }
        if (pa3.S(ks2Var)) {
            return new Pair(he0.c(ge0.u, ks2Var.h0().toString()), Boolean.FALSE);
        }
        sl1 L = rn1Var.L(this);
        L.getClass();
        f63 e0 = ks2Var.e0();
        k63 s = rn1Var.s();
        s.getClass();
        List<h73> parameters = rn1Var.s().getParameters();
        parameters.getClass();
        ArrayList arrayList = new ArrayList(ws.T(parameters));
        for (h73 h73Var : parameters) {
            h73Var.getClass();
            qs2 qs2Var = this.b;
            arrayList.add(jj1.m(h73Var, h41Var, qs2Var, qs2Var.j(h73Var, h41Var)));
        }
        return new Pair(m83.e0(e0, s, arrayList, ks2Var.k0(), L, new j(rn1Var, this, ks2Var, h41Var)), Boolean.TRUE);
    }

    public final ed1 h(ed1 ed1Var, h41 h41Var) {
        cr c2 = ed1Var.h0().c();
        if (c2 instanceof h73) {
            h41Var.getClass();
            return h(this.b.j((h73) c2, h41.a(h41Var, null, true, null, null, 59)), h41Var);
        }
        if (!(c2 instanceof rn1)) {
            ya.w("Unexpected declaration kind: ", c2);
            return null;
        }
        cr c3 = m83.h0(ed1Var).h0().c();
        if (c3 instanceof rn1) {
            Pair g = g(m83.O(ed1Var), (rn1) c2, c);
            ks2 ks2Var = (ks2) g.h;
            boolean booleanValue = ((Boolean) g.i).booleanValue();
            Pair g2 = g(m83.h0(ed1Var), (rn1) c3, d);
            ks2 ks2Var2 = (ks2) g2.h;
            return (booleanValue || ((Boolean) g2.i).booleanValue()) ? new u52(ks2Var, ks2Var2) : m83.r(ks2Var, ks2Var2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + c3 + "\" while for lower it's \"" + c2 + '\"').toString());
    }
}
