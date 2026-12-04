package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ky2 extends tl1 {
    public final vn1 b;
    public final xo0 c;

    public ky2(vn1 vn1Var, xo0 xo0Var) {
        vn1Var.getClass();
        xo0Var.getClass();
        this.b = vn1Var;
        this.c = xo0Var;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        if (j40Var.a(j40.h)) {
            xo0 xo0Var = this.c;
            if (!xo0Var.a.c() || !j40Var.a.contains(g40.a)) {
                vn1 vn1Var = this.b;
                Collection f = vn1Var.f(xo0Var, function1);
                ArrayList arrayList = new ArrayList(f.size());
                Iterator it = f.iterator();
                while (it.hasNext()) {
                    gp1 f2 = ((xo0) it.next()).a.f();
                    if (((Boolean) function1.invoke(f2)).booleanValue()) {
                        re1 re1Var = null;
                        if (!f2.i) {
                            re1 Q = vn1Var.Q(xo0Var.a(f2));
                            if (!((Boolean) pa3.N(Q.m, re1.o[1])).booleanValue()) {
                                re1Var = Q;
                            }
                        }
                        if (re1Var != null) {
                            arrayList.add(re1Var);
                        }
                    }
                }
                return arrayList;
            }
        }
        return zc0.h;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set g() {
        return dd0.h;
    }

    public final String toString() {
        return "subpackages of " + this.c + " from " + this.b;
    }
}
