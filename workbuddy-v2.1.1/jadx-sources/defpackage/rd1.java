package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rd1 implements oy1 {
    public static final /* synthetic */ v91[] h;
    public final l a;
    public final uf2 b;
    public final ph1 c;
    public final qh1 d;
    public final rk2 e;
    public final qh1 f;
    public final boolean g;

    static {
        v02 v02Var = new v02(rd1.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0);
        bh2 bh2Var = ah2.a;
        h = new v91[]{bh2Var.f(v02Var), st2.c(rd1.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, bh2Var), st2.c(rd1.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0, bh2Var)};
    }

    public rd1(l lVar, uf2 uf2Var, boolean z) {
        lVar.getClass();
        uf2Var.getClass();
        this.a = lVar;
        this.b = uf2Var;
        v31 v31Var = (v31) lVar.i;
        sh1 sh1Var = v31Var.a;
        qd1 qd1Var = new qd1(this, 0);
        sh1Var.getClass();
        this.c = new ph1(sh1Var, qd1Var);
        qd1 qd1Var2 = new qd1(this, 1);
        sh1Var.getClass();
        this.d = new qh1(sh1Var, qd1Var2);
        v31Var.j.getClass();
        this.e = ks1.o(uf2Var);
        qd1 qd1Var3 = new qd1(this, 2);
        sh1Var.getClass();
        this.f = new qh1(sh1Var, qd1Var3);
        this.g = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final bv a(vf2 vf2Var) {
        ed1 h2;
        if (vf2Var instanceof mg2) {
            return jj1.p(((mg2) vf2Var).b, null);
        }
        if (vf2Var instanceof kg2) {
            Enum r6 = ((kg2) vf2Var).b;
            Class<?> cls = r6.getClass();
            if (!cls.isEnum()) {
                cls = cls.getEnclosingClass();
            }
            cls.getClass();
            return new sd0(tf2.a(cls), gp1.e(r6.name()));
        }
        boolean z = vf2Var instanceof xf2;
        l lVar = this.a;
        if (z) {
            xf2 xf2Var = (xf2) vf2Var;
            gp1 gp1Var = xf2Var.a;
            if (gp1Var == null) {
                gp1Var = i51.b;
            }
            gp1Var.getClass();
            ArrayList a = xf2Var.a();
            if (!pa3.S((ks2) pa3.N(this.d, h[1]))) {
                rn1 d = t40.d(this);
                d.getClass();
                eb3 u = jo0.u(gp1Var, d);
                if (u == null || (h2 = u.getType()) == null) {
                    h2 = ((v31) lVar.i).o.h().h(he0.c(ge0.K, new String[0]));
                }
                ArrayList arrayList = new ArrayList(ws.T(a));
                Iterator it = a.iterator();
                while (it.hasNext()) {
                    bv a2 = a((vf2) it.next());
                    if (a2 == null) {
                        a2 = new ct1(null);
                    }
                    arrayList.add(a2);
                }
                return new a83(arrayList, h2);
            }
        } else {
            if (vf2Var instanceof wf2) {
                return new u6((Object) new rd1(lVar, new uf2(((wf2) vf2Var).b), false));
            }
            if (vf2Var instanceof gg2) {
                Class cls2 = ((gg2) vf2Var).b;
                ed1 U = ((rz) lVar.l).U(cls2.isPrimitive() ? new qg2(cls2) : ((cls2 instanceof GenericArrayType) || cls2.isArray()) ? new yf2(cls2) : cls2 instanceof WildcardType ? new vg2((WildcardType) cls2) : new hg2(cls2), tx2.X(s73.i, false, null, 7));
                if (!pa3.S(U)) {
                    ed1 ed1Var = U;
                    int i = 0;
                    while (vc1.y(ed1Var)) {
                        ed1Var = ((m73) us.x0(ed1Var.d0())).b();
                        ed1Var.getClass();
                        i++;
                    }
                    cr c = ed1Var.h0().c();
                    if (c instanceof rn1) {
                        lq f = t40.f(c);
                        return f == null ? new a81(new x71(U)) : new a81(f, i);
                    }
                    if (c instanceof h73) {
                        xo0 g = zw2.a.g();
                        return new a81(new lq(g.b(), g.a.f()), 0);
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.l6
    public final xt2 d() {
        return this.e;
    }

    @Override // defpackage.l6
    public final xo0 e() {
        v91 v91Var = h[0];
        ph1 ph1Var = this.c;
        ph1Var.getClass();
        v91Var.getClass();
        return (xo0) ph1Var.invoke();
    }

    @Override // defpackage.l6
    public final Map f() {
        return (Map) pa3.N(this.f, h[2]);
    }

    @Override // defpackage.l6
    public final ed1 getType() {
        return (ks2) pa3.N(this.d, h[1]);
    }

    public final String toString() {
        return m40.c.x(this, null);
    }
}
