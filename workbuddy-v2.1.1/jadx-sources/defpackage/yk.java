package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yk implements hq {
    public final sh1 a;
    public final vn1 b;

    public yk(sh1 sh1Var, wn1 wn1Var) {
        wn1Var.getClass();
        this.a = sh1Var;
        this.b = wn1Var;
    }

    @Override // defpackage.hq
    public final Collection a(xo0 xo0Var) {
        xo0Var.getClass();
        return dd0.h;
    }

    @Override // defpackage.hq
    public final rn1 b(lq lqVar) {
        xo0 xo0Var;
        xs0 a;
        lqVar.getClass();
        if (!lqVar.c && !lqVar.g()) {
            String str = lqVar.b.a.a;
            if (yx2.F0(str, "Function") && (a = ys0.c.a((xo0Var = lqVar.a), str)) != null) {
                ws0 ws0Var = a.a;
                int i = a.b;
                List list = (List) pa3.N(this.b.Q(xo0Var).l, re1.o[0]);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof fl) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                if (us.k0(arrayList2) == null) {
                    return new is0(this.a, (fl) us.i0(arrayList), ws0Var, i);
                }
                ya.a();
            }
        }
        return null;
    }

    @Override // defpackage.hq
    public final boolean c(xo0 xo0Var, gp1 gp1Var) {
        xo0Var.getClass();
        gp1Var.getClass();
        String b = gp1Var.b();
        b.getClass();
        return (gy2.D0(b, "Function", false) || gy2.D0(b, "KFunction", false) || gy2.D0(b, "SuspendFunction", false) || gy2.D0(b, "KSuspendFunction", false)) && ys0.c.a(xo0Var, b) != null;
    }
}
