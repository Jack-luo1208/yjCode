package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;

/* loaded from: classes.dex */
public final class a50 implements jr0 {
    public final /* synthetic */ int h;
    public final g50 i;

    public /* synthetic */ a50(g50 g50Var, int i) {
        this.h = i;
        this.i = g50Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v28, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v30, types: [java.util.ArrayList] */
    @Override // defpackage.jr0
    public final Object invoke() {
        Object obj;
        u40 u40Var;
        va3 va3Var;
        qj2 qj2Var;
        ?? r1;
        int i = this.h;
        g50 g50Var = this.i;
        switch (i) {
            case 0:
                g50 g50Var2 = this.i;
                nq nqVar = g50Var2.r;
                if (!nqVar.a()) {
                    List list = g50Var2.l.w;
                    list.getClass();
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (!ul0.n.c(((l12) obj).k).booleanValue()) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    l12 l12Var = (l12) obj;
                    if (l12Var != null) {
                        return ((nl1) g50Var2.s.i).d(l12Var, true);
                    }
                    return null;
                }
                e40 e40Var = new e40(g50Var2, null, js1.j, true, 1, xt2.f);
                List list2 = Collections.EMPTY_LIST;
                int i2 = r40.a;
                if (nqVar == nq.j || nqVar.a()) {
                    u40Var = v40.a;
                    if (u40Var == null) {
                        r40.a(49);
                        throw null;
                    }
                } else if (r40.p(g50Var2)) {
                    u40Var = v40.a;
                    if (u40Var == null) {
                        r40.a(51);
                        throw null;
                    }
                } else if (r40.k(g50Var2)) {
                    u40Var = v40.j;
                    if (u40Var == null) {
                        r40.a(52);
                        throw null;
                    }
                } else {
                    u40Var = v40.e;
                    if (u40Var == null) {
                        r40.a(53);
                        throw null;
                    }
                }
                e40Var.W0(list2, u40Var);
                e40Var.n = g50Var2.J();
                return e40Var;
            case 1:
                ib ibVar = g50Var.s;
                List list3 = g50Var.l.w;
                list3.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list3) {
                    if (ul0.n.c(((l12) obj2).k).booleanValue()) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    l12 l12Var2 = (l12) it2.next();
                    nl1 nl1Var = (nl1) ibVar.i;
                    l12Var2.getClass();
                    arrayList2.add(nl1Var.d(l12Var2, false));
                }
                return us.u0(us.u0(arrayList2, vs.Q(g50Var.o0())), ((w40) ibVar.a).n.c(g50Var));
            case 2:
                i12 i12Var = g50Var.l;
                if ((i12Var.j & 4) != 4) {
                    return null;
                }
                cr a = g50Var.w0().a(fr0.r((hp1) g50Var.s.b, i12Var.m), hs1.n);
                if (a instanceof rn1) {
                    return (rn1) a;
                }
                return null;
            case 3:
                pn1 pn1Var = g50Var.p;
                pn1 pn1Var2 = pn1.j;
                if (pn1Var == pn1Var2) {
                    List<Integer> list4 = g50Var.l.B;
                    list4.getClass();
                    if (!list4.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Integer num : list4) {
                            ib ibVar2 = g50Var.s;
                            w40 w40Var = (w40) ibVar2.a;
                            hp1 hp1Var = (hp1) ibVar2.b;
                            num.getClass();
                            lq l = fr0.l(hp1Var, num.intValue());
                            kq kqVar = w40Var.t;
                            Set set = kq.c;
                            rn1 a2 = kqVar.a(l, null);
                            if (a2 != null) {
                                arrayList3.add(a2);
                            }
                        }
                        return arrayList3;
                    }
                    if (pn1Var == pn1Var2) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        k00 k00Var = g50Var.x;
                        if (k00Var instanceof zv1) {
                            a21.q(g50Var, linkedHashSet, ((zv1) k00Var).c0(), false);
                        }
                        a21.q(g50Var, linkedHashSet, g50Var.l0(), true);
                        return us.C0(linkedHashSet, new hl1(2));
                    }
                }
                return zc0.h;
            case 4:
                g50 g50Var3 = this.i;
                if (!g50Var3.isInline() && !g50Var3.t0()) {
                    return null;
                }
                i12 i12Var2 = g50Var3.l;
                ib ibVar3 = g50Var3.s;
                hp1 hp1Var2 = (hp1) ibVar3.b;
                vn0 vn0Var = (vn0) ibVar3.d;
                g43 g43Var = (g43) ibVar3.h;
                dl dlVar = new dl(1, g50Var3, g50.class, "getValueClassPropertyType", "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;", 0, 1);
                i12Var2.getClass();
                hp1Var2.getClass();
                if (i12Var2.G.size() > 0) {
                    List<Integer> list5 = i12Var2.G;
                    list5.getClass();
                    ArrayList arrayList4 = new ArrayList(ws.T(list5));
                    for (Integer num2 : list5) {
                        num2.getClass();
                        arrayList4.add(gp1.d(hp1Var2.getString(num2.intValue())));
                    }
                    Pair pair = new Pair(Integer.valueOf(i12Var2.J.size()), Integer.valueOf(i12Var2.I.size()));
                    if (pair.equals(new Pair(Integer.valueOf(arrayList4.size()), 0))) {
                        List<Integer> list6 = i12Var2.J;
                        list6.getClass();
                        r1 = new ArrayList(ws.T(list6));
                        for (Integer num3 : list6) {
                            num3.getClass();
                            r1.add(vn0Var.a(num3.intValue()));
                        }
                    } else {
                        if (!pair.equals(new Pair(0, Integer.valueOf(arrayList4.size())))) {
                            ya.h(gp1.d(hp1Var2.getString(i12Var2.l)), " has illegal multi-field value class representation", "class ");
                            return null;
                        }
                        r1 = i12Var2.I;
                    }
                    ArrayList arrayList5 = new ArrayList(ws.T(r1));
                    for (q22 q22Var : r1) {
                        q22Var.getClass();
                        arrayList5.add(g43Var.d(q22Var, true));
                    }
                    va3Var = new qo1(us.M0(arrayList4, arrayList5));
                } else if ((i12Var2.j & 8) == 8) {
                    gp1 d = gp1.d(hp1Var2.getString(i12Var2.D));
                    int i3 = i12Var2.j;
                    q22 a3 = (i3 & 16) == 16 ? i12Var2.E : (i3 & 32) == 32 ? vn0Var.a(i12Var2.F) : null;
                    if ((a3 == null || (qj2Var = g43Var.d(a3, true)) == null) && (qj2Var = (qj2) dlVar.invoke(d)) == null) {
                        throw new IllegalStateException(("cannot determine underlying type for value class " + gp1.d(hp1Var2.getString(i12Var2.l)) + " with property " + d).toString());
                    }
                    va3Var = new c01(d, qj2Var);
                } else {
                    va3Var = null;
                }
                if (va3Var != null) {
                    return va3Var;
                }
                if (g50Var3.m.a(1, 5, 1)) {
                    return null;
                }
                bq o0 = g50Var3.o0();
                if (o0 == null) {
                    ya.w("Inline class has no primary constructor: ", g50Var3);
                    return null;
                }
                List f0 = o0.f0();
                f0.getClass();
                gp1 name = ((eb3) us.i0(f0)).getName();
                name.getClass();
                ks2 x0 = g50Var3.x0(name);
                if (x0 != null) {
                    return new c01(name, x0);
                }
                ya.w("Value class has no underlying property: ", g50Var3);
                return null;
            case BinaryTag.DOUBLE /* 5 */:
                return us.G0(((w40) g50Var.s.a).e.o(g50Var.B));
            default:
                return tx2.r(g50Var);
        }
    }
}
