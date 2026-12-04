package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e73 {
    public static final e73 a = new e73();

    public static ArrayList a(AbstractCollection abstractCollection, Function2 function2) {
        ArrayList arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            ks2 ks2Var = (ks2) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ks2 ks2Var2 = (ks2) it2.next();
                    if (ks2Var2 != ks2Var) {
                        ks2Var2.getClass();
                        ks2Var.getClass();
                        if (((Boolean) function2.invoke(ks2Var2, ks2Var)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7, types: [f63, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [f63] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v16, types: [ks2] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [ed1, java.lang.Object, ks2] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.Set] */
    public final ks2 b(ArrayList arrayList) {
        ks2 e;
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ks2 ks2Var = (ks2) it.next();
            if (ks2Var.h0() instanceof w11) {
                Collection<ed1> d = ks2Var.h0().d();
                d.getClass();
                ArrayList arrayList3 = new ArrayList(ws.T(d));
                for (ed1 ed1Var : d) {
                    ed1Var.getClass();
                    ks2 h0 = m83.h0(ed1Var);
                    if (ks2Var.k0()) {
                        h0 = h0.n0(true);
                    }
                    arrayList3.add(h0);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(ks2Var);
            }
        }
        Iterator it2 = arrayList2.iterator();
        d73 d73Var = d73.h;
        while (it2.hasNext()) {
            d73Var = d73Var.a((ea3) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            ks2 ks2Var2 = (ks2) it3.next();
            if (d73Var == d73.k) {
                if (ks2Var2 instanceof bs1) {
                    bs1 bs1Var = (bs1) ks2Var2;
                    ks2Var2 = new bs1(bs1Var.i, bs1Var.j, bs1Var.k, bs1Var.l, bs1Var.m, true);
                }
                ks2Var2.getClass();
                ks2 I = ls1.I(ks2Var2, false);
                ks2Var2 = (I == null && (I = a21.P(ks2Var2)) == null) ? ks2Var2.n0(false) : I;
            }
            linkedHashSet.add(ks2Var2);
        }
        ArrayList arrayList4 = new ArrayList(ws.T(arrayList));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((ks2) it4.next()).e0());
        }
        Iterator it5 = arrayList4.iterator();
        ks2 ks2Var3 = null;
        if (!it5.hasNext()) {
            w82.t("Empty collection can't be reduced.");
            return null;
        }
        ?? next = it5.next();
        while (it5.hasNext()) {
            f63 f63Var = (f63) it5.next();
            next = (f63) next;
            next.getClass();
            qs2 qs2Var = f63.i;
            f63Var.getClass();
            if (!next.isEmpty() || !f63Var.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection values = ((ConcurrentHashMap) qs2Var.h).values();
                values.getClass();
                Iterator it6 = values.iterator();
                while (it6.hasNext()) {
                    int intValue = ((Number) it6.next()).intValue();
                    z6 z6Var = (z6) next.h.get(intValue);
                    z6 z6Var2 = (z6) f63Var.h.get(intValue);
                    if (z6Var != null) {
                        if (!a21.h(z6Var2, z6Var)) {
                            z6Var = null;
                        }
                        z6Var2 = z6Var;
                    } else if (z6Var2 == null || !a21.h(z6Var, z6Var2)) {
                        z6Var2 = null;
                    }
                    if (z6Var2 != null) {
                        arrayList5.add(z6Var2);
                    }
                }
                next = qs2.c(arrayList5);
            }
        }
        f63 f63Var2 = (f63) next;
        if (linkedHashSet.size() == 1) {
            e = (ks2) us.w0(linkedHashSet);
        } else {
            ArrayList a2 = a(linkedHashSet, new g21(2, this, e73.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0, 1));
            a2.isEmpty();
            if (!a2.isEmpty()) {
                Iterator it7 = a2.iterator();
                if (!it7.hasNext()) {
                    w82.t("Empty collection can't be reduced.");
                    return null;
                }
                ks2 next2 = it7.next();
                while (it7.hasNext()) {
                    ks2 ks2Var4 = (ks2) it7.next();
                    next2 = next2;
                    if (next2 != 0 && ks2Var4 != null) {
                        k63 h02 = next2.h0();
                        k63 h03 = ks2Var4.h0();
                        boolean z = h02 instanceof c11;
                        if (z && (h03 instanceof c11)) {
                            Set set = ((c11) h02).a;
                            Set set2 = ((c11) h03).a;
                            set.getClass();
                            set2.getClass();
                            Set J0 = us.J0(set);
                            at.W(J0, set2);
                            c11 c11Var = new c11(J0);
                            f63.i.getClass();
                            f63 f63Var3 = f63.j;
                            f63Var3.getClass();
                            next2 = m83.d0(he0.a(de0.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), f63Var3, c11Var, zc0.h, false);
                        } else if (z) {
                            if (((c11) h02).a.contains(ks2Var4)) {
                                next2 = ks2Var4;
                            }
                        } else if ((h03 instanceof c11) && ((c11) h03).a.contains(next2)) {
                        }
                    }
                    next2 = 0;
                }
                ks2Var3 = next2;
            }
            if (ks2Var3 != null) {
                e = ks2Var3;
            } else {
                es1.b.getClass();
                ArrayList a3 = a(a2, new g21(2, ds1.b, fs1.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0, 2));
                a3.isEmpty();
                e = a3.size() < 2 ? (ks2) us.w0(a3) : new w11(linkedHashSet).e();
            }
        }
        return e.p0(f63Var2);
    }
}
