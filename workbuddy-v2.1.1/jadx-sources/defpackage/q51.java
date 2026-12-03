package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q51 implements x3, sx1 {
    public static final /* synthetic */ v91[] o;
    public final wn1 h;
    public final qh1 i;
    public final ks2 j;
    public final qh1 k;
    public final nh1 l;
    public final qh1 m;
    public final nh1 n;

    static {
        v02 v02Var = new v02(q51.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0);
        bh2 bh2Var = ah2.a;
        o = new v91[]{bh2Var.f(v02Var), st2.c(q51.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0, bh2Var), st2.c(q51.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0, bh2Var)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q51(wn1 wn1Var, sh1 sh1Var, y0 y0Var) {
        this.h = wn1Var;
        this.i = new qh1(sh1Var, y0Var);
        iq iqVar = new iq(new bd0(wn1Var, new xo0("java.io"), 1), gp1.e("Serializable"), pn1.l, nq.i, zk2.w(new ye1(sh1Var, new o51(this, 1))), sh1Var);
        iqVar.w0(rl1.b, dd0.h, null);
        this.j = iqVar.J();
        this.k = new qh1(sh1Var, new d1(this, sh1Var, 10, false));
        this.l = new nh1(sh1Var, new ConcurrentHashMap(3, 1.0f, 2), new tj0(25), 0);
        this.m = new qh1(sh1Var, new o51(this, 0 == true ? 1 : 0));
        this.n = sh1Var.b(new j(17, this));
    }

    @Override // defpackage.x3
    public final Collection a(rn1 rn1Var) {
        int i = t40.a;
        yo0 g = r40.g(rn1Var);
        g.getClass();
        LinkedHashSet linkedHashSet = t51.a;
        yo0 yo0Var = zw2.g;
        boolean equals = g.equals(yo0Var);
        boolean z = false;
        ks2 ks2Var = this.j;
        if (!equals) {
            HashMap hashMap = zw2.g0;
            if (hashMap.get(g) == null) {
                if (g.equals(yo0Var) || hashMap.get(g) != null) {
                    z = true;
                } else {
                    String str = g41.a;
                    lq g2 = g41.g(g);
                    if (g2 != null) {
                        try {
                            z = Serializable.class.isAssignableFrom(Class.forName(g2.a().a.a));
                        } catch (ClassNotFoundException unused) {
                        }
                    }
                }
                return z ? zk2.w(ks2Var) : zc0.h;
            }
        }
        return vs.P((ks2) pa3.N(this.k, o[1]), ks2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0129  */
    @Override // defpackage.x3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Collection b(defpackage.gp1 r14, defpackage.rn1 r15) {
        /*
            Method dump skipped, instructions count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q51.b(gp1, rn1):java.util.Collection");
    }

    @Override // defpackage.x3
    public final Collection c(rn1 rn1Var) {
        yo0 yo0Var;
        ls1 ls1Var = ls1.r;
        if (rn1Var.m() == nq.h) {
            f().getClass();
            ud1 e = e(rn1Var);
            if (e != null) {
                xo0 g = t40.g(e);
                hh0 hh0Var = hh0.f;
                hh0Var.getClass();
                String str = g41.a;
                lq f = g41.f(g);
                rn1 j = f != null ? hh0Var.j(f.a()) : null;
                if (j != null) {
                    r73 r73Var = new r73(f73.r(j, e));
                    List list = (List) e.x.q.invoke();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        bq bqVar = (bq) obj;
                        if (bqVar.getVisibility().a.j) {
                            Collection<bq> g2 = j.g();
                            g2.getClass();
                            if (!g2.isEmpty()) {
                                for (bq bqVar2 : g2) {
                                    bqVar2.getClass();
                                    if (lv1.j(bqVar2, bqVar.c(r73Var)) == 1) {
                                        break;
                                    }
                                }
                            }
                            if (bqVar.f0().size() == 1) {
                                List f0 = bqVar.f0();
                                f0.getClass();
                                cr c = ((eb3) us.x0(f0)).getType().h0().c();
                                if (c != null) {
                                    int i = t40.a;
                                    yo0Var = r40.g(c);
                                    yo0Var.getClass();
                                } else {
                                    yo0Var = null;
                                }
                                yo0 g3 = r40.g(rn1Var);
                                g3.getClass();
                                if (a21.h(yo0Var, g3)) {
                                }
                            }
                            if (!vc1.C(bqVar)) {
                                LinkedHashSet linkedHashSet = t51.f;
                                String l = m83.l(bqVar, 3);
                                String str2 = g41.a;
                                lq g4 = g41.g(t40.g(e).a);
                                if (!linkedHashSet.contains((g4 != null ? v51.e(g4) : f00.p(e, ls1Var)) + '.' + l)) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        bq bqVar3 = (bq) it.next();
                        bqVar3.getClass();
                        ns0 O0 = bqVar3.O0(r73.b);
                        O0.i = rn1Var;
                        O0.k(rn1Var.J());
                        O0.v = true;
                        O0.h = r73Var.a;
                        LinkedHashSet linkedHashSet2 = t51.g;
                        String l2 = m83.l(bqVar3, 3);
                        String str3 = g41.a;
                        lq g5 = g41.g(t40.g(e).a);
                        if (!linkedHashSet2.contains((g5 != null ? v51.e(g5) : f00.p(e, ls1Var)) + '.' + l2)) {
                            O0.C((w6) pa3.N(this.m, o[2]));
                        }
                        os0 L0 = O0.E.L0(O0);
                        L0.getClass();
                        arrayList2.add((bq) L0);
                    }
                    return arrayList2;
                }
            }
        }
        return zc0.h;
    }

    @Override // defpackage.x3
    public final Collection d(rn1 rn1Var) {
        Set d;
        rn1Var.getClass();
        f().getClass();
        ud1 e = e(rn1Var);
        return (e == null || (d = e.w0().d()) == null) ? dd0.h : d;
    }

    public final ud1 e(rn1 rn1Var) {
        xo0 a;
        if (rn1Var == null) {
            vc1.a(108);
            throw null;
        }
        if (!vc1.b(rn1Var, zw2.a) && vc1.I(rn1Var)) {
            int i = t40.a;
            yo0 g = r40.g(rn1Var);
            g.getClass();
            if (g.d()) {
                String str = g41.a;
                lq g2 = g41.g(g);
                if (g2 != null && (a = g2.a()) != null) {
                    rn1 w0 = ir0.w0(f().a, a);
                    if (w0 instanceof ud1) {
                        return (ud1) w0;
                    }
                }
            }
        }
        return null;
    }

    public final m51 f() {
        return (m51) pa3.N(this.i, o[0]);
    }

    @Override // defpackage.sx1
    public final boolean l0(rn1 rn1Var, t50 t50Var) {
        rn1Var.getClass();
        ud1 e = e(rn1Var);
        if (e == null || !t50Var.getAnnotations().b(tx1.a)) {
            return true;
        }
        f().getClass();
        String l = m83.l(t50Var, 3);
        yd1 w0 = e.w0();
        gp1 name = t50Var.getName();
        name.getClass();
        Collection b = w0.b(name, hs1.h);
        if (b.isEmpty()) {
            return false;
        }
        Iterator it = b.iterator();
        while (it.hasNext()) {
            if (m83.l((gs2) it.next(), 3).equals(l)) {
                return true;
            }
        }
        return false;
    }
}
