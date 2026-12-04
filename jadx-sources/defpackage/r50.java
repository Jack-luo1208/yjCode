package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r50 extends q50 {
    public final zv1 g;
    public final String h;
    public final xo0 i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public r50(defpackage.zv1 r11, defpackage.c22 r12, defpackage.hp1 r13, defpackage.tg r14, defpackage.i61 r15, defpackage.w40 r16, java.lang.String r17, defpackage.jr0 r18) {
        /*
            r10 = this;
            r12.getClass()
            r13.getClass()
            r14.getClass()
            r16.getClass()
            vn0 r4 = new vn0
            w22 r0 = r12.n
            r0.getClass()
            r4.<init>(r0)
            zb3 r0 = defpackage.zb3.b
            d32 r0 = r12.o
            r0.getClass()
            zb3 r5 = defpackage.f00.r(r0)
            ib r0 = new ib
            r8 = 0
            zc0 r9 = defpackage.zc0.h
            r3 = r11
            r2 = r13
            r6 = r14
            r7 = r15
            r1 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            java.util.List r2 = r12.k
            r2.getClass()
            java.util.List r3 = r12.l
            r3.getClass()
            java.util.List r4 = r12.m
            r4.getClass()
            r5 = r18
            r1 = r0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r10.g = r11
            r1 = r17
            r10.h = r1
            r1 = r11
            aw1 r1 = (defpackage.aw1) r1
            xo0 r1 = r1.l
            r10.i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r50.<init>(zv1, c22, hp1, tg, i61, w40, java.lang.String, jr0):void");
    }

    @Override // defpackage.q50, defpackage.tl1, defpackage.sl1
    public final cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        m83.T(((w40) this.b.a).i, hs1Var, this.g, gp1Var);
        return super.a(gp1Var, hs1Var);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        List i = i(j40Var, function1);
        Iterable iterable = ((w40) this.b.a).k;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            at.W(arrayList, ((hq) it.next()).a(this.i));
        }
        return us.u0(i, arrayList);
    }

    @Override // defpackage.q50
    public final void h(ArrayList arrayList, Function1 function1) {
    }

    @Override // defpackage.q50
    public final lq l(gp1 gp1Var) {
        gp1Var.getClass();
        return new lq(this.i, gp1Var);
    }

    @Override // defpackage.q50
    public final Set n() {
        return dd0.h;
    }

    @Override // defpackage.q50
    public final Set o() {
        return dd0.h;
    }

    @Override // defpackage.q50
    public final Set p() {
        return dd0.h;
    }

    @Override // defpackage.q50
    public final boolean q(gp1 gp1Var) {
        gp1Var.getClass();
        if (m().contains(gp1Var)) {
            return true;
        }
        Iterable iterable = ((w40) this.b.a).k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (((hq) it.next()).c(this.i, gp1Var)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.h;
    }
}
