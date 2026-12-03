package defpackage;

import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k51 implements hq {
    public static final gp1 g;
    public static final lq h;
    public final wn1 a;
    public final Function1 b;
    public final qh1 c;
    public static final /* synthetic */ v91[] e = {ah2.a.f(new v02(k51.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};
    public static final h10 d = new h10(21);
    public static final xo0 f = ax2.l;

    static {
        yo0 yo0Var = zw2.c;
        g = yo0Var.f();
        xo0 g2 = yo0Var.g();
        h = new lq(g2.b(), g2.a.f());
    }

    public k51(sh1 sh1Var, wn1 wn1Var) {
        k6 k6Var = k6.H;
        this.a = wn1Var;
        this.b = k6Var;
        this.c = new qh1(sh1Var, new d1(this, sh1Var, 8, false));
    }

    @Override // defpackage.hq
    public final Collection a(xo0 xo0Var) {
        xo0Var.getClass();
        if (!xo0Var.equals(f)) {
            return dd0.h;
        }
        return f73.W((iq) pa3.N(this.c, e[0]));
    }

    @Override // defpackage.hq
    public final rn1 b(lq lqVar) {
        lqVar.getClass();
        if (!lqVar.equals(h)) {
            return null;
        }
        return (iq) pa3.N(this.c, e[0]);
    }

    @Override // defpackage.hq
    public final boolean c(xo0 xo0Var, gp1 gp1Var) {
        xo0Var.getClass();
        gp1Var.getClass();
        return gp1Var.equals(g) && xo0Var.equals(f);
    }
}
