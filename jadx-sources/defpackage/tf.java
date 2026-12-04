package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class tf {
    public static final iz0 m;
    public static final Object n;
    public final xy0 a;
    public final String b;
    public final qz1 c;
    public final Object d;
    public final wy0 e;
    public final HashMap f;
    public boolean g;
    public hz1 h;
    public boolean i;
    public boolean j;
    public final ArrayList k;
    public final ty0 l;

    static {
        int i = iz0.h;
        HashSet hashSet = new HashSet(2);
        Collections.addAll(hashSet, "id", "uri_source");
        m = new iz0(hashSet);
        n = new Object();
    }

    public tf(xy0 xy0Var, String str, String str2, HashMap hashMap, qz1 qz1Var, Object obj, wy0 wy0Var, boolean z, boolean z2, hz1 hz1Var, ty0 ty0Var) {
        this.a = xy0Var;
        this.b = str;
        HashMap hashMap2 = new HashMap();
        this.f = hashMap2;
        hashMap2.put("id", str);
        hashMap2.put("uri_source", xy0Var == null ? "null-request" : xy0Var.b);
        i(hashMap);
        this.c = qz1Var;
        this.d = obj == null ? n : obj;
        this.e = wy0Var;
        this.g = z;
        this.h = hz1Var;
        this.i = z2;
        this.j = false;
        this.k = new ArrayList();
        this.l = ty0Var;
    }

    public tf(xy0 xy0Var, String str, qz1 qz1Var, Object obj, wy0 wy0Var, boolean z, boolean z2, hz1 hz1Var, ty0 ty0Var) {
        this(xy0Var, str, null, null, qz1Var, obj, wy0Var, z, z2, hz1Var, ty0Var);
    }

    public static void b(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((uf) it.next()).b();
        }
    }

    public static void c(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((uf) it.next()).c();
        }
    }

    public static void d(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((uf) it.next()).d();
        }
    }

    public final void a(uf ufVar) {
        boolean z;
        synchronized (this) {
            this.k.add(ufVar);
            z = this.j;
        }
        if (z) {
            ufVar.a();
        }
    }

    public final void e() {
        ArrayList arrayList;
        synchronized (this) {
            if (this.j) {
                arrayList = null;
            } else {
                this.j = true;
                arrayList = new ArrayList(this.k);
            }
        }
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((uf) it.next()).a();
        }
    }

    public final synchronized boolean f() {
        return this.i;
    }

    public final synchronized boolean g() {
        return this.g;
    }

    public final void h(String str, Object obj) {
        if (m.contains(str)) {
            return;
        }
        this.f.put(str, obj);
    }

    public final void i(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            h((String) entry.getKey(), entry.getValue());
        }
    }

    public final void j(String str, String str2) {
        HashMap hashMap = this.f;
        hashMap.put("origin", str);
        hashMap.put("origin_sub", str2);
    }
}
