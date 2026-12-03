package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j61 implements sl1 {
    public static final /* synthetic */ v91[] f = {ah2.a.f(new v02(j61.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};
    public final l b;
    public final ae1 c;
    public final ge1 d;
    public final qh1 e;

    public j61(l lVar, pg2 pg2Var, ae1 ae1Var) {
        this.b = lVar;
        this.c = ae1Var;
        this.d = new ge1(lVar, pg2Var, ae1Var);
        sh1 sh1Var = ((v31) lVar.i).a;
        y0 y0Var = new y0(19, this);
        sh1Var.getClass();
        this.e = new qh1(sh1Var, y0Var);
    }

    @Override // defpackage.sl1
    public final cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        i(gp1Var, hs1Var);
        ge1 ge1Var = this.d;
        ge1Var.getClass();
        cr crVar = null;
        rn1 v = ge1Var.v(gp1Var, null);
        if (v != null) {
            return v;
        }
        for (sl1 sl1Var : h()) {
            cr a = sl1Var.a(gp1Var, hs1Var);
            if (a != null) {
                if (!(a instanceof dr) || !((il1) a).O()) {
                    return a;
                }
                if (crVar == null) {
                    crVar = a;
                }
            }
        }
        return crVar;
    }

    @Override // defpackage.sl1
    public final Collection b(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        i(gp1Var, hs1Var);
        sl1[] h = h();
        Collection b = this.d.b(gp1Var, hs1Var);
        for (sl1 sl1Var : h) {
            b = a21.r(b, sl1Var.b(gp1Var, hs1Var));
        }
        return b == null ? dd0.h : b;
    }

    @Override // defpackage.sl1
    public final Collection c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        i(gp1Var, hs1Var);
        sl1[] h = h();
        this.d.getClass();
        Collection collection = zc0.h;
        for (sl1 sl1Var : h) {
            collection = a21.r(collection, sl1Var.c(gp1Var, hs1Var));
        }
        return collection == null ? dd0.h : collection;
    }

    @Override // defpackage.sl1
    public final Set d() {
        sl1[] h = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (sl1 sl1Var : h) {
            at.W(linkedHashSet, sl1Var.d());
        }
        linkedHashSet.addAll(this.d.d());
        return linkedHashSet;
    }

    @Override // defpackage.sl1
    public final Set e() {
        sl1[] h = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (sl1 sl1Var : h) {
            at.W(linkedHashSet, sl1Var.e());
        }
        linkedHashSet.addAll(this.d.e());
        return linkedHashSet;
    }

    @Override // defpackage.sl1
    public final Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        sl1[] h = h();
        Collection f2 = this.d.f(j40Var, function1);
        for (sl1 sl1Var : h) {
            f2 = a21.r(f2, sl1Var.f(j40Var, function1));
        }
        return f2 == null ? dd0.h : f2;
    }

    @Override // defpackage.sl1
    public final Set g() {
        sl1[] h = h();
        h.getClass();
        HashSet s = bq1.s(h.length == 0 ? zc0.h : new oc(0, h));
        if (s == null) {
            return null;
        }
        s.addAll(this.d.g());
        return s;
    }

    public final sl1[] h() {
        return (sl1[]) pa3.N(this.e, f[0]);
    }

    public final void i(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        m83.T(((v31) this.b.i).n, hs1Var, this.c, gp1Var);
    }

    public final String toString() {
        return "scope for " + this.c;
    }
}
