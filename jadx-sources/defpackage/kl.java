package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class kl {
    public static final Map a;
    public static final LinkedHashMap b;
    public static final Set c;
    public static final Set d;

    static {
        yo0 yo0Var = zw2.j;
        Pair pair = new Pair(yo0Var.a(gp1.e("name")).g(), ax2.d);
        Pair pair2 = new Pair(yo0Var.a(gp1.e("ordinal")).g(), gp1.e("ordinal"));
        Pair pair3 = new Pair(f73.a(zw2.C, "size"), gp1.e("size"));
        xo0 xo0Var = zw2.G;
        Map n0 = tj1.n0(pair, pair2, pair3, new Pair(f73.a(xo0Var, "size"), gp1.e("size")), new Pair(zw2.e.a(gp1.e("length")).g(), gp1.e("length")), new Pair(f73.a(xo0Var, "keys"), gp1.e("keySet")), new Pair(f73.a(xo0Var, "values"), gp1.e("values")), new Pair(f73.a(xo0Var, "entries"), gp1.e("entrySet")), new Pair(f73.a(zw2.a0, "size"), gp1.e("length")), new Pair(f73.a(zw2.b0, "size"), gp1.e("length")), new Pair(f73.a(zw2.c0, "size"), gp1.e("length")));
        a = n0;
        Set<Map.Entry> entrySet = n0.entrySet();
        ArrayList arrayList = new ArrayList(ws.T(entrySet));
        for (Map.Entry entry : entrySet) {
            arrayList.add(new Pair(((xo0) entry.getKey()).a.f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair4 = (Pair) it.next();
            gp1 gp1Var = (gp1) pair4.i;
            Object obj = linkedHashMap.get(gp1Var);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(gp1Var, obj);
            }
            ((List) obj).add((gp1) pair4.h);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(uj1.j0(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Iterable iterable = (Iterable) entry2.getValue();
            iterable.getClass();
            linkedHashMap2.put(key, us.G0(us.J0(iterable)));
        }
        b = linkedHashMap2;
        Map map = a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            String str = g41.a;
            lq g = g41.g(((xo0) entry3.getKey()).b().a);
            g.getClass();
            linkedHashSet.add(g.a().a((gp1) entry3.getValue()));
        }
        Set keySet = a.keySet();
        c = keySet;
        ArrayList arrayList2 = new ArrayList(ws.T(keySet));
        Iterator it2 = keySet.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((xo0) it2.next()).a.f());
        }
        d = us.K0(arrayList2);
    }
}
