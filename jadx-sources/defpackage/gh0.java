package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class gh0 {
    public static final LinkedHashMap a;
    public static final Map b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = linkedHashMap;
        b(xw2.x, a("java.util.ArrayList", "java.util.LinkedList"));
        b(xw2.y, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b(xw2.z, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        xo0 xo0Var = new xo0("java.util.function.Function");
        b(new lq(xo0Var.b(), xo0Var.a.f()), a("java.util.function.UnaryOperator"));
        xo0 xo0Var2 = new xo0("java.util.function.BiFunction");
        b(new lq(xo0Var2.b(), xo0Var2.a.f()), a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(((lq) entry.getKey()).a(), ((lq) entry.getValue()).a()));
        }
        b = tj1.s0(arrayList);
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            xo0 xo0Var = new xo0(str);
            arrayList.add(new lq(xo0Var.b(), xo0Var.a.f()));
        }
        return arrayList;
    }

    public static void b(lq lqVar, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            a.put(next, lqVar);
        }
    }
}
