package defpackage;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oe1 extends d0 {
    public final l r;
    public final tg2 s;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public oe1(defpackage.l r11, defpackage.tg2 r12, int r13, defpackage.m00 r14) {
        /*
            r10 = this;
            r12.getClass()
            java.lang.Object r0 = r11.i
            v31 r0 = (defpackage.v31) r0
            sh1 r2 = r0.a
            sd1 r4 = new sd1
            r1 = 0
            r4.<init>(r11, r12, r1)
            java.lang.reflect.TypeVariable r1 = r12.a
            java.lang.String r1 = r1.getName()
            gp1 r5 = defpackage.gp1.e(r1)
            r7 = 0
            is1 r9 = r0.m
            ib3 r6 = defpackage.ib3.j
            r1 = r10
            r8 = r13
            r3 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.r = r11
            r1.s = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe1.<init>(l, tg2, int, m00):void");
    }

    @Override // defpackage.f1
    public final List I0(List list) {
        oe1 oe1Var;
        ls1 ls1Var;
        ed1 ed1Var;
        ed1 A;
        l lVar = this.r;
        ls1 ls1Var2 = ((v31) lVar.i).r;
        ls1Var2.getClass();
        ArrayList arrayList = new ArrayList(ws.T(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ed1 ed1Var2 = (ed1) it.next();
            cb1 cb1Var = cb1.H;
            ed1Var2.getClass();
            if (u73.c(ed1Var2, cb1Var, null)) {
                oe1Var = this;
                ls1Var = ls1Var2;
                ed1Var = ed1Var2;
            } else {
                oe1Var = this;
                ls1Var = ls1Var2;
                ed1Var = ed1Var2;
                A = ls1Var.A(new bs2(oe1Var, false, lVar, p6.TYPE_PARAMETER_BOUNDS, false), ed1Var, zc0.h, null, false);
                if (A != null) {
                    arrayList.add(A);
                    this = oe1Var;
                    ls1Var2 = ls1Var;
                }
            }
            A = ed1Var;
            arrayList.add(A);
            this = oe1Var;
            ls1Var2 = ls1Var;
        }
        return arrayList;
    }

    @Override // defpackage.f1
    public final List J0() {
        Type[] bounds = this.s.a.getBounds();
        bounds.getClass();
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new hg2(type));
        }
        hg2 hg2Var = (hg2) us.z0(arrayList);
        List list = arrayList;
        if (a21.h(hg2Var != null ? hg2Var.a : null, Object.class)) {
            list = zc0.h;
        }
        boolean isEmpty = list.isEmpty();
        l lVar = this.r;
        if (isEmpty) {
            return zk2.w(m83.r(((v31) lVar.i).o.h().e(), ((v31) lVar.i).o.h().o()));
        }
        ArrayList arrayList2 = new ArrayList(ws.T(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((rz) lVar.l).U((hg2) it.next(), tx2.X(s73.i, false, this, 3)));
        }
        return arrayList2;
    }
}
