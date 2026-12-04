package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class rt {
    public static final LinkedHashSet a;

    static {
        Set<gz1> set = gz1.l;
        ArrayList arrayList = new ArrayList(ws.T(set));
        for (gz1 gz1Var : set) {
            gz1Var.getClass();
            arrayList.add(ax2.l.a(gz1Var.h));
        }
        ArrayList v0 = us.v0(us.v0(us.v0(arrayList, zw2.f.g()), zw2.h.g()), zw2.j.g());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = v0.iterator();
        while (it.hasNext()) {
            xo0 xo0Var = (xo0) it.next();
            xo0Var.getClass();
            linkedHashSet.add(new lq(xo0Var.b(), xo0Var.a.f()));
        }
        a = linkedHashSet;
    }
}
