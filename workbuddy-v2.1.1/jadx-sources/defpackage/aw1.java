package defpackage;

import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class aw1 extends n00 implements zv1 {
    public final xo0 l;
    public final String m;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public aw1(defpackage.vn1 r4, defpackage.xo0 r5) {
        /*
            r3 = this;
            r4.getClass()
            r5.getClass()
            v6 r0 = defpackage.js1.j
            yo0 r1 = r5.a
            boolean r2 = r1.c()
            if (r2 == 0) goto L13
            gp1 r1 = defpackage.yo0.e
            goto L17
        L13:
            gp1 r1 = r1.f()
        L17:
            is1 r2 = defpackage.xt2.f
            r3.<init>(r4, r0, r1, r2)
            r3.l = r5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "package "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = " of "
            r0.append(r5)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.m = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw1.<init>(vn1, xo0):void");
    }

    @Override // defpackage.n00, defpackage.k00
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public final vn1 i() {
        k00 i = super.i();
        i.getClass();
        return (vn1) i;
    }

    @Override // defpackage.n00, defpackage.m00
    public xt2 d() {
        return xt2.f;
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
                sb.append(m40Var.I("package-fragment"));
                yo0 yo0Var = this.l.a;
                yo0Var.getClass();
                String o = m40Var.o(aq1.h0(yo0.e(yo0Var)));
                if (o.length() > 0) {
                    sb.append(" ");
                    sb.append(o);
                }
                if (m40Var.a.o()) {
                    sb.append(" in ");
                    m40Var.P(i(), sb, false);
                }
                return Unit.INSTANCE;
        }
    }

    @Override // defpackage.l00
    public String toString() {
        return this.m;
    }
}
