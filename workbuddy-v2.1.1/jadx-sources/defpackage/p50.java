package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p50 {
    public static final /* synthetic */ v91[] j;
    public final LinkedHashMap a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final nh1 d;
    public final nh1 e;
    public final ji0 f;
    public final qh1 g;
    public final qh1 h;
    public final /* synthetic */ q50 i;

    static {
        v02 v02Var = new v02(p50.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0);
        bh2 bh2Var = ah2.a;
        j = new v91[]{bh2Var.f(v02Var), st2.c(p50.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0, bh2Var)};
    }

    public p50(q50 q50Var, List list, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.i = q50Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            gp1 r = fr0.r((hp1) q50Var.b.b, ((y12) ((j0) obj)).m);
            Object obj2 = linkedHashMap.get(r);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(r, obj2);
            }
            ((List) obj2).add(obj);
        }
        this.a = a(linkedHashMap);
        q50 q50Var2 = this.i;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj3 : list2) {
            gp1 r2 = fr0.r((hp1) q50Var2.b.b, ((g22) ((j0) obj3)).m);
            Object obj4 = linkedHashMap2.get(r2);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap2.put(r2, obj4);
            }
            ((List) obj4).add(obj3);
        }
        this.b = a(linkedHashMap2);
        ((w40) this.i.b.a).c.getClass();
        q50 q50Var3 = this.i;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj5 : list3) {
            gp1 r3 = fr0.r((hp1) q50Var3.b.b, ((s22) ((j0) obj5)).l);
            Object obj6 = linkedHashMap3.get(r3);
            if (obj6 == null) {
                obj6 = new ArrayList();
                linkedHashMap3.put(r3, obj6);
            }
            ((List) obj6).add(obj5);
        }
        this.c = a(linkedHashMap3);
        int i = 0;
        this.d = ((w40) this.i.b.a).a.b(new n50(this, i));
        int i2 = 1;
        this.e = ((w40) this.i.b.a).a.b(new n50(this, i2));
        this.f = ((w40) this.i.b.a).a.c(new n50(this, 2));
        q50 q50Var4 = this.i;
        sh1 sh1Var = ((w40) q50Var4.b.a).a;
        o50 o50Var = new o50(this, q50Var4, i);
        sh1Var.getClass();
        this.g = new qh1(sh1Var, o50Var);
        q50 q50Var5 = this.i;
        sh1 sh1Var2 = ((w40) q50Var5.b.a).a;
        o50 o50Var2 = new o50(this, q50Var5, i2);
        sh1Var2.getClass();
        this.h = new qh1(sh1Var2, o50Var2);
    }

    public static LinkedHashMap a(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(uj1.j0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterable<j0> iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(ws.T(iterable));
            for (j0 j0Var : iterable) {
                int c = j0Var.c();
                int f = ms.f(c) + c;
                if (f > 4096) {
                    f = 4096;
                }
                ms j2 = ms.j(byteArrayOutputStream, f);
                j2.v(c);
                j0Var.f(j2);
                j2.k();
                arrayList.add(Unit.INSTANCE);
            }
            linkedHashMap2.put(key, byteArrayOutputStream.toByteArray());
        }
        return linkedHashMap2;
    }
}
