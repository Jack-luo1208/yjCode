package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xx1 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final HashMap e;
    public final HashMap f;
    public final HashMap g;
    public final HashMap h;
    public final HashSet i;

    public xx1(int i, int i2, int i3, int i4, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, HashMap hashMap4, HashSet hashSet) {
        hashSet.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = hashMap;
        this.f = hashMap2;
        this.g = hashMap3;
        this.h = hashMap4;
        this.i = new HashSet(hashSet);
    }

    public final ArrayList a() {
        Object obj = this.f.get(Integer.valueOf(this.b));
        if (obj == null) {
            w82.r("Required value was null.");
            return null;
        }
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList = new ArrayList(ws.T(iterable));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((o43) it.next()).a));
        }
        return arrayList;
    }
}
