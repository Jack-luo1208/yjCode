package defpackage;

import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class re1 extends l00 {
    public static final /* synthetic */ v91[] o;
    public final wn1 j;
    public final xo0 k;
    public final qh1 l;
    public final qh1 m;
    public final se1 n;

    static {
        v02 v02Var = new v02(re1.class, "fragments", "getFragments()Ljava/util/List;", 0);
        bh2 bh2Var = ah2.a;
        o = new v91[]{bh2Var.f(v02Var), st2.c(re1.class, "empty", "getEmpty()Z", 0, bh2Var)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public re1(defpackage.wn1 r4, defpackage.xo0 r5, defpackage.sh1 r6) {
        /*
            r3 = this;
            r5.getClass()
            r6.getClass()
            v6 r0 = defpackage.js1.j
            yo0 r1 = r5.a
            boolean r2 = r1.c()
            if (r2 == 0) goto L13
            gp1 r1 = defpackage.yo0.e
            goto L17
        L13:
            gp1 r1 = r1.f()
        L17:
            r3.<init>(r0, r1)
            r3.j = r4
            r3.k = r5
            qe1 r4 = new qe1
            r5 = 0
            r4.<init>(r3, r5)
            qh1 r5 = new qh1
            r5.<init>(r6, r4)
            r3.l = r5
            qe1 r4 = new qe1
            r5 = 1
            r4.<init>(r3, r5)
            qh1 r5 = new qh1
            r5.<init>(r6, r4)
            r3.m = r5
            se1 r4 = new se1
            qe1 r5 = new qe1
            r0 = 2
            r5.<init>(r3, r0)
            r4.<init>(r6, r5)
            r3.n = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re1.<init>(wn1, xo0, sh1):void");
    }

    public final boolean equals(Object obj) {
        re1 re1Var = obj instanceof re1 ? (re1) obj : null;
        return re1Var != null && a21.h(this.k, re1Var.k) && a21.h(this.j, re1Var.j);
    }

    public final int hashCode() {
        return this.k.hashCode() + (this.j.hashCode() * 31);
    }

    @Override // defpackage.k00
    public final k00 i() {
        xo0 xo0Var = this.k;
        if (xo0Var.a.c()) {
            return null;
        }
        return this.j.Q(xo0Var.b());
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        switch (tw2Var.h) {
            case 20:
                return null;
            default:
                StringBuilder sb = (StringBuilder) obj;
                sb.getClass();
                m40 m40Var = (m40) tw2Var.i;
                m40Var.getClass();
                sb.append(m40Var.I("package"));
                yo0 yo0Var = this.k.a;
                yo0Var.getClass();
                String o2 = m40Var.o(aq1.h0(yo0.e(yo0Var)));
                if (o2.length() > 0) {
                    sb.append(" ");
                    sb.append(o2);
                }
                if (m40Var.a.o()) {
                    sb.append(" in context of ");
                    m40Var.P(this.j, sb, false);
                }
                return Unit.INSTANCE;
        }
    }
}
