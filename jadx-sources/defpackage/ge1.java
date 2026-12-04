package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ge1 extends ne1 {
    public final pg2 n;
    public final ae1 o;
    public final ph1 p;
    public final ji0 q;

    public ge1(l lVar, pg2 pg2Var, ae1 ae1Var) {
        super(lVar, null);
        this.n = pg2Var;
        this.o = ae1Var;
        sh1 sh1Var = ((v31) lVar.i).a;
        d1 d1Var = new d1(lVar, this, 15, false);
        sh1Var.getClass();
        this.p = new ph1(sh1Var, d1Var);
        this.q = sh1Var.c(new w0(this, 8, lVar));
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        return v(gp1Var, null);
    }

    @Override // defpackage.ke1, defpackage.tl1, defpackage.sl1
    public final Collection c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        return zc0.h;
    }

    @Override // defpackage.ke1, defpackage.tl1, defpackage.sl1
    public final Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        if (!j40Var.a(j40.l | j40.e)) {
            return zc0.h;
        }
        Iterable iterable = (Iterable) this.d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            k00 k00Var = (k00) obj;
            if (k00Var instanceof rn1) {
                gp1 name = ((rn1) k00Var).getName();
                name.getClass();
                if (((Boolean) function1.invoke(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.ke1
    public final Set h(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        if (!j40Var.a(j40.e)) {
            return dd0.h;
        }
        Set set = (Set) this.p.invoke();
        if (set == null) {
            this.n.getClass();
            return new LinkedHashSet();
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(gp1.e((String) it.next()));
        }
        return hashSet;
    }

    @Override // defpackage.ke1
    public final Set i(j40 j40Var, cb1 cb1Var) {
        j40Var.getClass();
        return dd0.h;
    }

    @Override // defpackage.ke1
    public final q00 k() {
        return p00.a;
    }

    @Override // defpackage.ke1
    public final void m(LinkedHashSet linkedHashSet, gp1 gp1Var) {
        gp1Var.getClass();
    }

    @Override // defpackage.ke1
    public final Set o(j40 j40Var) {
        j40Var.getClass();
        return dd0.h;
    }

    @Override // defpackage.ke1
    public final k00 q() {
        return this.o;
    }

    public final rn1 v(gp1 gp1Var, eg2 eg2Var) {
        gp1 gp1Var2 = lu2.a;
        gp1Var.getClass();
        String b = gp1Var.b();
        b.getClass();
        if (b.length() <= 0 || gp1Var.i) {
            return null;
        }
        Set set = (Set) this.p.invoke();
        if (eg2Var == null && set != null && !set.contains(gp1Var.b())) {
            return null;
        }
        return (rn1) this.q.invoke(new ce1(gp1Var, eg2Var));
    }
}
