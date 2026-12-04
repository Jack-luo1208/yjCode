package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class eq implements q00 {
    public final eg2 a;
    public final Function1 b;
    public final j c;
    public final LinkedHashMap d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;

    public eq(eg2 eg2Var, Function1 function1) {
        eg2Var.getClass();
        this.a = eg2Var;
        this.b = function1;
        j jVar = new j(7, this);
        this.c = jVar;
        bl0 bl0Var = new bl0(new pc(1, eg2Var.d()), true, jVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        sa0 sa0Var = new sa0(bl0Var);
        while (sa0Var.hasNext()) {
            Object next = sa0Var.next();
            gp1 c = ((og2) next).c();
            Object obj = linkedHashMap.get(c);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(c, obj);
            }
            ((List) obj).add(next);
        }
        this.d = linkedHashMap;
        bl0 bl0Var2 = new bl0(new pc(1, this.a.b()), true, this.b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        sa0 sa0Var2 = new sa0(bl0Var2);
        while (sa0Var2.hasNext()) {
            Object next2 = sa0Var2.next();
            linkedHashMap2.put(((lg2) next2).c(), next2);
        }
        this.e = linkedHashMap2;
        ArrayList f = this.a.f();
        Function1 function12 = this.b;
        ArrayList arrayList = new ArrayList();
        Iterator it = f.iterator();
        while (it.hasNext()) {
            Object next3 = it.next();
            if (((Boolean) function12.invoke(next3)).booleanValue()) {
                arrayList.add(next3);
            }
        }
        int j0 = uj1.j0(ws.T(arrayList));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(j0 < 16 ? 16 : j0);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next4 = it2.next();
            linkedHashMap3.put(((rg2) next4).c(), next4);
        }
        this.f = linkedHashMap3;
    }

    @Override // defpackage.q00
    public final Collection a(gp1 gp1Var) {
        gp1Var.getClass();
        List list = (List) this.d.get(gp1Var);
        return list != null ? list : zc0.h;
    }

    @Override // defpackage.q00
    public final Set b() {
        bl0 bl0Var = new bl0(new pc(1, this.a.d()), true, this.c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        sa0 sa0Var = new sa0(bl0Var);
        while (sa0Var.hasNext()) {
            linkedHashSet.add(((og2) sa0Var.next()).c());
        }
        return linkedHashSet;
    }

    @Override // defpackage.q00
    public final lg2 c(gp1 gp1Var) {
        gp1Var.getClass();
        return (lg2) this.e.get(gp1Var);
    }

    @Override // defpackage.q00
    public final Set d() {
        return this.f.keySet();
    }

    @Override // defpackage.q00
    public final Set e() {
        bl0 bl0Var = new bl0(new pc(1, this.a.b()), true, this.b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        sa0 sa0Var = new sa0(bl0Var);
        while (sa0Var.hasNext()) {
            linkedHashSet.add(((lg2) sa0Var.next()).c());
        }
        return linkedHashSet;
    }

    @Override // defpackage.q00
    public final rg2 f(gp1 gp1Var) {
        gp1Var.getClass();
        return (rg2) this.f.get(gp1Var);
    }
}
