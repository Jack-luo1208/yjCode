package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e01 extends tl1 {
    public final sl1 b;

    public e01(sl1 sl1Var) {
        sl1Var.getClass();
        this.b = sl1Var;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        cr a = this.b.a(gp1Var, hs1Var);
        if (a != null) {
            rn1 rn1Var = a instanceof rn1 ? (rn1) a : null;
            if (rn1Var != null) {
                return rn1Var;
            }
            if (a instanceof u50) {
                return (u50) a;
            }
        }
        return null;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set d() {
        return this.b.d();
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set e() {
        return this.b.e();
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        int i = j40.l & j40Var.b;
        j40 j40Var2 = i == 0 ? null : new j40(i, j40Var.a);
        if (j40Var2 == null) {
            return zc0.h;
        }
        Collection f = this.b.f(j40Var2, function1);
        ArrayList arrayList = new ArrayList();
        for (Object obj : f) {
            if (obj instanceof dr) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set g() {
        return this.b.g();
    }

    public final String toString() {
        return "Classes from " + this.b;
    }
}
