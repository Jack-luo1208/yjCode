package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ps0 extends gs2 {
    public ps0(k00 k00Var, ps0 ps0Var, int i, boolean z) {
        super(k00Var, ps0Var, js1.j, zu1.g, i, xt2.f);
        this.t = true;
        this.B = z;
        this.C = false;
    }

    @Override // defpackage.gs2, defpackage.os0
    public final os0 K0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var) {
        k00Var.getClass();
        if (i == 0) {
            throw null;
        }
        w6Var.getClass();
        return new ps0(k00Var, (ps0) ms0Var, i, this.B);
    }

    @Override // defpackage.os0
    public final os0 L0(ns0 ns0Var) {
        gp1 gp1Var;
        ps0 ps0Var = (ps0) super.L0(ns0Var);
        if (ps0Var == null) {
            return null;
        }
        List f0 = ps0Var.f0();
        f0.getClass();
        if (f0.isEmpty()) {
            return ps0Var;
        }
        Iterator it = f0.iterator();
        while (it.hasNext()) {
            ed1 type = ((eb3) it.next()).getType();
            type.getClass();
            if (wa2.r(type) != null) {
                List f02 = ps0Var.f0();
                f02.getClass();
                ArrayList arrayList = new ArrayList(ws.T(f02));
                Iterator it2 = f02.iterator();
                while (it2.hasNext()) {
                    ed1 type2 = ((eb3) it2.next()).getType();
                    type2.getClass();
                    arrayList.add(wa2.r(type2));
                }
                int size = ps0Var.f0().size() - arrayList.size();
                boolean z = true;
                if (size == 0) {
                    List f03 = ps0Var.f0();
                    f03.getClass();
                    ArrayList M0 = us.M0(arrayList, f03);
                    if (M0.isEmpty()) {
                        return ps0Var;
                    }
                    Iterator it3 = M0.iterator();
                    while (it3.hasNext()) {
                        Pair pair = (Pair) it3.next();
                        if (!a21.h((gp1) pair.h, ((eb3) pair.i).getName())) {
                        }
                    }
                    return ps0Var;
                }
                List<eb3> f04 = ps0Var.f0();
                f04.getClass();
                ArrayList arrayList2 = new ArrayList(ws.T(f04));
                for (eb3 eb3Var : f04) {
                    gp1 name = eb3Var.getName();
                    name.getClass();
                    int i = eb3Var.m;
                    int i2 = i - size;
                    if (i2 >= 0 && (gp1Var = (gp1) arrayList.get(i2)) != null) {
                        name = gp1Var;
                    }
                    arrayList2.add(eb3Var.I0(ps0Var, name, i));
                }
                ns0 O0 = ps0Var.O0(r73.b);
                if (!arrayList.isEmpty()) {
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        if (((gp1) it4.next()) == null) {
                            break;
                        }
                    }
                }
                z = false;
                O0.C = Boolean.valueOf(z);
                O0.n = arrayList2;
                O0.l = ps0Var.H0();
                os0 L0 = super.L0(O0);
                L0.getClass();
                return L0;
            }
        }
        return ps0Var;
    }

    @Override // defpackage.os0, defpackage.ms0
    public final boolean W() {
        return false;
    }

    @Override // defpackage.os0, defpackage.il1
    public final boolean isExternal() {
        return false;
    }

    @Override // defpackage.os0, defpackage.ms0
    public final boolean isInline() {
        return false;
    }
}
