package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* loaded from: classes.dex */
public abstract class tj1 extends uj1 {
    public static Object l0(Map map, Object obj) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static HashMap m0(Pair... pairArr) {
        HashMap hashMap = new HashMap(uj1.j0(pairArr.length));
        q0(hashMap, pairArr);
        return hashMap;
    }

    public static Map n0(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return ad0.h;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(uj1.j0(pairArr.length));
        q0(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static LinkedHashMap o0(Pair... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(uj1.j0(pairArr.length));
        q0(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static LinkedHashMap p0(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void q0(HashMap hashMap, Pair[] pairArr) {
        for (Pair pair : pairArr) {
            hashMap.put(pair.h, pair.i);
        }
    }

    public static List r0(Map map) {
        map.getClass();
        int size = map.size();
        zc0 zc0Var = zc0.h;
        if (size == 0) {
            return zc0Var;
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return zc0Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return zk2.w(new Pair(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new Pair(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }

    public static Map s0(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return ad0.h;
        }
        if (size == 1) {
            return uj1.k0((Pair) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(uj1.j0(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.h, pair.i);
        }
        return linkedHashMap;
    }

    public static Map t0(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        int size = linkedHashMap.size();
        if (size == 0) {
            return ad0.h;
        }
        if (size != 1) {
            return new LinkedHashMap(linkedHashMap);
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        singletonMap.getClass();
        return singletonMap;
    }
}
