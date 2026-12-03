package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k50 {
    public static final Set b = f73.W(wc1.CLASS);
    public static final Set c = mc.E0(new wc1[]{wc1.FILE_FACADE, wc1.MULTIFILE_CLASS_PART});
    public static final kn1 d;
    public static final kn1 e;
    public w40 a;

    static {
        new kn1(new int[]{1, 1, 2}, false);
        d = new kn1(new int[]{1, 1, 11}, false);
        e = new kn1(new int[]{1, 1, 13}, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        if (defpackage.k50.c.contains((defpackage.wc1) r0.c) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.r50 a(defpackage.zv1 r14, defpackage.wg2 r15) {
        /*
            r13 = this;
            java.lang.String r2 = "Could not read data from "
            r15.getClass()
            xv0 r0 = r15.b
            java.lang.Object r3 = r0.d
            r8 = r3
            kn1 r8 = (defpackage.kn1) r8
            java.lang.Cloneable r3 = r0.e
            java.lang.String[] r3 = (java.lang.String[]) r3
            if (r3 != 0) goto L16
            java.lang.Object r3 = r0.f
            java.lang.String[] r3 = (java.lang.String[]) r3
        L16:
            r4 = 0
            if (r3 == 0) goto L26
            java.lang.Object r5 = r0.c
            wc1 r5 = (defpackage.wc1) r5
            java.util.Set r6 = defpackage.k50.c
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L26
            goto L27
        L26:
            r3 = r4
        L27:
            if (r3 != 0) goto L2a
            goto L5d
        L2a:
            java.lang.Object r0 = r0.g
            java.lang.String[] r0 = (java.lang.String[]) r0
            if (r0 != 0) goto L31
            goto L5d
        L31:
            kotlin.Pair r0 = defpackage.c71.h(r3, r0)     // Catch: java.lang.Throwable -> L36 defpackage.j21 -> L38
            goto L5b
        L36:
            r0 = move-exception
            goto L47
        L38:
            r0 = move-exception
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L36
            java.lang.String r5 = r15.a()     // Catch: java.lang.Throwable -> L36
            java.lang.String r2 = r2.concat(r5)     // Catch: java.lang.Throwable -> L36
            r3.<init>(r2, r0)     // Catch: java.lang.Throwable -> L36
            throw r3     // Catch: java.lang.Throwable -> L36
        L47:
            w40 r2 = r13.c()
            h10 r2 = r2.c
            r2.getClass()
            kn1 r2 = r13.e()
            boolean r2 = r8.b(r2)
            if (r2 != 0) goto L9f
            r0 = r4
        L5b:
            if (r0 != 0) goto L5e
        L5d:
            return r4
        L5e:
            java.lang.Object r2 = r0.h
            r3 = r2
            h61 r3 = (defpackage.h61) r3
            java.lang.Object r0 = r0.i
            r2 = r0
            c22 r2 = (defpackage.c22) r2
            i61 r0 = new i61
            r13.d(r15)
            boolean r4 = r13.f(r15)
            h50 r5 = r13.b(r15)
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r50 r4 = new r50
            w40 r10 = r13.c()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r1 = "scope for "
            r13.<init>(r1)
            r13.append(r0)
            java.lang.String r1 = " in "
            r13.append(r1)
            r13.append(r14)
            java.lang.String r11 = r13.toString()
            mx r12 = defpackage.mx.m
            r5 = r14
            r9 = r0
            r6 = r2
            r7 = r3
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r4
        L9f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k50.a(zv1, wg2):r50");
    }

    public final h50 b(wg2 wg2Var) {
        c().c.getClass();
        int i = wg2Var.b.b;
        return ((i & 16) == 0 || (i & 32) != 0) ? h50.h : h50.i;
    }

    public final w40 c() {
        w40 w40Var = this.a;
        if (w40Var != null) {
            return w40Var;
        }
        a21.Z("components");
        throw null;
    }

    public final mz0 d(wg2 wg2Var) {
        c().c.getClass();
        xv0 xv0Var = wg2Var.b;
        kn1 kn1Var = (kn1) xv0Var.d;
        if (((kn1) xv0Var.d).b(e())) {
            return null;
        }
        kn1 kn1Var2 = kn1.g;
        kn1 e2 = e();
        kn1 e3 = e();
        boolean z = kn1Var.f;
        e3.getClass();
        kn1 kn1Var3 = z ? kn1Var2 : kn1.h;
        int i = kn1Var3.b;
        int i2 = e3.b;
        return new mz0(kn1Var, kn1Var2, e2, (i <= i2 && (i < i2 || kn1Var3.c <= e3.c)) ? e3 : kn1Var3, wg2Var.a());
    }

    public final kn1 e() {
        c().c.getClass();
        return kn1.g;
    }

    public final boolean f(wg2 wg2Var) {
        c().c.getClass();
        c().c.getClass();
        xv0 xv0Var = wg2Var.b;
        return (xv0Var.b & 2) != 0 && ((kn1) xv0Var.d).equals(d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001f, code lost:
    
        if (defpackage.k50.b.contains((defpackage.wc1) r1.c) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.cq g(defpackage.wg2 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "Could not read data from "
            xv0 r1 = r8.b
            java.lang.Object r2 = r1.d
            kn1 r2 = (defpackage.kn1) r2
            java.lang.Cloneable r3 = r1.e
            java.lang.String[] r3 = (java.lang.String[]) r3
            if (r3 != 0) goto L12
            java.lang.Object r3 = r1.f
            java.lang.String[] r3 = (java.lang.String[]) r3
        L12:
            r4 = 0
            if (r3 == 0) goto L22
            java.lang.Object r5 = r1.c
            wc1 r5 = (defpackage.wc1) r5
            java.util.Set r6 = defpackage.k50.b
            boolean r5 = r6.contains(r5)
            if (r5 == 0) goto L22
            goto L23
        L22:
            r3 = r4
        L23:
            if (r3 != 0) goto L26
            goto L59
        L26:
            java.lang.Object r1 = r1.g
            java.lang.String[] r1 = (java.lang.String[]) r1
            if (r1 != 0) goto L2d
            goto L59
        L2d:
            kotlin.Pair r0 = defpackage.c71.f(r3, r1)     // Catch: java.lang.Throwable -> L32 defpackage.j21 -> L34
            goto L57
        L32:
            r0 = move-exception
            goto L43
        L34:
            r1 = move-exception
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L32
            java.lang.String r5 = r8.a()     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = r0.concat(r5)     // Catch: java.lang.Throwable -> L32
            r3.<init>(r0, r1)     // Catch: java.lang.Throwable -> L32
            throw r3     // Catch: java.lang.Throwable -> L32
        L43:
            w40 r1 = r7.c()
            h10 r1 = r1.c
            r1.getClass()
            kn1 r1 = r7.e()
            boolean r1 = r2.b(r1)
            if (r1 != 0) goto L7d
            r0 = r4
        L57:
            if (r0 != 0) goto L5a
        L59:
            return r4
        L5a:
            java.lang.Object r1 = r0.h
            h61 r1 = (defpackage.h61) r1
            java.lang.Object r0 = r0.i
            i12 r0 = (defpackage.i12) r0
            bd1 r3 = new bd1
            r7.d(r8)
            ry1 r4 = new ry1
            boolean r5 = r7.f(r8)
            r4.<init>(r5)
            h50 r7 = r7.b(r8)
            r3.<init>(r8, r4, r7)
            cq r7 = new cq
            r7.<init>(r1, r0, r2, r3)
            return r7
        L7d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k50.g(wg2):cq");
    }
}
