package defpackage;

import java.util.List;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u50 extends n00 implements l50, dr {
    public final sh1 l;
    public final u40 m;
    public List n;
    public final z0 o;
    public final s22 p;
    public final hp1 q;
    public final vn0 r;
    public final zb3 s;
    public final i50 t;
    public ks2 u;
    public ks2 v;
    public List w;
    public ks2 x;

    static {
        ah2.a.f(new v02(u50.class, "constructors", "getConstructors()Ljava/util/Collection;", 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u50(sh1 sh1Var, k00 k00Var, w6 w6Var, gp1 gp1Var, u40 u40Var, s22 s22Var, hp1 hp1Var, vn0 vn0Var, zb3 zb3Var, i50 i50Var) {
        super(k00Var, w6Var, gp1Var, xt2.f);
        sh1Var.getClass();
        k00Var.getClass();
        u40Var.getClass();
        s22Var.getClass();
        hp1Var.getClass();
        vn0Var.getClass();
        zb3Var.getClass();
        sh1Var.getClass();
        k00Var.getClass();
        u40Var.getClass();
        this.l = sh1Var;
        this.m = u40Var;
        sh1Var.a(new y0(0, this));
        this.o = new z0(this);
        this.p = s22Var;
        this.q = hp1Var;
        this.r = vn0Var;
        this.s = zb3Var;
        this.t = i50Var;
    }

    @Override // defpackage.l50
    public final j0 C() {
        return this.p;
    }

    @Override // defpackage.n00
    /* renamed from: H0 */
    public final m00 a() {
        return this;
    }

    public final rn1 I0() {
        if (pa3.S(J0())) {
            return null;
        }
        cr c = J0().h0().c();
        if (c instanceof rn1) {
            return (rn1) c;
        }
        return null;
    }

    @Override // defpackage.cr
    public final ks2 J() {
        ks2 ks2Var = this.x;
        if (ks2Var != null) {
            return ks2Var;
        }
        a21.Z("defaultTypeImpl");
        throw null;
    }

    public final ks2 J0() {
        ks2 ks2Var = this.v;
        if (ks2Var != null) {
            return ks2Var;
        }
        a21.Z("expandedType");
        throw null;
    }

    public final ks2 K0() {
        ks2 ks2Var = this.u;
        if (ks2Var != null) {
            return ks2Var;
        }
        a21.Z("underlyingType");
        throw null;
    }

    public final void L0(List list, ks2 ks2Var, ks2 ks2Var2) {
        sl1 sl1Var;
        ks2 e0;
        ks2Var.getClass();
        ks2Var2.getClass();
        this.n = list;
        this.u = ks2Var;
        this.v = ks2Var2;
        this.w = tx2.r(this);
        rn1 I0 = I0();
        if (I0 == null || (sl1Var = I0.m0()) == null) {
            sl1Var = rl1.b;
        }
        sl1 sl1Var2 = sl1Var;
        y63 y63Var = new y63(this, 8);
        ee0 ee0Var = u73.a;
        if (he0.f(this)) {
            e0 = he0.c(ge0.r, toString());
        } else {
            k63 s = s();
            if (s == null) {
                u73.a(12);
                throw null;
            }
            List d = u73.d(((z0) s).getParameters());
            f63.i.getClass();
            e0 = m83.e0(f63.j, s, d, false, sl1Var2, y63Var);
        }
        this.x = e0;
    }

    @Override // defpackage.il1
    public final boolean O() {
        return false;
    }

    @Override // defpackage.dr
    public final boolean P() {
        return u73.c(K0(), new j(4, this), null);
    }

    @Override // defpackage.l50
    public final vn0 X() {
        return this.r;
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    public final cr a() {
        return this;
    }

    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    public final k00 a() {
        return this;
    }

    @Override // defpackage.il1
    public final boolean b0() {
        return false;
    }

    @Override // defpackage.ly2
    public final m00 c(r73 r73Var) {
        r73Var.getClass();
        if (r73Var.a.e()) {
            return this;
        }
        k00 i = i();
        i.getClass();
        w6 annotations = getAnnotations();
        annotations.getClass();
        gp1 name = getName();
        name.getClass();
        u50 u50Var = new u50(this.l, i, annotations, name, this.m, this.p, this.q, this.r, this.s, this.t);
        List g0 = g0();
        ks2 K0 = K0();
        ib3 ib3Var = ib3.j;
        u50Var.L0(g0, m83.d(r73Var.f(K0, ib3Var)), m83.d(r73Var.f(J0(), ib3Var)));
        return u50Var;
    }

    @Override // defpackage.dr
    public final List g0() {
        List list = this.n;
        if (list != null) {
            return list;
        }
        a21.Z("declaredTypeParametersImpl");
        throw null;
    }

    @Override // defpackage.il1
    public final u40 getVisibility() {
        return this.m;
    }

    @Override // defpackage.l50
    public final hp1 i0() {
        return this.q;
    }

    @Override // defpackage.il1
    public final boolean isExternal() {
        return false;
    }

    @Override // defpackage.l50
    public final i50 n() {
        return this.t;
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        switch (tw2Var.h) {
            case 20:
                return null;
            default:
                StringBuilder sb = (StringBuilder) obj;
                sb.getClass();
                m40 m40Var = (m40) tw2Var.i;
                m40Var.getClass();
                m40Var.y(sb, this, null);
                u40 u40Var = this.m;
                u40Var.getClass();
                m40Var.f0(u40Var, sb);
                m40Var.K(this, sb);
                sb.append(m40Var.I("typealias"));
                sb.append(" ");
                m40Var.P(this, sb, true);
                m40Var.b0(sb, g0(), false);
                m40Var.A(this, sb);
                sb.append(" = ");
                sb.append(m40Var.W(K0()));
                return Unit.INSTANCE;
        }
    }

    @Override // defpackage.cr
    public final k63 s() {
        return this.o;
    }

    @Override // defpackage.l00
    public final String toString() {
        return "typealias " + getName().b();
    }
}
