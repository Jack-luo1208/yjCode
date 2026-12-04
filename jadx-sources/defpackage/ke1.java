package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ke1 extends tl1 {
    public static final /* synthetic */ v91[] m;
    public final l b;
    public final ke1 c;
    public final lh1 d;
    public final qh1 e;
    public final nh1 f;
    public final ji0 g;
    public final nh1 h;
    public final qh1 i;
    public final qh1 j;
    public final qh1 k;
    public final nh1 l;

    static {
        v02 v02Var = new v02(ke1.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0);
        bh2 bh2Var = ah2.a;
        m = new v91[]{bh2Var.f(v02Var), st2.c(ke1.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0, bh2Var), st2.c(ke1.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0, bh2Var)};
    }

    public ke1(l lVar, yd1 yd1Var) {
        lVar.getClass();
        this.b = lVar;
        this.c = yd1Var;
        sh1 sh1Var = ((v31) lVar.i).a;
        int i = 0;
        he1 he1Var = new he1(this, i);
        sh1Var.getClass();
        this.d = new lh1(sh1Var, he1Var);
        int i2 = 1;
        he1 he1Var2 = new he1(this, i2);
        sh1Var.getClass();
        this.e = new qh1(sh1Var, he1Var2);
        this.f = sh1Var.b(new ie1(this, i));
        this.g = sh1Var.c(new ie1(this, i2));
        int i3 = 2;
        this.h = sh1Var.b(new ie1(this, i3));
        he1 he1Var3 = new he1(this, i3);
        sh1Var.getClass();
        this.i = new qh1(sh1Var, he1Var3);
        int i4 = 3;
        he1 he1Var4 = new he1(this, i4);
        sh1Var.getClass();
        this.j = new qh1(sh1Var, he1Var4);
        he1 he1Var5 = new he1(this, 4);
        sh1Var.getClass();
        this.k = new qh1(sh1Var, he1Var5);
        this.l = sh1Var.b(new ie1(this, i4));
    }

    public static ed1 l(og2 og2Var, l lVar) {
        og2Var.getClass();
        Class<?> declaringClass = ((Method) og2Var.b()).getDeclaringClass();
        declaringClass.getClass();
        return ((rz) lVar.l).U(og2Var.f(), tx2.X(s73.i, declaringClass.isAnnotation(), null, 6));
    }

    public static xi u(l lVar, os0 os0Var, List list) {
        Pair pair;
        ed1 ed1Var;
        gp1 gp1Var;
        gp1 e;
        rz rzVar = (rz) lVar.l;
        v31 v31Var = (v31) lVar.i;
        vn1 vn1Var = v31Var.o;
        oc L0 = us.L0(list);
        ArrayList arrayList = new ArrayList(ws.T(L0));
        Iterator it = L0.iterator();
        boolean z = false;
        while (true) {
            pa0 pa0Var = (pa0) it;
            if (!pa0Var.i.hasNext()) {
                return new xi(us.G0(arrayList), z, 2);
            }
            uz0 uz0Var = (uz0) pa0Var.next();
            int i = uz0Var.a;
            ug2 ug2Var = (ug2) uz0Var.b;
            sd1 T = ij.T(lVar, ug2Var);
            h41 X = tx2.X(s73.i, false, null, 7);
            boolean z2 = ug2Var.d;
            sg2 sg2Var = ug2Var.a;
            if (z2) {
                yf2 yf2Var = sg2Var instanceof yf2 ? (yf2) sg2Var : null;
                if (yf2Var == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + ug2Var);
                }
                ea3 T2 = rzVar.T(yf2Var, X, true);
                pair = new Pair(T2, vn1Var.h().f(T2));
            } else {
                pair = new Pair(rzVar.U(sg2Var, X), null);
            }
            ed1 ed1Var2 = (ed1) pair.h;
            ed1 ed1Var3 = (ed1) pair.i;
            if (a21.h(os0Var.getName().b(), "equals") && list.size() == 1 && vn1Var.h().o().equals(ed1Var2)) {
                e = gp1.e("other");
            } else {
                String str = ug2Var.c;
                gp1 d = str != null ? gp1.d(str) : null;
                if (d == null) {
                    z = true;
                }
                if (d == null) {
                    e = gp1.e("p" + i);
                } else {
                    ed1Var = ed1Var2;
                    gp1Var = d;
                    v31Var.j.getClass();
                    arrayList.add(new eb3(os0Var, null, i, T, gp1Var, ed1Var, false, false, false, ed1Var3, ks1.o(ug2Var)));
                }
            }
            ed1Var = ed1Var2;
            gp1Var = e;
            v31Var.j.getClass();
            arrayList.add(new eb3(os0Var, null, i, T, gp1Var, ed1Var, false, false, false, ed1Var3, ks1.o(ug2Var)));
        }
    }

    @Override // defpackage.tl1, defpackage.sl1
    public Collection b(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        return !d().contains(gp1Var) ? zc0.h : (Collection) this.h.invoke(gp1Var);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public Collection c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        return !e().contains(gp1Var) ? zc0.h : (Collection) this.l.invoke(gp1Var);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set d() {
        return (Set) pa3.N(this.i, m[0]);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set e() {
        return (Set) pa3.N(this.j, m[1]);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        return (Collection) this.d.invoke();
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set g() {
        return (Set) pa3.N(this.k, m[2]);
    }

    public abstract Set h(j40 j40Var, Function1 function1);

    public abstract Set i(j40 j40Var, cb1 cb1Var);

    public void j(gp1 gp1Var, ArrayList arrayList) {
        gp1Var.getClass();
    }

    public abstract q00 k();

    public abstract void m(LinkedHashSet linkedHashSet, gp1 gp1Var);

    public abstract void n(gp1 gp1Var, ArrayList arrayList);

    public abstract Set o(j40 j40Var);

    public abstract pd1 p();

    public abstract k00 q();

    public boolean r(r31 r31Var) {
        return true;
    }

    public abstract je1 s(og2 og2Var, ArrayList arrayList, ed1 ed1Var, List list);

    public final r31 t(og2 og2Var) {
        og2Var.getClass();
        l lVar = this.b;
        sd1 T = ij.T(lVar, og2Var);
        k00 q = q();
        gp1 c = og2Var.c();
        ((v31) lVar.i).j.getClass();
        r31 X0 = r31.X0(q, T, c, ks1.o(og2Var), ((q00) this.e.invoke()).f(og2Var.c()) != null && ((ArrayList) og2Var.g()).isEmpty());
        lVar.getClass();
        l lVar2 = new l((v31) lVar.i, new pe1(lVar, X0, og2Var, 0), (Lazy) lVar.k);
        ArrayList typeParameters = og2Var.getTypeParameters();
        ArrayList arrayList = new ArrayList(ws.T(typeParameters));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            h73 d = ((j73) lVar2.j).d((tg2) it.next());
            d.getClass();
            arrayList.add(d);
        }
        xi u = u(lVar2, X0, og2Var.g());
        je1 s = s(og2Var, arrayList, l(og2Var, lVar2), (List) u.j);
        List list = s.d;
        pd1 p = p();
        ArrayList arrayList2 = s.c;
        List list2 = s.b;
        ed1 ed1Var = s.a;
        boolean isAbstract = Modifier.isAbstract(((Method) og2Var.b()).getModifiers());
        boolean isFinal = Modifier.isFinal(((Method) og2Var.b()).getModifiers());
        pn1.h.getClass();
        X0.W0(null, p, zc0.h, arrayList2, list2, ed1Var, isAbstract ? pn1.l : !isFinal ? pn1.k : pn1.i, tx2.Y(og2Var.e()), ad0.h);
        X0.Y0(false, u.i);
        if (list.isEmpty()) {
            return X0;
        }
        ((v31) lVar2.i).e.getClass();
        w82.t("Should not be called");
        return null;
    }

    public String toString() {
        return "Lazy scope for " + q();
    }
}
