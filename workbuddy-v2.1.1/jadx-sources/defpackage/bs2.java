package defpackage;

import android.util.Log;
import android.view.MenuItem;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bs2 {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bs2(d6 d6Var, boolean z, l lVar, p6 p6Var, boolean z2) {
        lVar.getClass();
        this.c = d6Var;
        this.a = z;
        this.d = lVar;
        this.e = p6Var;
        this.b = z2;
    }

    public bs2(vu2 vu2Var, vu2 vu2Var2) {
        this.c = vu2Var;
        this.d = vu2Var2;
        this.e = new wb();
    }

    public static void a(Object obj, ArrayList arrayList, j jVar) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) jVar.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next(), arrayList, jVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static gt1 b(h73 h73Var) {
        ?? arrayList;
        ft1 ft1Var;
        h73Var.getClass();
        if (!(h73Var instanceof oe1)) {
            return null;
        }
        List<id1> upperBounds = ((f1) h73Var).getUpperBounds();
        if (upperBounds.isEmpty()) {
            return null;
        }
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            if (!ir0.Q((id1) it.next())) {
                if (!upperBounds.isEmpty()) {
                    Iterator it2 = upperBounds.iterator();
                    while (it2.hasNext()) {
                        if (c((id1) it2.next()) != null) {
                            arrayList = upperBounds;
                            break;
                        }
                    }
                }
                if (upperBounds.isEmpty()) {
                    return null;
                }
                for (id1 id1Var : upperBounds) {
                    id1Var.getClass();
                    if (f00.H((ed1) id1Var) != null) {
                        arrayList = new ArrayList();
                        for (id1 id1Var2 : upperBounds) {
                            id1Var2.getClass();
                            ed1 H = f00.H((ed1) id1Var2);
                            if (H != null) {
                                arrayList.add(H);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                if (!ir0.W((id1) it3.next())) {
                                    ft1Var = ft1.j;
                                    break;
                                }
                            }
                        }
                        ft1Var = ft1.i;
                        return new gt1(ft1Var, arrayList != upperBounds);
                    }
                }
                return null;
            }
        }
        return null;
    }

    public static ft1 c(id1 id1Var) {
        ks2 l;
        ks2 l2;
        id1Var.getClass();
        wl0 k = ir0.k(id1Var);
        if (k == null || (l = ir0.g0(k)) == null) {
            l = ir0.l(id1Var);
            l.getClass();
        }
        if (ir0.U(l)) {
            return ft1.i;
        }
        wl0 k2 = ir0.k(id1Var);
        if (k2 == null || (l2 = ir0.F0(k2)) == null) {
            l2 = ir0.l(id1Var);
            l2.getClass();
        }
        if (ir0.U(l2)) {
            return null;
        }
        return ft1.j;
    }

    public static final void e(bs2 bs2Var, tv2[] tv2VarArr) {
        Boolean bool;
        String z;
        ((wb) bs2Var.e).removeFirst();
        vu2 vu2Var = (vu2) bs2Var.d;
        ArrayList arrayList = new ArrayList(tv2VarArr.length);
        for (tv2 tv2Var : tv2VarArr) {
            if (tv2Var == null) {
                ya.i("Required value was null.");
                return;
            }
            arrayList.add(tv2Var);
        }
        av2 av2Var = vu2Var.a.E;
        if (av2Var != null) {
            ev2 ev2Var = (ev2) ((uz1) av2Var).i;
            tu2 tu2Var = ev2Var.M;
            MaterialToolbar toolbar = tu2Var != null ? tu2Var.getToolbar() : null;
            if (toolbar == null) {
                Log.w("StackHeaderCoordinatorLayout", "[RNScreens] Dropping " + arrayList.size() + " resolved toolbar menu update(s): the header toolbar is not currently attached (header hidden or detached).");
                return;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                tv2 tv2Var2 = (tv2) it.next();
                uz1 uz1Var = ev2Var.L;
                Map map = ev2Var.N;
                String str = tv2Var2.a;
                rv2 rv2Var = tv2Var2.b;
                uz1Var.getClass();
                map.getClass();
                Integer num = (Integer) map.get(str);
                if (num != null) {
                    MenuItem findItem = toolbar.getMenu().findItem(num.intValue());
                    if (findItem != null) {
                        uz1.c(toolbar, findItem, rv2Var);
                        bool = rv2Var.m;
                        if (bool != null && (z = ev2Var.z(toolbar, tv2Var2.a, bool)) != null) {
                            linkedHashSet.add(z);
                        }
                    }
                }
                Log.e("StackHeaderApplicator", "[RNScreens] Unable to find menu element.");
                bool = rv2Var.m;
                if (bool != null) {
                    linkedHashSet.add(z);
                }
            }
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                ev2Var.A(toolbar, (String) it2.next());
            }
        }
    }

    public static final void f(tv2[] tv2VarArr, bs2 bs2Var, List list, of2 of2Var, nf2 nf2Var, int i, rv2 rv2Var) {
        if (tv2VarArr[i] != null) {
            w82.r("[RNScreens] Unexpected duplicated element resolution.");
            return;
        }
        if (bs2Var.b) {
            return;
        }
        tv2VarArr[i] = new tv2(((sv2) list.get(i)).a, rv2Var);
        int i2 = of2Var.h - 1;
        of2Var.h = i2;
        if (i2 != 0 || nf2Var.h) {
            return;
        }
        e(bs2Var, tv2VarArr);
        bs2Var.d();
    }

    public void d() {
        bs2 bs2Var;
        while (true) {
            wb wbVar = (wb) this.e;
            List list = (List) (wbVar.isEmpty() ? null : wbVar.i[wbVar.h]);
            if (list == null) {
                this.a = false;
                return;
            }
            this.a = true;
            tv2[] tv2VarArr = new tv2[list.size()];
            of2 of2Var = new of2();
            of2Var.h = list.size();
            nf2 nf2Var = new nf2();
            nf2Var.h = true;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    vs.S();
                    throw null;
                }
                sv2 sv2Var = (sv2) obj;
                yv2 yv2Var = sv2Var.c;
                if (yv2Var == null) {
                    rv2 rv2Var = sv2Var.b;
                    int i3 = i;
                    bs2Var = this;
                    f(tv2VarArr, bs2Var, list, of2Var, nf2Var, i3, rv2Var);
                } else {
                    nf2 nf2Var2 = nf2Var;
                    bs2 bs2Var2 = this;
                    vu2 vu2Var = (vu2) bs2Var2.c;
                    of2 of2Var2 = of2Var;
                    tv2[] tv2VarArr2 = tv2VarArr;
                    List list2 = list;
                    bw2 bw2Var = new bw2(i, sv2Var, tv2VarArr2, bs2Var2, list2, of2Var2, nf2Var2);
                    bs2Var = bs2Var2;
                    list = list2;
                    nf2Var = nf2Var2;
                    tv2VarArr = tv2VarArr2;
                    of2Var = of2Var2;
                    v23 v23Var = vu2Var.a.D;
                    String str = yv2Var.a;
                    String str2 = yv2Var.b;
                    q qVar = new q(18, bw2Var);
                    v23Var.getClass();
                    if (str != null) {
                        qVar.invoke(jo0.A(v23Var, str));
                    } else if (str2 != null) {
                        m83.N(v23Var, str2, qVar);
                    } else {
                        qVar.invoke(null);
                    }
                }
                this = bs2Var;
                i = i2;
            }
            bs2 bs2Var3 = this;
            nf2Var.h = false;
            if (of2Var.h > 0) {
                return;
            }
            e(bs2Var3, tv2VarArr);
            this = bs2Var3;
        }
    }

    public ArrayList g(id1 id1Var) {
        l lVar = (l) this.d;
        l41 l41Var = (l41) ((Lazy) lVar.k).getValue();
        q6 q6Var = ((v31) lVar.i).q;
        id1Var.getClass();
        x0 x0Var = new x0(id1Var, q6Var.b(l41Var, ((ed1) id1Var).getAnnotations()), null);
        j jVar = new j(3, this);
        ArrayList arrayList = new ArrayList(1);
        a(x0Var, arrayList, jVar);
        return arrayList;
    }
}
