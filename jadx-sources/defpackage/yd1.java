package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.annotation.Annotation;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yd1 extends ke1 {
    public static final /* synthetic */ int v = 0;
    public final rn1 n;
    public final eg2 o;
    public final boolean p;
    public final qh1 q;
    public final qh1 r;
    public final qh1 s;
    public final qh1 t;
    public final ji0 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd1(l lVar, rn1 rn1Var, eg2 eg2Var, boolean z, yd1 yd1Var) {
        super(lVar, yd1Var);
        lVar.getClass();
        eg2Var.getClass();
        this.n = rn1Var;
        this.o = eg2Var;
        this.p = z;
        sh1 sh1Var = ((v31) lVar.i).a;
        vd1 vd1Var = new vd1(this, lVar);
        sh1Var.getClass();
        this.q = new qh1(sh1Var, vd1Var);
        wd1 wd1Var = new wd1(this, 0);
        sh1Var.getClass();
        this.r = new qh1(sh1Var, wd1Var);
        vd1 vd1Var2 = new vd1(lVar, this);
        sh1Var.getClass();
        this.s = new qh1(sh1Var, vd1Var2);
        wd1 wd1Var2 = new wd1(this, 1);
        sh1Var.getClass();
        this.t = new qh1(sh1Var, wd1Var2);
        this.u = sh1Var.c(new w0(this, 6, lVar));
    }

    public static gs2 A(gs2 gs2Var, ms0 ms0Var, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return gs2Var;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            gs2 gs2Var2 = (gs2) it.next();
            if (!gs2Var.equals(gs2Var2) && gs2Var2.I == null && D(gs2Var2, ms0Var)) {
                ms0 build = gs2Var.Z().m().build();
                build.getClass();
                return (gs2) build;
            }
        }
        return gs2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.gs2 B(defpackage.gs2 r4) {
        /*
            java.util.List r0 = r4.f0()
            r0.getClass()
            java.lang.Object r0 = defpackage.us.r0(r0)
            eb3 r0 = (defpackage.eb3) r0
            r1 = 0
            if (r0 == 0) goto L7a
            ed1 r2 = r0.getType()
            k63 r2 = r2.h0()
            cr r2 = r2.c()
            if (r2 == 0) goto L36
            int r3 = defpackage.t40.a
            yo0 r2 = defpackage.r40.g(r2)
            r2.getClass()
            boolean r3 = r2.d()
            if (r3 == 0) goto L2e
            goto L2f
        L2e:
            r2 = r1
        L2f:
            if (r2 == 0) goto L36
            xo0 r2 = r2.g()
            goto L37
        L36:
            r2 = r1
        L37:
            xo0 r3 = defpackage.ax2.g
            boolean r2 = defpackage.a21.h(r2, r3)
            if (r2 == 0) goto L40
            goto L41
        L40:
            r0 = r1
        L41:
            if (r0 != 0) goto L44
            goto L7a
        L44:
            ls0 r1 = r4.Z()
            java.util.List r4 = r4.f0()
            r4.getClass()
            java.util.List r4 = defpackage.us.f0(r4)
            ls0 r4 = r1.f(r4)
            ed1 r0 = r0.getType()
            java.util.List r0 = r0.d0()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            m73 r0 = (defpackage.m73) r0
            ed1 r0 = r0.b()
            ls0 r4 = r4.k(r0)
            ms0 r4 = r4.build()
            gs2 r4 = (defpackage.gs2) r4
            if (r4 == 0) goto L79
            r0 = 1
            r4.B = r0
        L79:
            return r4
        L7a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd1.B(gs2):gs2");
    }

    public static boolean D(ms0 ms0Var, ms0 ms0Var2) {
        int b = lv1.c.n(ms0Var2, ms0Var, true).b();
        if (b != 0) {
            return b == 1 && !zk2.l(ms0Var2, ms0Var);
        }
        throw null;
    }

    public static boolean E(gs2 gs2Var, gs2 gs2Var2) {
        int i = il.l;
        gs2Var.getClass();
        if (a21.h(gs2Var.getName().b(), "removeAt") && a21.h(m83.m(gs2Var), ju2.g.e)) {
            gs2Var2 = gs2Var2.H0();
        }
        gs2Var2.getClass();
        return D(gs2Var2, gs2Var);
    }

    public static gs2 F(r02 r02Var, String str, Function1 function1) {
        gs2 gs2Var;
        Iterator it = ((Iterable) function1.invoke(gp1.e(str))).iterator();
        do {
            gs2Var = null;
            if (!it.hasNext()) {
                break;
            }
            gs2 gs2Var2 = (gs2) it.next();
            if (gs2Var2.f0().size() == 0) {
                fs1 fs1Var = gd1.a;
                ed1 ed1Var = gs2Var2.n;
                if (ed1Var == null ? false : fs1Var.b(ed1Var, r02Var.getType())) {
                    gs2Var = gs2Var2;
                }
            }
        } while (gs2Var == null);
        return gs2Var;
    }

    public static gs2 H(r02 r02Var, Function1 function1) {
        gs2 gs2Var;
        ed1 ed1Var;
        String b = r02Var.getName().b();
        b.getClass();
        Iterator it = ((Iterable) function1.invoke(gp1.e("set".concat(h51.b(b) ? b.substring(2) : wu1.g(b))))).iterator();
        do {
            gs2Var = null;
            if (!it.hasNext()) {
                break;
            }
            gs2 gs2Var2 = (gs2) it.next();
            if (gs2Var2.f0().size() == 1 && (ed1Var = gs2Var2.n) != null) {
                gp1 gp1Var = vc1.e;
                if (vc1.D(ed1Var, zw2.d)) {
                    fs1 fs1Var = gd1.a;
                    List f0 = gs2Var2.f0();
                    f0.getClass();
                    if (fs1Var.a(((eb3) us.x0(f0)).getType(), r02Var.getType())) {
                        gs2Var = gs2Var2;
                    }
                }
            }
        } while (gs2Var == null);
        return gs2Var;
    }

    public static boolean K(gs2 gs2Var, ms0 ms0Var) {
        String l = m83.l(gs2Var, 2);
        ms0 a = ms0Var.a();
        a.getClass();
        return l.equals(m83.l(a, 2)) && !D(gs2Var, ms0Var);
    }

    public final boolean C(r02 r02Var, Function1 function1) {
        if (wa2.D(r02Var)) {
            return false;
        }
        gs2 G = G(r02Var, function1);
        gs2 H = H(r02Var, function1);
        if (G == null) {
            return false;
        }
        if (r02Var.w()) {
            return H != null && H.t() == G.t();
        }
        return true;
    }

    public final gs2 G(r02 r02Var, Function1 function1) {
        gp1 gp1Var;
        u02 b = r02Var.b();
        String str = null;
        u02 u02Var = b != null ? (u02) ir0.y(b) : null;
        if (u02Var != null) {
            vc1.z(u02Var);
            om b2 = t40.b(t40.i(u02Var), k6.u);
            if (b2 != null && (gp1Var = (gp1) kl.a.get(t40.g(b2))) != null) {
                str = gp1Var.b();
            }
        }
        if (str != null && !ir0.J(this.n, u02Var)) {
            return F(r02Var, str, function1);
        }
        String b3 = r02Var.getName().b();
        b3.getClass();
        return F(r02Var, h51.a(b3), function1);
    }

    public final LinkedHashSet I(gp1 gp1Var) {
        Collection z = z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = z.iterator();
        while (it.hasNext()) {
            at.W(linkedHashSet, ((ed1) it.next()).c0().b(gp1Var, hs1.l));
        }
        return linkedHashSet;
    }

    public final Set J(gp1 gp1Var) {
        Collection z = z();
        ArrayList arrayList = new ArrayList();
        Iterator it = z.iterator();
        while (it.hasNext()) {
            Collection c = ((ed1) it.next()).c0().c(gp1Var, hs1.l);
            ArrayList arrayList2 = new ArrayList(ws.T(c));
            Iterator it2 = c.iterator();
            while (it2.hasNext()) {
                arrayList2.add((r02) it2.next());
            }
            at.W(arrayList, arrayList2);
        }
        return us.K0(arrayList);
    }

    public final boolean L(gs2 gs2Var) {
        Collection Q;
        gp1 name = gs2Var.getName();
        name.getClass();
        String b = name.b();
        b.getClass();
        xo0 xo0Var = h51.a;
        if (gy2.D0(b, "get", false) || gy2.D0(b, "is", false)) {
            gp1 S = wa2.S(name, "get", null, 12);
            if (S == null) {
                S = wa2.S(name, "is", null, 8);
            }
            Q = vs.Q(S);
        } else if (gy2.D0(b, "set", false)) {
            Q = mc.n0(new gp1[]{wa2.S(name, "set", null, 4), wa2.S(name, "set", "is", 4)});
        } else {
            Q = (List) kl.b.get(name);
            if (Q == null) {
                Q = zc0.h;
            }
        }
        if (!Q.isEmpty()) {
            Iterator it = Q.iterator();
            loop0: while (it.hasNext()) {
                Set<r02> J = J((gp1) it.next());
                if (!J.isEmpty()) {
                    for (r02 r02Var : J) {
                        if (C(r02Var, new w0(gs2Var, 7, this))) {
                            if (r02Var.w()) {
                                break loop0;
                            }
                            String b2 = gs2Var.getName().b();
                            b2.getClass();
                            if (!gy2.D0(b2, "set", false)) {
                                break loop0;
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList = ju2.a;
        gp1 name2 = gs2Var.getName();
        name2.getClass();
        gp1 gp1Var = (gp1) ju2.k.get(name2);
        if (gp1Var != null) {
            LinkedHashSet I = I(gp1Var);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : I) {
                gs2 gs2Var2 = (gs2) obj;
                gs2Var2.getClass();
                if (ir0.y(gs2Var2) != null) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                ls0 Z = gs2Var.Z();
                Z.t(gp1Var);
                Z.D();
                Z.u();
                ms0 build = Z.build();
                build.getClass();
                gs2 gs2Var3 = (gs2) build;
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (E((gs2) it2.next(), gs2Var3)) {
                            break;
                        }
                    }
                }
            }
        }
        int i = jl.l;
        gp1 name3 = gs2Var.getName();
        name3.getClass();
        if (ju2.e.contains(name3)) {
            gp1 name4 = gs2Var.getName();
            name4.getClass();
            LinkedHashSet I2 = I(name4);
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = I2.iterator();
            while (it3.hasNext()) {
                ms0 a = jl.a((gs2) it3.next());
                if (a != null) {
                    arrayList3.add(a);
                }
            }
            if (!arrayList3.isEmpty()) {
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    if (K(gs2Var, (ms0) it4.next())) {
                        break;
                    }
                }
            }
        }
        gs2 B = B(gs2Var);
        if (B == null) {
            return true;
        }
        gp1 name5 = gs2Var.getName();
        name5.getClass();
        LinkedHashSet<gs2> I3 = I(name5);
        if (I3.isEmpty()) {
            return true;
        }
        for (gs2 gs2Var4 : I3) {
            if (gs2Var4.isSuspend() && D(B, gs2Var4)) {
                return false;
            }
        }
        return true;
    }

    public final void M(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        ((v31) this.b.i).n.getClass();
        this.n.getClass();
    }

    public final ArrayList N(gp1 gp1Var) {
        Collection a = ((q00) this.e.invoke()).a(gp1Var);
        ArrayList arrayList = new ArrayList(ws.T(a));
        Iterator it = a.iterator();
        while (it.hasNext()) {
            arrayList.add(t((og2) it.next()));
        }
        return arrayList;
    }

    public final ArrayList O(gp1 gp1Var) {
        LinkedHashSet I = I(gp1Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : I) {
            gs2 gs2Var = (gs2) obj;
            gs2Var.getClass();
            if (ir0.y(gs2Var) == null && jl.a(gs2Var) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final cr a(gp1 gp1Var, hs1 hs1Var) {
        ji0 ji0Var;
        rn1 rn1Var;
        gp1Var.getClass();
        hs1Var.getClass();
        M(gp1Var, hs1Var);
        yd1 yd1Var = (yd1) this.c;
        return (yd1Var == null || (ji0Var = yd1Var.u) == null || (rn1Var = (rn1) ji0Var.invoke(gp1Var)) == null) ? (cr) this.u.invoke(gp1Var) : rn1Var;
    }

    @Override // defpackage.ke1, defpackage.tl1, defpackage.sl1
    public final Collection b(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        M(gp1Var, hs1Var);
        return super.b(gp1Var, hs1Var);
    }

    @Override // defpackage.ke1, defpackage.tl1, defpackage.sl1
    public final Collection c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        M(gp1Var, hs1Var);
        return super.c(gp1Var, hs1Var);
    }

    @Override // defpackage.ke1
    public final Set h(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        return mq2.o0((Set) this.r.invoke(), ((Map) this.t.invoke()).keySet());
    }

    @Override // defpackage.ke1
    public final Set i(j40 j40Var, cb1 cb1Var) {
        j40Var.getClass();
        rn1 rn1Var = this.n;
        Collection d = rn1Var.s().d();
        d.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = d.iterator();
        while (it.hasNext()) {
            at.W(linkedHashSet, ((ed1) it.next()).c0().d());
        }
        qh1 qh1Var = this.e;
        linkedHashSet.addAll(((q00) qh1Var.invoke()).b());
        linkedHashSet.addAll(((q00) qh1Var.invoke()).d());
        linkedHashSet.addAll(h(j40Var, cb1Var));
        l lVar = this.b;
        ((jj1) ((v31) lVar.i).x).getClass();
        rn1Var.getClass();
        lVar.getClass();
        linkedHashSet.addAll(new ArrayList());
        return linkedHashSet;
    }

    @Override // defpackage.ke1
    public final void j(gp1 gp1Var, ArrayList arrayList) {
        gp1Var.getClass();
        boolean g = this.o.g();
        rn1 rn1Var = this.n;
        l lVar = this.b;
        if (g) {
            qh1 qh1Var = this.e;
            if (((q00) qh1Var.invoke()).f(gp1Var) != null) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((gs2) it.next()).f0().isEmpty()) {
                            break;
                        }
                    }
                }
                rg2 f = ((q00) qh1Var.invoke()).f(gp1Var);
                f.getClass();
                sd1 T = ij.T(lVar, f);
                v31 v31Var = (v31) lVar.i;
                gp1 c = f.c();
                v31Var.j.getClass();
                r31 X0 = r31.X0(rn1Var, T, c, ks1.o(f), true);
                ed1 U = ((rz) lVar.l).U(f.f(), tx2.X(s73.i, false, null, 6));
                pd1 p = p();
                pn1.h.getClass();
                u40 u40Var = v40.e;
                zc0 zc0Var = zc0.h;
                X0.W0(null, p, zc0Var, zc0Var, zc0Var, U, pn1.k, u40Var, null);
                X0.K = 1;
                v31Var.g.getClass();
                arrayList.add(X0);
            }
        }
        ((jj1) ((v31) lVar.i).x).getClass();
        rn1Var.getClass();
        gp1Var.getClass();
        lVar.getClass();
    }

    @Override // defpackage.ke1
    public final q00 k() {
        return new eq(this.o, cb1.j);
    }

    @Override // defpackage.ke1
    public final void m(LinkedHashSet linkedHashSet, gp1 gp1Var) {
        gp1Var.getClass();
        LinkedHashSet I = I(gp1Var);
        ArrayList arrayList = ju2.a;
        if (!ju2.j.contains(gp1Var)) {
            int i = jl.l;
            if (!ju2.e.contains(gp1Var)) {
                if (!I.isEmpty()) {
                    Iterator it = I.iterator();
                    while (it.hasNext()) {
                        if (((ms0) it.next()).isSuspend()) {
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : I) {
                    if (L((gs2) obj)) {
                        arrayList2.add(obj);
                    }
                }
                w(linkedHashSet, gp1Var, arrayList2, false);
                return;
            }
        }
        int i2 = ft2.j;
        ft2 f = jo0.f();
        LinkedHashSet U = jo0.U(be0.c, this.n, gp1Var, ((fs1) ((v31) this.b.i).u).d, I, zc0.h);
        x(gp1Var, linkedHashSet, U, linkedHashSet, new dl(1, this, yd1.class, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0, 5));
        x(gp1Var, linkedHashSet, U, f, new dl(1, this, yd1.class, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0, 6));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : I) {
            if (L((gs2) obj2)) {
                arrayList3.add(obj2);
            }
        }
        w(linkedHashSet, gp1Var, us.u0(arrayList3, f), true);
    }

    @Override // defpackage.ke1
    public final void n(gp1 gp1Var, ArrayList arrayList) {
        gp1 gp1Var2;
        gp1Var.getClass();
        boolean isAnnotation = this.o.a.isAnnotation();
        l lVar = this.b;
        if (isAnnotation) {
            gp1Var2 = gp1Var;
            og2 og2Var = (og2) us.y0(((q00) this.e.invoke()).a(gp1Var2));
            if (og2Var != null) {
                sd1 T = ij.T(lVar, og2Var);
                u40 Y = tx2.Y(og2Var.e());
                gp1 c = og2Var.c();
                ((v31) lVar.i).j.getClass();
                u31 Q0 = u31.Q0(this.n, T, Y, false, c, ks1.o(og2Var), false);
                u02 o = n20.o(Q0, js1.j);
                Q0.M0(o, null, null, null);
                lVar.getClass();
                ed1 l = ke1.l(og2Var, new l((v31) lVar.i, new pe1(lVar, Q0, og2Var, 0), (Lazy) lVar.k));
                pd1 p = p();
                zc0 zc0Var = zc0.h;
                Q0.P0(l, zc0Var, p, null, zc0Var);
                o.t = l;
                arrayList.add(Q0);
            }
        } else {
            gp1Var2 = gp1Var;
        }
        Set J = J(gp1Var);
        if (J.isEmpty()) {
            return;
        }
        int i = ft2.j;
        ft2 f = jo0.f();
        ft2 f2 = jo0.f();
        y(J, arrayList, f, new xd1(this, 0));
        y(mq2.n0(J, f), f2, null, new xd1(this, 1));
        LinkedHashSet o0 = mq2.o0(J, f2);
        v31 v31Var = (v31) lVar.i;
        arrayList.addAll(jo0.U(v31Var.f, this.n, gp1Var2, ((fs1) v31Var.u).d, o0, arrayList));
    }

    @Override // defpackage.ke1
    public final Set o(j40 j40Var) {
        j40Var.getClass();
        if (this.o.a.isAnnotation()) {
            return d();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((q00) this.e.invoke()).e());
        Collection d = this.n.s().d();
        d.getClass();
        Iterator it = d.iterator();
        while (it.hasNext()) {
            at.W(linkedHashSet, ((ed1) it.next()).c0().e());
        }
        return linkedHashSet;
    }

    @Override // defpackage.ke1
    public final pd1 p() {
        rn1 rn1Var = this.n;
        if (rn1Var != null) {
            int i = r40.a;
            return rn1Var.k0();
        }
        r40.a(0);
        throw null;
    }

    @Override // defpackage.ke1
    public final k00 q() {
        return this.n;
    }

    @Override // defpackage.ke1
    public final boolean r(r31 r31Var) {
        if (this.o.a.isAnnotation()) {
            return false;
        }
        return L(r31Var);
    }

    @Override // defpackage.ke1
    public final je1 s(og2 og2Var, ArrayList arrayList, ed1 ed1Var, List list) {
        og2Var.getClass();
        ((v31) this.b.i).e.getClass();
        if (this.n != null) {
            List list2 = Collections.EMPTY_LIST;
            if (list2 != null) {
                return new je1(ed1Var, list, arrayList, list2);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "signatureErrors", "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature", "<init>"));
        }
        Object[] objArr = new Object[3];
        switch (1) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "returnType";
                break;
            case 3:
                objArr[0] = "valueParameters";
                break;
            case 4:
                objArr[0] = "typeParameters";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "descriptor";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "signatureErrors";
                break;
            default:
                objArr[0] = "method";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
        objArr[2] = "resolvePropagatedSignature";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // defpackage.ke1
    public final String toString() {
        return "Lazy Java member scope for " + this.o.c();
    }

    public final void v(ArrayList arrayList, h31 h31Var, int i, og2 og2Var, ed1 ed1Var, ed1 ed1Var2) {
        vf2 vf2Var;
        v6 v6Var = js1.j;
        gp1 c = og2Var.c();
        if (ed1Var == null) {
            u73.a(2);
            throw null;
        }
        ea3 g = u73.g(ed1Var, false);
        Object defaultValue = og2Var.a.getDefaultValue();
        if (defaultValue != null) {
            Class<?> cls = defaultValue.getClass();
            List list = tf2.a;
            vf2Var = Enum.class.isAssignableFrom(cls) ? new kg2(null, (Enum) defaultValue) : defaultValue instanceof Annotation ? new wf2(null, (Annotation) defaultValue) : defaultValue instanceof Object[] ? new xf2(null, (Object[]) defaultValue) : defaultValue instanceof Class ? new gg2(null, (Class) defaultValue) : new mg2(null, defaultValue);
        } else {
            vf2Var = null;
        }
        boolean z = vf2Var != null;
        ea3 g2 = ed1Var2 != null ? u73.g(ed1Var2, false) : null;
        ((v31) this.b.i).j.getClass();
        arrayList.add(new eb3(h31Var, null, i, v6Var, c, g, z, false, false, g2, ks1.o(og2Var)));
    }

    public final void w(LinkedHashSet linkedHashSet, gp1 gp1Var, ArrayList arrayList, boolean z) {
        v31 v31Var = (v31) this.b.i;
        LinkedHashSet<gs2> U = jo0.U(v31Var.f, this.n, gp1Var, ((fs1) v31Var.u).d, arrayList, linkedHashSet);
        if (!z) {
            linkedHashSet.addAll(U);
            return;
        }
        ArrayList u0 = us.u0(linkedHashSet, U);
        ArrayList arrayList2 = new ArrayList(ws.T(U));
        for (gs2 gs2Var : U) {
            gs2 gs2Var2 = (gs2) ir0.z(gs2Var);
            if (gs2Var2 != null) {
                gs2Var = A(gs2Var, gs2Var2, u0);
            }
            arrayList2.add(gs2Var);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0004 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(defpackage.gp1 r9, java.util.LinkedHashSet r10, java.util.LinkedHashSet r11, java.util.AbstractSet r12, kotlin.jvm.functions.Function1 r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd1.x(gp1, java.util.LinkedHashSet, java.util.LinkedHashSet, java.util.AbstractSet, kotlin.jvm.functions.Function1):void");
    }

    public final void y(Set set, AbstractCollection abstractCollection, ft2 ft2Var, Function1 function1) {
        gs2 gs2Var;
        x02 x02Var;
        p31 p31Var;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            r02 r02Var = (r02) it.next();
            if (C(r02Var, function1)) {
                gs2 G = G(r02Var, function1);
                G.getClass();
                if (r02Var.w()) {
                    gs2Var = H(r02Var, function1);
                    gs2Var.getClass();
                } else {
                    gs2Var = null;
                }
                if (gs2Var != null) {
                    gs2Var.t();
                    G.t();
                }
                rn1 rn1Var = this.n;
                rn1Var.getClass();
                p31 p31Var2 = new p31(rn1Var, js1.j, G.t(), G.getVisibility(), gs2Var != null, r02Var.getName(), G.d(), null, 1, false, null);
                ed1 ed1Var = G.n;
                ed1Var.getClass();
                pd1 p = p();
                zc0 zc0Var = zc0.h;
                p31Var2.P0(ed1Var, zc0Var, p, null, zc0Var);
                u02 w = n20.w(p31Var2, G.getAnnotations(), false, G.d());
                w.s = G;
                w.L0(p31Var2.getType());
                if (gs2Var != null) {
                    List f0 = gs2Var.f0();
                    f0.getClass();
                    eb3 eb3Var = (eb3) us.k0(f0);
                    if (eb3Var == null) {
                        throw new AssertionError("No parameter found for " + gs2Var);
                    }
                    x02Var = n20.x(p31Var2, gs2Var.getAnnotations(), eb3Var.getAnnotations(), false, gs2Var.getVisibility(), gs2Var.d());
                    x02Var.s = gs2Var;
                } else {
                    x02Var = null;
                }
                p31Var2.M0(w, x02Var, null, null);
                p31Var = p31Var2;
            } else {
                p31Var = null;
            }
            if (p31Var != null) {
                abstractCollection.add(p31Var);
                if (ft2Var != null) {
                    ft2Var.add(r02Var);
                    return;
                }
                return;
            }
        }
    }

    public final Collection z() {
        boolean z = this.p;
        rn1 rn1Var = this.n;
        if (z) {
            Collection d = rn1Var.s().d();
            d.getClass();
            return d;
        }
        ((fs1) ((v31) this.b.i).u).getClass();
        rn1Var.getClass();
        Collection d2 = rn1Var.s().d();
        d2.getClass();
        return d2;
    }
}
