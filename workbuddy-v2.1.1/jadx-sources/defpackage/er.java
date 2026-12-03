package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class er {
    public static final er b = new er(0);
    public static final er c = new er(1);
    public static final er d = new er(2);
    public final /* synthetic */ int a;

    public /* synthetic */ er(int i) {
        this.a = i;
    }

    public static String a(cr crVar) {
        String str;
        gp1 name = crVar.getName();
        name.getClass();
        String g0 = aq1.g0(name);
        if (!(crVar instanceof h73)) {
            k00 i = crVar.i();
            i.getClass();
            if (i instanceof rn1) {
                str = a((cr) i);
            } else if (i instanceof zv1) {
                yo0 yo0Var = ((aw1) ((zv1) i)).l.a;
                yo0Var.getClass();
                str = aq1.h0(yo0.e(yo0Var));
            } else {
                str = null;
            }
            if (str != null && !str.equals("")) {
                return str + '.' + g0;
            }
        }
        return g0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [cr, k00] */
    /* JADX WARN: Type inference failed for: r2v2, types: [k00] */
    /* JADX WARN: Type inference failed for: r2v3, types: [k00] */
    public final String b(cr crVar, m40 m40Var) {
        switch (this.a) {
            case 0:
                if (crVar instanceof h73) {
                    gp1 name = ((h73) crVar).getName();
                    name.getClass();
                    return m40Var.O(name, false);
                }
                yo0 g = r40.g(crVar);
                g.getClass();
                return m40Var.o(aq1.h0(yo0.e(g)));
            case 1:
                if (crVar instanceof h73) {
                    gp1 name2 = ((h73) crVar).getName();
                    name2.getClass();
                    return m40Var.O(name2, false);
                }
                ArrayList arrayList = new ArrayList();
                do {
                    arrayList.add(crVar.getName());
                    crVar = crVar.i();
                } while (crVar instanceof rn1);
                return aq1.h0(new pj2(arrayList));
            default:
                return a(crVar);
        }
    }
}
