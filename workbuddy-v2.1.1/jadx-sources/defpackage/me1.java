package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class me1 extends ne1 {
    public static final /* synthetic */ int p = 0;
    public final eg2 n;
    public final ud1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me1(l lVar, eg2 eg2Var, ud1 ud1Var) {
        super(lVar, null);
        eg2Var.getClass();
        this.n = eg2Var;
        this.o = ud1Var;
    }

    public static r02 v(r02 r02Var) {
        if (r02Var.B() != 2) {
            return r02Var;
        }
        Collection<r02> j = r02Var.j();
        j.getClass();
        ArrayList arrayList = new ArrayList(ws.T(j));
        for (r02 r02Var2 : j) {
            r02Var2.getClass();
            arrayList.add(v(r02Var2));
        }
        return (r02) us.x0(us.G0(us.J0(arrayList)));
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        return null;
    }

    @Override // defpackage.ke1
    public final Set h(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        return dd0.h;
    }

    @Override // defpackage.ke1
    public final Set i(j40 j40Var, cb1 cb1Var) {
        j40Var.getClass();
        Set J0 = us.J0(((q00) this.e.invoke()).b());
        ud1 ud1Var = this.o;
        me1 q = zk2.q(ud1Var);
        Set d = q != null ? q.d() : null;
        if (d == null) {
            d = dd0.h;
        }
        J0.addAll(d);
        if (this.n.a.isEnum()) {
            J0.addAll(vs.P(ax2.c, ax2.a));
        }
        l lVar = this.b;
        ((jj1) ((v31) lVar.i).x).getClass();
        ud1Var.getClass();
        lVar.getClass();
        J0.addAll(new ArrayList());
        return J0;
    }

    @Override // defpackage.ke1
    public final void j(gp1 gp1Var, ArrayList arrayList) {
        gp1Var.getClass();
        l lVar = this.b;
        ((jj1) ((v31) lVar.i).x).getClass();
        this.o.getClass();
        gp1Var.getClass();
        lVar.getClass();
    }

    @Override // defpackage.ke1
    public final q00 k() {
        return new eq(this.n, cb1.l);
    }

    @Override // defpackage.ke1
    public final void m(LinkedHashSet linkedHashSet, gp1 gp1Var) {
        gp1Var.getClass();
        ud1 ud1Var = this.o;
        me1 q = zk2.q(ud1Var);
        Collection K0 = q == null ? dd0.h : us.K0(q.b(gp1Var, hs1.l));
        v31 v31Var = (v31) this.b.i;
        linkedHashSet.addAll(jo0.V(v31Var.f, this.o, gp1Var, ((fs1) v31Var.u).d, linkedHashSet, K0));
        if (this.n.a.isEnum()) {
            if (gp1Var.equals(ax2.c)) {
                linkedHashSet.add(n20.r(ud1Var));
            } else if (gp1Var.equals(ax2.a)) {
                linkedHashSet.add(n20.s(ud1Var));
            }
        }
    }

    @Override // defpackage.ne1, defpackage.ke1
    public final void n(gp1 gp1Var, ArrayList arrayList) {
        gp1 gp1Var2;
        ArrayList arrayList2;
        t02 q;
        gp1Var.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        j jVar = new j(20, gp1Var);
        ud1 ud1Var = this.o;
        f73.t(zk2.w(ud1Var), ms1.q, new le1(ud1Var, linkedHashSet, jVar));
        boolean isEmpty = arrayList.isEmpty();
        l lVar = this.b;
        if (isEmpty) {
            gp1Var2 = gp1Var;
            arrayList2 = arrayList;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                r02 v = v((r02) obj);
                Object obj2 = linkedHashMap.get(v);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap.put(v, obj2);
                }
                ((List) obj2).add(obj);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                v31 v31Var = (v31) lVar.i;
                at.W(arrayList3, jo0.V(v31Var.f, this.o, gp1Var2, ((fs1) v31Var.u).d, arrayList2, collection));
            }
            arrayList2.addAll(arrayList3);
        } else {
            v31 v31Var2 = (v31) lVar.i;
            gp1Var2 = gp1Var;
            arrayList2 = arrayList;
            arrayList2.addAll(jo0.V(v31Var2.f, this.o, gp1Var2, ((fs1) v31Var2.u).d, arrayList2, linkedHashSet));
        }
        if (this.n.a.isEnum() && gp1Var2.equals(ax2.b) && (q = n20.q(ud1Var)) != null) {
            arrayList2.add(q);
        }
    }

    @Override // defpackage.ke1
    public final Set o(j40 j40Var) {
        j40Var.getClass();
        Set J0 = us.J0(((q00) this.e.invoke()).e());
        cb1 cb1Var = cb1.m;
        ud1 ud1Var = this.o;
        f73.t(zk2.w(ud1Var), ms1.q, new le1(ud1Var, J0, cb1Var));
        if (this.n.a.isEnum()) {
            J0.add(ax2.b);
        }
        return J0;
    }

    @Override // defpackage.ke1
    public final k00 q() {
        return this.o;
    }
}
