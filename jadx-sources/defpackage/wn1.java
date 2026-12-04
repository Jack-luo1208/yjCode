package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wn1 extends l00 implements vn1 {
    public final sh1 j;
    public final vc1 k;
    public final Map l;
    public final gw1 m;
    public vn0 n;
    public cw1 o;
    public final boolean p;
    public final nh1 q;
    public final qz2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn1(gp1 gp1Var, sh1 sh1Var, vc1 vc1Var, int i) {
        super(js1.j, gp1Var);
        gp1Var.getClass();
        this.j = sh1Var;
        this.k = vc1Var;
        if (!gp1Var.i) {
            w82.o("Module name must be special: ", gp1Var);
            throw null;
        }
        this.l = ad0.h;
        gw1.a.getClass();
        gw1 gw1Var = (gw1) U(ms1.s);
        this.m = gw1Var == null ? fw1.b : gw1Var;
        this.p = true;
        this.q = sh1Var.b(new j(22, this));
        this.r = new qz2(new l51(this, 1));
    }

    @Override // defpackage.vn1
    public final boolean H(vn1 vn1Var) {
        vn1Var.getClass();
        if (this == vn1Var) {
            return true;
        }
        this.n.getClass();
        if (us.d0(dd0.h, vn1Var)) {
            return true;
        }
        N();
        return vn1Var.N().contains(this);
    }

    public final void H0() {
        if (this.p) {
            return;
        }
        if (U(a21.b) != null) {
            ya.a();
        } else {
            throw new i21("Accessing invalid module descriptor " + this);
        }
    }

    @Override // defpackage.vn1
    public final List N() {
        if (this.n != null) {
            return zc0.h;
        }
        String str = getName().h;
        str.getClass();
        ka1.c(str, " were not set", "Dependencies of module ");
        return null;
    }

    @Override // defpackage.vn1
    public final re1 Q(xo0 xo0Var) {
        xo0Var.getClass();
        H0();
        return (re1) this.q.invoke(xo0Var);
    }

    @Override // defpackage.vn1
    public final Object U(kc0 kc0Var) {
        kc0Var.getClass();
        Object obj = this.l.get(kc0Var);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.vn1
    public final Collection f(xo0 xo0Var, Function1 function1) {
        xo0Var.getClass();
        H0();
        H0();
        return ((gu) this.r.getValue()).f(xo0Var, function1);
    }

    @Override // defpackage.vn1
    public final vc1 h() {
        return this.k;
    }

    @Override // defpackage.k00
    public final k00 i() {
        return null;
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        switch (tw2Var.h) {
            case 20:
                return null;
            default:
                StringBuilder sb = (StringBuilder) obj;
                sb.getClass();
                ((m40) tw2Var.i).P(this, sb, true);
                return Unit.INSTANCE;
        }
    }

    @Override // defpackage.l00
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(l00.G0(this));
        if (!this.p) {
            sb.append(" !isValid");
        }
        sb.append(" packageFragmentProvider: ");
        cw1 cw1Var = this.o;
        sb.append(cw1Var != null ? cw1Var.getClass().getSimpleName() : null);
        return sb.toString();
    }
}
