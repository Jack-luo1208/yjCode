package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class tl1 implements sl1 {
    @Override // defpackage.sl1
    public cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        return null;
    }

    @Override // defpackage.sl1
    public Collection b(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        return zc0.h;
    }

    @Override // defpackage.sl1
    public Collection c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        return zc0.h;
    }

    @Override // defpackage.sl1
    public Set d() {
        Collection f = f(j40.p, k6.D);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : f) {
            if (obj instanceof gs2) {
                gp1 name = ((gs2) obj).getName();
                name.getClass();
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // defpackage.sl1
    public Set e() {
        Collection f = f(j40.q, k6.D);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : f) {
            if (obj instanceof gs2) {
                gp1 name = ((gs2) obj).getName();
                name.getClass();
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // defpackage.sl1
    public Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        return zc0.h;
    }

    @Override // defpackage.sl1
    public Set g() {
        return null;
    }
}
