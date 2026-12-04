package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v63 {
    public final LinkedHashMap a;

    public v63(LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
    }

    public final v63 a() {
        LinkedHashMap linkedHashMap = this.a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(uj1.j0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            k41 k41Var = (k41) entry.getValue();
            linkedHashMap2.put(key, new k41(k41Var.a, k41Var.b, k41Var.c, true));
        }
        return new v63(linkedHashMap2);
    }
}
