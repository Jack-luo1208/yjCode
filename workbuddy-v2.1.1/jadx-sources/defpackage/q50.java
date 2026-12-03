package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class q50 extends tl1 {
    public static final /* synthetic */ v91[] f;
    public final ib b;
    public final p50 c;
    public final qh1 d;
    public final ph1 e;

    static {
        v02 v02Var = new v02(q50.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0);
        bh2 bh2Var = ah2.a;
        f = new v91[]{bh2Var.f(v02Var), st2.c(q50.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0, bh2Var)};
    }

    public q50(ib ibVar, List list, List list2, List list3, jr0 jr0Var) {
        ibVar.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.b = ibVar;
        w40 w40Var = (w40) ibVar.a;
        w40Var.c.getClass();
        this.c = new p50(this, list, list2, list3);
        sh1 sh1Var = w40Var.a;
        m50 m50Var = new m50(jr0Var, 0);
        sh1Var.getClass();
        this.d = new qh1(sh1Var, m50Var);
        y0 y0Var = new y0(9, this);
        sh1Var.getClass();
        this.e = new ph1(sh1Var, y0Var);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        if (q(gp1Var)) {
            w40 w40Var = (w40) this.b.a;
            lq l = l(gp1Var);
            kq kqVar = w40Var.t;
            Set set = kq.c;
            return kqVar.a(l, null);
        }
        p50 p50Var = this.c;
        if (!p50Var.c.keySet().contains(gp1Var)) {
            return null;
        }
        p50Var.getClass();
        return (u50) p50Var.f.invoke(gp1Var);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public Collection b(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        p50 p50Var = this.c;
        p50Var.getClass();
        return !((Set) pa3.N(p50Var.g, p50.j[0])).contains(gp1Var) ? zc0.h : (Collection) p50Var.d.invoke(gp1Var);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public Collection c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        p50 p50Var = this.c;
        p50Var.getClass();
        return !((Set) pa3.N(p50Var.h, p50.j[1])).contains(gp1Var) ? zc0.h : (Collection) p50Var.e.invoke(gp1Var);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set d() {
        return (Set) pa3.N(this.c.g, p50.j[0]);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set e() {
        return (Set) pa3.N(this.c.h, p50.j[1]);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set g() {
        v91 v91Var = f[1];
        ph1 ph1Var = this.e;
        ph1Var.getClass();
        v91Var.getClass();
        return (Set) ph1Var.invoke();
    }

    public abstract void h(ArrayList arrayList, Function1 function1);

    public final List i(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        ArrayList arrayList = new ArrayList(0);
        if (j40Var.a(j40.f)) {
            h(arrayList, function1);
        }
        p50 p50Var = this.c;
        p50Var.getClass();
        qh1 qh1Var = p50Var.g;
        qh1 qh1Var2 = p50Var.h;
        boolean a = j40Var.a(j40.j);
        zc0 zc0Var = zc0.h;
        hl1 hl1Var = hl1.i;
        if (a) {
            Set<gp1> set = (Set) pa3.N(qh1Var2, p50.j[1]);
            ArrayList arrayList2 = new ArrayList();
            for (gp1 gp1Var : set) {
                if (((Boolean) function1.invoke(gp1Var)).booleanValue()) {
                    gp1Var.getClass();
                    arrayList2.addAll(!((Set) pa3.N(qh1Var2, p50.j[1])).contains(gp1Var) ? zc0Var : (Collection) p50Var.e.invoke(gp1Var));
                }
            }
            zs.U(arrayList2, hl1Var);
            arrayList.addAll(arrayList2);
        }
        if (j40Var.a(j40.i)) {
            Set<gp1> set2 = (Set) pa3.N(qh1Var, p50.j[0]);
            ArrayList arrayList3 = new ArrayList();
            for (gp1 gp1Var2 : set2) {
                if (((Boolean) function1.invoke(gp1Var2)).booleanValue()) {
                    gp1Var2.getClass();
                    arrayList3.addAll(!((Set) pa3.N(qh1Var, p50.j[0])).contains(gp1Var2) ? zc0Var : (Collection) p50Var.d.invoke(gp1Var2));
                }
            }
            zs.U(arrayList3, hl1Var);
            arrayList.addAll(arrayList3);
        }
        if (j40Var.a(j40.l)) {
            for (gp1 gp1Var3 : m()) {
                if (((Boolean) function1.invoke(gp1Var3)).booleanValue()) {
                    w40 w40Var = (w40) this.b.a;
                    lq l = l(gp1Var3);
                    kq kqVar = w40Var.t;
                    Set set3 = kq.c;
                    rn1 a2 = kqVar.a(l, null);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
            }
        }
        if (j40Var.a(j40.g)) {
            for (gp1 gp1Var4 : p50Var.c.keySet()) {
                if (((Boolean) function1.invoke(gp1Var4)).booleanValue()) {
                    p50Var.getClass();
                    gp1Var4.getClass();
                    u50 u50Var = (u50) p50Var.f.invoke(gp1Var4);
                    if (u50Var != null) {
                        arrayList.add(u50Var);
                    }
                }
            }
        }
        return wa2.h(arrayList);
    }

    public void j(gp1 gp1Var, ArrayList arrayList) {
        gp1Var.getClass();
    }

    public void k(gp1 gp1Var, ArrayList arrayList) {
        gp1Var.getClass();
    }

    public abstract lq l(gp1 gp1Var);

    public final Set m() {
        return (Set) pa3.N(this.d, f[0]);
    }

    public abstract Set n();

    public abstract Set o();

    public abstract Set p();

    public boolean q(gp1 gp1Var) {
        gp1Var.getClass();
        return m().contains(gp1Var);
    }

    public boolean r(t50 t50Var) {
        return true;
    }
}
