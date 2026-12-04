package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e50 extends q50 {
    public final kd1 g;
    public final qh1 h;
    public final qh1 i;
    public final /* synthetic */ g50 j;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e50(defpackage.g50 r8, defpackage.kd1 r9) {
        /*
            r7 = this;
            r9.getClass()
            r7.j = r8
            ib r1 = r8.s
            i12 r0 = r8.l
            java.util.List r2 = r0.x
            r2.getClass()
            java.util.List r3 = r0.y
            r3.getClass()
            java.util.List r4 = r0.z
            r4.getClass()
            java.util.List r0 = r0.r
            r0.getClass()
            ib r8 = r8.s
            java.lang.Object r8 = r8.b
            hp1 r8 = (defpackage.hp1) r8
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = defpackage.ws.T(r0)
            r5.<init>(r6)
            java.util.Iterator r0 = r0.iterator()
        L30:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L48
            java.lang.Object r6 = r0.next()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            gp1 r6 = defpackage.fr0.r(r8, r6)
            r5.add(r6)
            goto L30
        L48:
            b50 r8 = new b50
            r6 = 0
            r8.<init>(r5, r6)
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r7 = r1.a
            w40 r7 = (defpackage.w40) r7
            r0.g = r9
            sh1 r8 = r7.a
            c50 r9 = new c50
            r9.<init>(r0, r6)
            r8.getClass()
            qh1 r1 = new qh1
            r1.<init>(r8, r9)
            r0.h = r1
            sh1 r7 = r7.a
            c50 r8 = new c50
            r9 = 1
            r8.<init>(r0, r9)
            r7.getClass()
            qh1 r9 = new qh1
            r9.<init>(r7, r8)
            r0.i = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e50.<init>(g50, kd1):void");
    }

    @Override // defpackage.q50, defpackage.tl1, defpackage.sl1
    public final cr a(gp1 gp1Var, hs1 hs1Var) {
        rn1 rn1Var;
        gp1Var.getClass();
        hs1Var.getClass();
        s(gp1Var, hs1Var);
        l lVar = this.j.w;
        return (lVar == null || (rn1Var = (rn1) ((ji0) lVar.j).invoke(gp1Var)) == null) ? super.a(gp1Var, hs1Var) : rn1Var;
    }

    @Override // defpackage.q50, defpackage.tl1, defpackage.sl1
    public final Collection b(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        s(gp1Var, hs1Var);
        return super.b(gp1Var, hs1Var);
    }

    @Override // defpackage.q50, defpackage.tl1, defpackage.sl1
    public final Collection c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        s(gp1Var, hs1Var);
        return super.c(gp1Var, hs1Var);
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        return (Collection) this.h.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v3, types: [zc0] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    @Override // defpackage.q50
    public final void h(ArrayList arrayList, Function1 function1) {
        ?? r0;
        l lVar = this.j.w;
        if (lVar != null) {
            Set<gp1> keySet = ((LinkedHashMap) lVar.i).keySet();
            r0 = new ArrayList();
            for (gp1 gp1Var : keySet) {
                gp1Var.getClass();
                rn1 rn1Var = (rn1) ((ji0) lVar.j).invoke(gp1Var);
                if (rn1Var != null) {
                    r0.add(rn1Var);
                }
            }
        } else {
            r0 = 0;
        }
        if (r0 == 0) {
            r0 = zc0.h;
        }
        arrayList.addAll(r0);
    }

    @Override // defpackage.q50
    public final void j(gp1 gp1Var, ArrayList arrayList) {
        gp1Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((ed1) it.next()).c0().b(gp1Var, hs1.j));
        }
        ib ibVar = this.b;
        arrayList.addAll(((w40) ibVar.a).n.b(gp1Var, this.j));
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((fs1) ((w40) ibVar.a).q).d.h(gp1Var, arrayList2, arrayList3, this.j, new d50(arrayList, 0));
    }

    @Override // defpackage.q50
    public final void k(gp1 gp1Var, ArrayList arrayList) {
        gp1Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((Collection) this.i.invoke()).iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((ed1) it.next()).c0().c(gp1Var, hs1.j));
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        ((fs1) ((w40) this.b.a).q).d.h(gp1Var, arrayList2, arrayList3, this.j, new d50(arrayList, 0));
    }

    @Override // defpackage.q50
    public final lq l(gp1 gp1Var) {
        gp1Var.getClass();
        return this.j.o.d(gp1Var);
    }

    @Override // defpackage.q50
    public final Set n() {
        List d = this.j.u.d();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = d.iterator();
        while (it.hasNext()) {
            Set g = ((ed1) it.next()).c0().g();
            if (g == null) {
                return null;
            }
            at.W(linkedHashSet, g);
        }
        return linkedHashSet;
    }

    @Override // defpackage.q50
    public final Set o() {
        g50 g50Var = this.j;
        List d = g50Var.u.d();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = d.iterator();
        while (it.hasNext()) {
            at.W(linkedHashSet, ((ed1) it.next()).c0().d());
        }
        linkedHashSet.addAll(((w40) this.b.a).n.d(g50Var));
        return linkedHashSet;
    }

    @Override // defpackage.q50
    public final Set p() {
        List d = this.j.u.d();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = d.iterator();
        while (it.hasNext()) {
            at.W(linkedHashSet, ((ed1) it.next()).c0().e());
        }
        return linkedHashSet;
    }

    @Override // defpackage.q50
    public final boolean r(t50 t50Var) {
        return ((w40) this.b.a).o.l0(this.j, t50Var);
    }

    public final void s(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        ((w40) this.b.a).i.getClass();
        this.j.getClass();
    }
}
