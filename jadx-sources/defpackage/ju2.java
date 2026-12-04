package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ju2 {
    public static final ArrayList a;
    public static final ArrayList b;
    public static final Map c;
    public static final LinkedHashMap d;
    public static final Set e;
    public static final Set f;
    public static final fu2 g;
    public static final Map h;
    public static final LinkedHashMap i;
    public static final HashSet j;
    public static final LinkedHashMap k;

    static {
        Set E0 = mc.E0(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(ws.T(E0));
        Iterator it = E0.iterator();
        while (it.hasNext()) {
            arrayList.add(js1.e("java/util/Collection", (String) it.next(), "Ljava/util/Collection;", k61.BOOLEAN.j));
        }
        a = arrayList;
        ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((fu2) it2.next()).e);
        }
        b = arrayList2;
        ArrayList arrayList3 = a;
        ArrayList arrayList4 = new ArrayList(ws.T(arrayList3));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((fu2) it3.next()).b.b());
        }
        String concat = "java/util/".concat("Collection");
        k61 k61Var = k61.BOOLEAN;
        String str = k61Var.j;
        String str2 = k61Var.j;
        fu2 e2 = js1.e(concat, "contains", "Ljava/lang/Object;", str);
        iu2 iu2Var = iu2.k;
        Pair pair = new Pair(e2, iu2Var);
        Pair pair2 = new Pair(js1.e("java/util/".concat("Collection"), "remove", "Ljava/lang/Object;", str2), iu2Var);
        Pair pair3 = new Pair(js1.e("java/util/".concat("Map"), "containsKey", "Ljava/lang/Object;", str2), iu2Var);
        Pair pair4 = new Pair(js1.e("java/util/".concat("Map"), "containsValue", "Ljava/lang/Object;", str2), iu2Var);
        Pair pair5 = new Pair(js1.e("java/util/".concat("Map"), "remove", "Ljava/lang/Object;Ljava/lang/Object;", str2), iu2Var);
        Pair pair6 = new Pair(js1.e("java/util/".concat("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), iu2.l);
        fu2 e3 = js1.e("java/util/".concat("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        iu2 iu2Var2 = iu2.i;
        Pair pair7 = new Pair(e3, iu2Var2);
        Pair pair8 = new Pair(js1.e("java/util/".concat("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), iu2Var2);
        String concat2 = "java/util/".concat("List");
        k61 k61Var2 = k61.INT;
        fu2 e4 = js1.e(concat2, "indexOf", "Ljava/lang/Object;", k61Var2.j);
        iu2 iu2Var3 = iu2.j;
        Map n0 = tj1.n0(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair(e4, iu2Var3), new Pair(js1.e("java/util/".concat("List"), "lastIndexOf", "Ljava/lang/Object;", k61Var2.j), iu2Var3));
        c = n0;
        LinkedHashMap linkedHashMap = new LinkedHashMap(uj1.j0(n0.size()));
        for (Map.Entry entry : n0.entrySet()) {
            linkedHashMap.put(((fu2) entry.getKey()).e, entry.getValue());
        }
        d = linkedHashMap;
        LinkedHashSet o0 = mq2.o0(c.keySet(), a);
        ArrayList arrayList5 = new ArrayList(ws.T(o0));
        Iterator it4 = o0.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((fu2) it4.next()).b);
        }
        e = us.K0(arrayList5);
        ArrayList arrayList6 = new ArrayList(ws.T(o0));
        Iterator it5 = o0.iterator();
        while (it5.hasNext()) {
            arrayList6.add(((fu2) it5.next()).e);
        }
        f = us.K0(arrayList6);
        k61 k61Var3 = k61.INT;
        String str3 = k61Var3.j;
        String str4 = k61Var3.j;
        fu2 e5 = js1.e("java/util/List", "removeAt", str3, "Ljava/lang/Object;");
        g = e5;
        Map n02 = tj1.n0(new Pair(js1.e("java/lang/".concat("Number"), "toByte", "", k61.BYTE.j), gp1.e("byteValue")), new Pair(js1.e("java/lang/".concat("Number"), "toShort", "", k61.SHORT.j), gp1.e("shortValue")), new Pair(js1.e("java/lang/".concat("Number"), "toInt", "", str4), gp1.e("intValue")), new Pair(js1.e("java/lang/".concat("Number"), "toLong", "", k61.LONG.j), gp1.e("longValue")), new Pair(js1.e("java/lang/".concat("Number"), "toFloat", "", k61.FLOAT.j), gp1.e("floatValue")), new Pair(js1.e("java/lang/".concat("Number"), "toDouble", "", k61.DOUBLE.j), gp1.e("doubleValue")), new Pair(e5, gp1.e("remove")), new Pair(js1.e("java/lang/".concat("CharSequence"), "get", str4, k61.CHAR.j), gp1.e("charAt")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicInteger"), "load", "", "I"), gp1.e("get")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicInteger"), "store", "I", "V"), gp1.e("set")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicInteger"), "exchange", "I", "I"), gp1.e("getAndSet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicInteger"), "fetchAndAdd", "I", "I"), gp1.e("getAndAdd")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicInteger"), "addAndFetch", "I", "I"), gp1.e("addAndGet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicLong"), "load", "", "J"), gp1.e("get")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicLong"), "store", "J", "V"), gp1.e("set")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicLong"), "exchange", "J", "J"), gp1.e("getAndSet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicLong"), "fetchAndAdd", "J", "J"), gp1.e("getAndAdd")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicLong"), "addAndFetch", "J", "J"), gp1.e("addAndGet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicBoolean"), "load", "", "Z"), gp1.e("get")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicBoolean"), "store", "Z", "V"), gp1.e("set")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicBoolean"), "exchange", "Z", "Z"), gp1.e("getAndSet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicReference"), "load", "", "Ljava/lang/Object;"), gp1.e("get")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicReference"), "store", "Ljava/lang/Object;", "V"), gp1.e("set")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicReference"), "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), gp1.e("getAndSet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "loadAt", "I", "I"), gp1.e("get")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "storeAt", "II", "V"), gp1.e("set")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "exchangeAt", "II", "I"), gp1.e("getAndSet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "compareAndSetAt", "III", "Z"), gp1.e("compareAndSet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "fetchAndAddAt", "II", "I"), gp1.e("getAndAdd")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicIntegerArray"), "addAndFetchAt", "II", "I"), gp1.e("addAndGet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "loadAt", "I", "J"), gp1.e("get")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "storeAt", "IJ", "V"), gp1.e("set")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "exchangeAt", "IJ", "J"), gp1.e("getAndSet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "compareAndSetAt", "IJJ", "Z"), gp1.e("compareAndSet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "fetchAndAddAt", "IJ", "J"), gp1.e("getAndAdd")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicLongArray"), "addAndFetchAt", "IJ", "J"), gp1.e("addAndGet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "loadAt", "I", "Ljava/lang/Object;"), gp1.e("get")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "storeAt", "ILjava/lang/Object;", "V"), gp1.e("set")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), gp1.e("getAndSet")), new Pair(js1.e("java/util/concurrent/atomic/".concat("AtomicReferenceArray"), "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), gp1.e("compareAndSet")));
        h = n02;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(uj1.j0(n02.size()));
        for (Map.Entry entry2 : n02.entrySet()) {
            linkedHashMap2.put(((fu2) entry2.getKey()).e, entry2.getValue());
        }
        i = linkedHashMap2;
        Map map = h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            fu2 fu2Var = (fu2) entry3.getKey();
            gp1 gp1Var = (gp1) entry3.getValue();
            String str5 = fu2Var.a;
            String str6 = fu2Var.c;
            String str7 = fu2Var.d;
            gp1Var.getClass();
            linkedHashSet.add(str5 + '.' + (gp1Var + '(' + str6 + ')' + str7));
        }
        Set keySet = h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it6 = keySet.iterator();
        while (it6.hasNext()) {
            hashSet.add(((fu2) it6.next()).b);
        }
        j = hashSet;
        Set<Map.Entry> entrySet = h.entrySet();
        ArrayList arrayList7 = new ArrayList(ws.T(entrySet));
        for (Map.Entry entry4 : entrySet) {
            arrayList7.add(new Pair(((fu2) entry4.getKey()).b, entry4.getValue()));
        }
        int j0 = uj1.j0(ws.T(arrayList7));
        if (j0 < 16) {
            j0 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(j0);
        Iterator it7 = arrayList7.iterator();
        while (it7.hasNext()) {
            Pair pair9 = (Pair) it7.next();
            linkedHashMap3.put((gp1) pair9.i, (gp1) pair9.h);
        }
        k = linkedHashMap3;
    }
}
