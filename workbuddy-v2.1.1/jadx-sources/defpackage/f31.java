package defpackage;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class f31 {
    public static final Map a = tj1.n0(new Pair("PACKAGE", EnumSet.noneOf(dd1.class)), new Pair("TYPE", EnumSet.of(dd1.v, dd1.H)), new Pair("ANNOTATION_TYPE", EnumSet.of(dd1.w)), new Pair("TYPE_PARAMETER", EnumSet.of(dd1.x)), new Pair("FIELD", EnumSet.of(dd1.z)), new Pair("LOCAL_VARIABLE", EnumSet.of(dd1.A)), new Pair("PARAMETER", EnumSet.of(dd1.B)), new Pair("CONSTRUCTOR", EnumSet.of(dd1.C)), new Pair("METHOD", EnumSet.of(dd1.D, dd1.E, dd1.F)), new Pair("TYPE_USE", EnumSet.of(dd1.G)));
    public static final Map b = tj1.n0(new Pair("RUNTIME", cd1.h), new Pair("CLASS", cd1.i), new Pair("SOURCE", cd1.j));

    public static lc a(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof kg2) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) a.get(gp1.e(((kg2) it.next()).b.name()).b());
            if (iterable == null) {
                iterable = dd0.h;
            }
            at.W(arrayList2, iterable);
        }
        ArrayList arrayList3 = new ArrayList(ws.T(arrayList2));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            dd1 dd1Var = (dd1) it2.next();
            xo0 xo0Var = zw2.u;
            xo0Var.getClass();
            arrayList3.add(new sd0(new lq(xo0Var.b(), xo0Var.a.f()), gp1.e(dd1Var.name())));
        }
        return new lc(arrayList3, k6.G);
    }
}
