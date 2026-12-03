package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jd1 {
    public static final jd1 a = new jd1();

    /* JADX WARN: Multi-variable type inference failed */
    public static ks2 b(ks2 ks2Var) {
        ed1 b;
        k63 h0 = ks2Var.h0();
        h73 h73Var = null;
        if (h0 instanceof bo) {
            bo boVar = (bo) h0;
            m73 m73Var = boVar.a;
            m73 m73Var2 = m73Var.a() == ib3.k ? m73Var : null;
            ea3 m0 = (m73Var2 == null || (b = m73Var2.b()) == null) ? null : b.m0();
            if (boVar.b == null) {
                Collection d = boVar.d();
                ArrayList arrayList = new ArrayList(ws.T(d));
                Iterator it = d.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ed1) it.next()).m0());
                }
                boVar.b = new cs1(m73Var, new b50(arrayList, 1), h73Var, 8);
            }
            cs1 cs1Var = boVar.b;
            cs1Var.getClass();
            return new bs1(xn.h, cs1Var, m0, ks2Var.e0(), ks2Var.k0(), 32);
        }
        if (!(h0 instanceof w11) || !ks2Var.k0()) {
            return ks2Var;
        }
        w11 w11Var = (w11) h0;
        LinkedHashSet linkedHashSet = w11Var.b;
        ArrayList arrayList2 = new ArrayList(ws.T(linkedHashSet));
        Iterator it2 = linkedHashSet.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            arrayList2.add(ij.C((ed1) it2.next()));
            z = true;
        }
        if (z) {
            ed1 ed1Var = w11Var.a;
            ea3 C = ed1Var != null ? ij.C(ed1Var) : null;
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            w11 w11Var2 = new w11(linkedHashSet2);
            w11Var2.a = C;
            h73Var = w11Var2;
        }
        if (h73Var != null) {
            w11Var = h73Var;
        }
        return w11Var.e();
    }

    public final ea3 a(id1 id1Var) {
        ea3 r;
        id1Var.getClass();
        if (!(id1Var instanceof ed1)) {
            ya.i("Failed requirement.");
            return null;
        }
        ea3 m0 = ((ed1) id1Var).m0();
        if (m0 instanceof ks2) {
            r = b((ks2) m0);
        } else {
            if (!(m0 instanceof wl0)) {
                ka1.a();
                return null;
            }
            wl0 wl0Var = (wl0) m0;
            ks2 ks2Var = wl0Var.j;
            ks2 ks2Var2 = wl0Var.i;
            ks2 b = b(ks2Var2);
            ks2 b2 = b(ks2Var);
            r = (b == ks2Var2 && b2 == ks2Var) ? m0 : m83.r(b, b2);
        }
        dl dlVar = new dl(1, this, jd1.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0, 4);
        ed1 H = f00.H(m0);
        return f00.r0(r, H != null ? (ed1) dlVar.invoke(H) : null);
    }
}
