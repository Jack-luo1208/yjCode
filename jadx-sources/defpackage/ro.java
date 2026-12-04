package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ro implements sl1 {
    public final String b;
    public final sl1[] c;

    public ro(String str, sl1[] sl1VarArr) {
        this.b = str;
        this.c = sl1VarArr;
    }

    @Override // defpackage.sl1
    public final cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        cr crVar = null;
        for (sl1 sl1Var : this.c) {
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
        sl1[] sl1VarArr = this.c;
        int length = sl1VarArr.length;
        if (length == 0) {
            return zc0.h;
        }
        if (length == 1) {
            return sl1VarArr[0].b(gp1Var, hs1Var);
        }
        Collection collection = null;
        for (sl1 sl1Var : sl1VarArr) {
            collection = a21.r(collection, sl1Var.b(gp1Var, hs1Var));
        }
        return collection == null ? dd0.h : collection;
    }

    @Override // defpackage.sl1
    public final Collection c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        sl1[] sl1VarArr = this.c;
        int length = sl1VarArr.length;
        if (length == 0) {
            return zc0.h;
        }
        if (length == 1) {
            return sl1VarArr[0].c(gp1Var, hs1Var);
        }
        Collection collection = null;
        for (sl1 sl1Var : sl1VarArr) {
            collection = a21.r(collection, sl1Var.c(gp1Var, hs1Var));
        }
        return collection == null ? dd0.h : collection;
    }

    @Override // defpackage.sl1
    public final Set d() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (sl1 sl1Var : this.c) {
            at.W(linkedHashSet, sl1Var.d());
        }
        return linkedHashSet;
    }

    @Override // defpackage.sl1
    public final Set e() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (sl1 sl1Var : this.c) {
            at.W(linkedHashSet, sl1Var.e());
        }
        return linkedHashSet;
    }

    @Override // defpackage.sl1
    public final Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        sl1[] sl1VarArr = this.c;
        int length = sl1VarArr.length;
        if (length == 0) {
            return zc0.h;
        }
        if (length == 1) {
            return sl1VarArr[0].f(j40Var, function1);
        }
        Collection collection = null;
        for (sl1 sl1Var : sl1VarArr) {
            collection = a21.r(collection, sl1Var.f(j40Var, function1));
        }
        return collection == null ? dd0.h : collection;
    }

    @Override // defpackage.sl1
    public final Set g() {
        sl1[] sl1VarArr = this.c;
        sl1VarArr.getClass();
        return bq1.s(sl1VarArr.length == 0 ? zc0.h : new oc(0, sl1VarArr));
    }

    public final String toString() {
        return this.b;
    }
}
