package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ca3 {
    public static final Set a;
    public static final HashMap b;
    public static final HashMap c;
    public static final LinkedHashSet d;

    static {
        ba3[] values = ba3.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (ba3 ba3Var : values) {
            arrayList.add(ba3Var.i);
        }
        a = us.K0(arrayList);
        aa3[] values2 = aa3.values();
        ArrayList arrayList2 = new ArrayList(values2.length);
        for (aa3 aa3Var : values2) {
            arrayList2.add(aa3Var.h);
        }
        us.K0(arrayList2);
        b = new HashMap();
        c = new HashMap();
        tj1.m0(new Pair(aa3.UBYTEARRAY, gp1.e("ubyteArrayOf")), new Pair(aa3.USHORTARRAY, gp1.e("ushortArrayOf")), new Pair(aa3.UINTARRAY, gp1.e("uintArrayOf")), new Pair(aa3.ULONGARRAY, gp1.e("ulongArrayOf")));
        ba3[] values3 = ba3.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (ba3 ba3Var2 : values3) {
            linkedHashSet.add(ba3Var2.j.f());
        }
        d = linkedHashSet;
        for (ba3 ba3Var3 : ba3.values()) {
            HashMap hashMap = b;
            lq lqVar = ba3Var3.j;
            lq lqVar2 = ba3Var3.h;
            hashMap.put(lqVar, lqVar2);
            c.put(lqVar2, ba3Var3.j);
        }
    }

    public static final boolean a(ed1 ed1Var) {
        cr c2;
        if (u73.l(ed1Var) || (c2 = ed1Var.h0().c()) == null) {
            return false;
        }
        k00 i = c2.i();
        return (i instanceof zv1) && a21.h(((aw1) ((zv1) i)).l, ax2.l) && a.contains(c2.getName());
    }
}
