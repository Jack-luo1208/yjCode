package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class we1 extends rn1 {
    public final rn1 h;
    public final r73 i;
    public r73 j;
    public ArrayList k;
    public ArrayList l;
    public tq m;

    public we1(rn1 rn1Var, r73 r73Var) {
        this.h = rn1Var;
        this.i = r73Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void u0(int r15) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we1.u0(int):void");
    }

    @Override // defpackage.rn1, defpackage.cr
    public final ks2 J() {
        f63 c;
        List d = u73.d(s().getParameters());
        w6 annotations = getAnnotations();
        if (annotations.isEmpty()) {
            f63.i.getClass();
            c = f63.j;
        } else {
            qs2 qs2Var = f63.i;
            List w = zk2.w(new z6(annotations));
            qs2Var.getClass();
            c = qs2.c(w);
        }
        return m83.d0(m0(), c, s(), d, false);
    }

    @Override // defpackage.rn1
    public final sl1 L(p73 p73Var) {
        t40.h(r40.d(this));
        return d0(p73Var, kd1.a);
    }

    @Override // defpackage.il1
    public final boolean O() {
        return this.h.O();
    }

    @Override // defpackage.dr
    public final boolean P() {
        return this.h.P();
    }

    @Override // defpackage.il1
    public final boolean b0() {
        return this.h.b0();
    }

    @Override // defpackage.ly2
    public final m00 c(r73 r73Var) {
        if (r73Var != null) {
            p73 p73Var = r73Var.a;
            return p73Var.e() ? this : new we1(this, r73.e(p73Var, v0().a));
        }
        u0(23);
        throw null;
    }

    @Override // defpackage.m00
    public final xt2 d() {
        return xt2.f;
    }

    @Override // defpackage.rn1
    public final sl1 d0(p73 p73Var, kd1 kd1Var) {
        sl1 d0 = this.h.d0(p73Var, kd1Var);
        if (!this.i.a.e()) {
            return new my2(d0, v0());
        }
        if (d0 != null) {
            return d0;
        }
        u0(7);
        throw null;
    }

    @Override // defpackage.rn1
    /* renamed from: e0 */
    public final rn1 a() {
        rn1 a = this.h.a();
        if (a != null) {
            return a;
        }
        u0(21);
        throw null;
    }

    @Override // defpackage.rn1
    public final Collection g() {
        Collection<bq> g = this.h.g();
        ArrayList arrayList = new ArrayList(g.size());
        for (bq bqVar : g) {
            bqVar.getClass();
            ns0 O0 = bqVar.O0(r73.b);
            O0.l = bqVar.a();
            O0.g(bqVar.t());
            O0.a(bqVar.getVisibility());
            O0.q(bqVar.B());
            O0.t = false;
            arrayList.add(((bq) O0.E.L0(O0)).c(v0()));
        }
        return arrayList;
    }

    @Override // defpackage.rn1, defpackage.dr
    public final List g0() {
        v0();
        ArrayList arrayList = this.l;
        if (arrayList != null) {
            return arrayList;
        }
        u0(30);
        throw null;
    }

    @Override // defpackage.d6
    public final w6 getAnnotations() {
        w6 annotations = this.h.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        u0(19);
        throw null;
    }

    @Override // defpackage.k00
    public final gp1 getName() {
        gp1 name = this.h.getName();
        if (name != null) {
            return name;
        }
        u0(20);
        throw null;
    }

    @Override // defpackage.rn1, defpackage.il1
    public final u40 getVisibility() {
        u40 visibility = this.h.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        u0(27);
        throw null;
    }

    @Override // defpackage.rn1
    public final sl1 h0() {
        sl1 h0 = this.h.h0();
        if (h0 != null) {
            return h0;
        }
        u0(15);
        throw null;
    }

    @Override // defpackage.k00
    public final k00 i() {
        k00 i = this.h.i();
        if (i != null) {
            return i;
        }
        u0(22);
        throw null;
    }

    @Override // defpackage.il1
    public final boolean isExternal() {
        return this.h.isExternal();
    }

    @Override // defpackage.rn1
    public final boolean isInline() {
        return this.h.isInline();
    }

    @Override // defpackage.rn1
    public final List k() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u0(17);
        throw null;
    }

    @Override // defpackage.rn1
    public final pd1 k0() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.rn1
    public final sl1 l0() {
        sl1 l0 = this.h.l0();
        if (l0 != null) {
            return l0;
        }
        u0(28);
        throw null;
    }

    @Override // defpackage.rn1
    public final nq m() {
        nq m = this.h.m();
        if (m != null) {
            return m;
        }
        u0(25);
        throw null;
    }

    @Override // defpackage.rn1
    public final sl1 m0() {
        t40.h(r40.d(this.h));
        return n0(kd1.a);
    }

    @Override // defpackage.rn1
    public final sl1 n0(kd1 kd1Var) {
        sl1 n0 = this.h.n0(kd1Var);
        if (!this.i.a.e()) {
            return new my2(n0, v0());
        }
        if (n0 != null) {
            return n0;
        }
        u0(14);
        throw null;
    }

    @Override // defpackage.rn1
    public final bq o0() {
        return this.h.o0();
    }

    @Override // defpackage.rn1
    public final va3 p0() {
        va3 p0 = this.h.p0();
        if (p0 == null) {
            return null;
        }
        boolean z = p0 instanceof c01;
        ib3 ib3Var = ib3.j;
        r73 r73Var = this.i;
        if (z) {
            c01 c01Var = (c01) p0;
            gp1 gp1Var = c01Var.a;
            ks2 ks2Var = (ks2) c01Var.b;
            if (ks2Var != null && !r73Var.a.e()) {
                ks2Var = (ks2) v0().h(ks2Var, ib3Var);
            }
            return new c01(gp1Var, ks2Var);
        }
        if (!(p0 instanceof qo1)) {
            ka1.a();
            return null;
        }
        ArrayList arrayList = ((qo1) p0).a;
        ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            gp1 gp1Var2 = (gp1) pair.h;
            ks2 ks2Var2 = (ks2) ((qj2) pair.i);
            if (ks2Var2 != null && !r73Var.a.e()) {
                ks2Var2 = (ks2) v0().h(ks2Var2, ib3Var);
            }
            arrayList2.add(new Pair(gp1Var2, ks2Var2));
        }
        return new qo1(arrayList2);
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        return tw2Var.J(this, obj);
    }

    @Override // defpackage.rn1
    public final boolean q0() {
        return this.h.q0();
    }

    @Override // defpackage.rn1
    public final boolean r0() {
        return this.h.r0();
    }

    @Override // defpackage.cr
    public final k63 s() {
        k63 s = this.h.s();
        if (this.i.a.e()) {
            if (s != null) {
                return s;
            }
            u0(0);
            throw null;
        }
        if (this.m == null) {
            r73 v0 = v0();
            Collection d = s.d();
            ArrayList arrayList = new ArrayList(d.size());
            Iterator it = d.iterator();
            while (it.hasNext()) {
                arrayList.add(v0.h((ed1) it.next(), ib3.j));
            }
            this.m = new tq(this, this.k, arrayList, sh1.e);
        }
        tq tqVar = this.m;
        if (tqVar != null) {
            return tqVar;
        }
        u0(1);
        throw null;
    }

    @Override // defpackage.rn1
    public final boolean s0() {
        return this.h.s0();
    }

    @Override // defpackage.rn1, defpackage.il1
    public final pn1 t() {
        pn1 t = this.h.t();
        if (t != null) {
            return t;
        }
        u0(26);
        throw null;
    }

    @Override // defpackage.rn1
    public final boolean t0() {
        return this.h.t0();
    }

    public final r73 v0() {
        if (this.j == null) {
            r73 r73Var = this.i;
            if (r73Var.a.e()) {
                this.j = r73Var;
            } else {
                List parameters = this.h.s().getParameters();
                ArrayList arrayList = new ArrayList(parameters.size());
                this.k = arrayList;
                this.j = fr0.F(parameters, r73Var.a, this, arrayList);
                ArrayList arrayList2 = this.k;
                arrayList2.getClass();
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!((h73) next).D()) {
                        arrayList3.add(next);
                    }
                }
                this.l = arrayList3;
            }
        }
        return this.j;
    }
}
