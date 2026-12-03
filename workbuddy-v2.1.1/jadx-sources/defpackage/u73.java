package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class u73 {
    public static final ee0 a = he0.c(ge0.s, new String[0]);
    public static final ee0 b = he0.c(ge0.p, new String[0]);
    public static final t73 c = new t73("NO_EXPECTED_TYPE");
    public static final t73 d = new t73("UNIT_EXPECTED_TYPE");

    /* JADX WARN: Removed duplicated region for block: B:107:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ba A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r27) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u73.a(int):void");
    }

    public static boolean b(ed1 ed1Var) {
        if (ed1Var == null) {
            a(28);
            throw null;
        }
        if (ed1Var.k0()) {
            return true;
        }
        return (ed1Var.m0() instanceof wl0) && b(((wl0) ed1Var.m0()).j);
    }

    public static boolean c(ed1 ed1Var, Function1 function1, ft2 ft2Var) {
        if (ed1Var == null) {
            return false;
        }
        ea3 m0 = ed1Var.m0();
        if (l(ed1Var)) {
            return ((Boolean) function1.invoke(m0)).booleanValue();
        }
        if (ft2Var != null && ft2Var.contains(ed1Var)) {
            return false;
        }
        if (((Boolean) function1.invoke(m0)).booleanValue()) {
            return true;
        }
        if (ft2Var == null) {
            int i = ft2.j;
            ft2Var = jo0.f();
        }
        ft2Var.add(ed1Var);
        wl0 wl0Var = m0 instanceof wl0 ? (wl0) m0 : null;
        if (wl0Var != null && (c(wl0Var.i, function1, ft2Var) || c(wl0Var.j, function1, ft2Var))) {
            return true;
        }
        if ((m0 instanceof m30) && c(((m30) m0).i, function1, ft2Var)) {
            return true;
        }
        k63 h0 = ed1Var.h0();
        if (h0 instanceof w11) {
            Iterator it = ((w11) h0).b.iterator();
            while (it.hasNext()) {
                if (c((ed1) it.next(), function1, ft2Var)) {
                    return true;
                }
            }
            return false;
        }
        for (m73 m73Var : ed1Var.d0()) {
            if (!m73Var.c() && c(m73Var.b(), function1, ft2Var)) {
                return true;
            }
        }
        return false;
    }

    public static List d(List list) {
        if (list == null) {
            a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new cx2(((h73) it.next()).J()));
        }
        return us.G0(arrayList);
    }

    public static boolean e(ed1 ed1Var) {
        if (ed1Var == null) {
            a(27);
            throw null;
        }
        if (!ed1Var.k0() && (!(ed1Var.m0() instanceof wl0) || !e(((wl0) ed1Var.m0()).j))) {
            if (!(ed1Var.m0() instanceof m30)) {
                if (f(ed1Var)) {
                    if (!(ed1Var.h0().c() instanceof rn1)) {
                        r73 d2 = r73.d(ed1Var);
                        Collection<ed1> d3 = ed1Var.h0().d();
                        ArrayList arrayList = new ArrayList(d3.size());
                        for (ed1 ed1Var2 : d3) {
                            if (ed1Var2 == null) {
                                a(21);
                                throw null;
                            }
                            ed1 h = d2.h(ed1Var2, ib3.j);
                            ed1 h2 = h != null ? h(h, ed1Var.k0()) : null;
                            if (h2 != null) {
                                arrayList.add(h2);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (e((ed1) it.next())) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
                k63 h0 = ed1Var.h0();
                if (h0 instanceof w11) {
                    Iterator it2 = ((w11) h0).b.iterator();
                    while (it2.hasNext()) {
                        if (e((ed1) it2.next())) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean f(ed1 ed1Var) {
        if (ed1Var == null) {
            a(60);
            throw null;
        }
        if ((ed1Var.h0().c() instanceof h73 ? (h73) ed1Var.h0().c() : null) != null) {
            return true;
        }
        ed1Var.h0();
        return false;
    }

    public static ea3 g(ed1 ed1Var, boolean z) {
        if (ed1Var == null) {
            a(3);
            throw null;
        }
        ea3 n0 = ed1Var.m0().n0(z);
        if (n0 != null) {
            return n0;
        }
        a(4);
        throw null;
    }

    public static ed1 h(ed1 ed1Var, boolean z) {
        if (ed1Var != null) {
            return z ? g(ed1Var, true) : ed1Var;
        }
        a(8);
        throw null;
    }

    public static ks2 i(ks2 ks2Var, boolean z) {
        if (ks2Var == null) {
            a(5);
            throw null;
        }
        if (!z) {
            return ks2Var;
        }
        ks2 n0 = ks2Var.n0(true);
        if (n0 != null) {
            return n0;
        }
        a(6);
        throw null;
    }

    public static cx2 j(h73 h73Var) {
        if (h73Var != null) {
            return new cx2(h73Var);
        }
        a(45);
        throw null;
    }

    public static m73 k(h73 h73Var, h41 h41Var) {
        if (h73Var != null) {
            return h41Var.a == s73.h ? new cx2(f73.a0(h73Var)) : new cx2(h73Var);
        }
        a(46);
        throw null;
    }

    public static boolean l(ed1 ed1Var) {
        if (ed1Var != null) {
            return ed1Var == c || ed1Var == d;
        }
        a(0);
        throw null;
    }
}
