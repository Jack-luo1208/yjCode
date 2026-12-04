package defpackage;

import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class t40 {
    public static final /* synthetic */ int a = 0;

    static {
        gp1.e("value");
    }

    public static final boolean a(eb3 eb3Var) {
        Boolean F = f73.F(zk2.w(eb3Var), ms1.k, s40.h);
        F.getClass();
        return F.booleanValue();
    }

    public static om b(om omVar, Function1 function1) {
        omVar.getClass();
        return (om) f73.t(zk2.w(omVar), new h10(17), new nz(new qf2(), function1));
    }

    public static final xo0 c(m00 m00Var) {
        m00Var.getClass();
        yo0 g = r40.g(m00Var);
        g.getClass();
        if (!g.d()) {
            g = null;
        }
        if (g != null) {
            return g.g();
        }
        return null;
    }

    public static final rn1 d(l6 l6Var) {
        l6Var.getClass();
        cr c = l6Var.getType().h0().c();
        if (c instanceof rn1) {
            return (rn1) c;
        }
        return null;
    }

    public static final vc1 e(k00 k00Var) {
        k00Var.getClass();
        vn1 d = r40.d(k00Var);
        d.getClass();
        return d.h();
    }

    public static final lq f(cr crVar) {
        k00 i;
        lq f;
        if (crVar == null || (i = crVar.i()) == null) {
            return null;
        }
        if (i instanceof zv1) {
            xo0 xo0Var = ((aw1) ((zv1) i)).l;
            gp1 name = crVar.getName();
            name.getClass();
            return new lq(xo0Var, name);
        }
        if (!(i instanceof dr) || (f = f((cr) i)) == null) {
            return null;
        }
        gp1 name2 = crVar.getName();
        name2.getClass();
        return f.d(name2);
    }

    public static final xo0 g(k00 k00Var) {
        k00Var.getClass();
        xo0 h = r40.h(k00Var);
        return h != null ? h : r40.g(k00Var.i()).a(k00Var.getName()).g();
    }

    public static final void h(vn1 vn1Var) {
        vn1Var.getClass();
        if (vn1Var.U(wu1.c) == null) {
            return;
        }
        ya.a();
    }

    public static final om i(om omVar) {
        omVar.getClass();
        if (!(omVar instanceof l02)) {
            return omVar;
        }
        r02 I0 = ((l02) omVar).I0();
        I0.getClass();
        return I0;
    }

    public static final qk0 j(om omVar) {
        omVar.getClass();
        zp2 a0 = mc.a0(new om[]{omVar});
        Collection j = omVar.j();
        j.getClass();
        return bq2.R(mc.a0(new zp2[]{a0, new qk0(new pc(1, j), new y63(14), fq2.h)}));
    }
}
