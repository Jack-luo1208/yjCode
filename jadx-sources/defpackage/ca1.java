package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ca1 extends o71 implements v91 {
    public static final Object t = new Object();
    public final i81 n;
    public final String o;
    public final String p;
    public final Object q;
    public final Lazy r;
    public final zg2 s;

    public ca1(i81 i81Var, String str, String str2, r02 r02Var, Object obj) {
        this.n = i81Var;
        this.o = str;
        this.p = str2;
        this.q = obj;
        this.r = n20.N(xe1.i, new w91(this, 0));
        this.s = a21.L(r02Var, new w91(this, 1));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ca1(defpackage.i81 r8, defpackage.r02 r9) {
        /*
            r7 = this;
            r9.getClass()
            gp1 r0 = r9.getName()
            java.lang.String r3 = r0.b()
            r3.getClass()
            n20 r0 = defpackage.sk2.b(r9)
            java.lang.String r4 = r0.e()
            java.lang.Object r6 = defpackage.qm.NO_RECEIVER
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca1.<init>(i81, r02):void");
    }

    public final boolean equals(Object obj) {
        ca1 c = ma3.c(obj);
        return c != null && a21.h(this.n, c.n) && a21.h(this.o, c.o) && a21.h(this.p, c.p) && a21.h(this.q, c.q);
    }

    @Override // defpackage.k71
    public final String getName() {
        return this.o;
    }

    public final int hashCode() {
        return this.p.hashCode() + ((this.o.hashCode() + (this.n.hashCode() * 31)) * 31);
    }

    @Override // defpackage.k71
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.o71
    public final um o() {
        return y().o();
    }

    @Override // defpackage.o71
    public final i81 p() {
        return this.n;
    }

    @Override // defpackage.o71
    public final um q() {
        y().getClass();
        return null;
    }

    public final String toString() {
        m40 m40Var = dh2.a;
        return dh2.c(r());
    }

    @Override // defpackage.o71
    public final boolean u() {
        return this.q != qm.NO_RECEIVER;
    }

    public final Member v() {
        if (!r().S()) {
            return null;
        }
        lq lqVar = sk2.a;
        n20 b = sk2.b(r());
        if (b instanceof o61) {
            o61 o61Var = (o61) b;
            hp1 hp1Var = o61Var.n;
            v61 v61Var = o61Var.m;
            if ((v61Var.i & 16) == 16) {
                t61 t61Var = v61Var.n;
                int i = t61Var.i;
                if ((i & 1) != 1 || (i & 2) != 2) {
                    return null;
                }
                return this.n.o(hp1Var.getString(t61Var.j), hp1Var.getString(t61Var.k));
            }
        }
        return (Field) this.r.getValue();
    }

    public final Object w() {
        return pa3.i(this.q, r());
    }

    @Override // defpackage.o71
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final r02 r() {
        Object invoke = this.s.invoke();
        invoke.getClass();
        return (r02) invoke;
    }

    public abstract z91 y();
}
