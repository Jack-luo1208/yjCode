package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class dz2 {
    public static final zo1 a;

    static {
        he0 he0Var = he0.a;
        bd0 bd0Var = new bd0(he0.b, ax2.f, 0);
        gp1 f = ax2.g.a.f();
        kh1 kh1Var = sh1.e;
        zo1 zo1Var = new zo1(bd0Var, f, kh1Var);
        zo1Var.o = pn1.l;
        u40 u40Var = v40.e;
        if (u40Var == null) {
            zo1.u0(9);
            throw null;
        }
        zo1Var.p = u40Var;
        List w = zk2.w(i73.L0(zo1Var, ib3.k, gp1.e("T"), 0, kh1Var));
        if (zo1Var.r != null) {
            ka1.h("Type parameters are already set for ", zo1Var.getName());
            return;
        }
        ArrayList arrayList = new ArrayList(w);
        zo1Var.r = arrayList;
        zo1Var.q = new tq(zo1Var, arrayList, zo1Var.s, zo1Var.t);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            zo1.u0(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((bq) ((ms0) it.next())).n = zo1Var.J();
        }
        a = zo1Var;
    }
}
