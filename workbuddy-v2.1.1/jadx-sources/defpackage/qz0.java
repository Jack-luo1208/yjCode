package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qz0 implements uz {
    public final int a;
    public final /* synthetic */ rz0 b;

    public qz0(rz0 rz0Var, int i) {
        this.b = rz0Var;
        this.a = i;
    }

    @Override // defpackage.uz
    public final void a(sz szVar) {
        if (this.a == 0) {
            this.b.j(((v) szVar).e());
        }
    }

    @Override // defpackage.uz
    public final void b(sz szVar) {
        rz0.n(this.b, this.a, szVar);
    }

    @Override // defpackage.uz
    public final void c(sz szVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    @Override // defpackage.uz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(defpackage.sz r5) {
        /*
            r4 = this;
            boolean r0 = r5.b()
            if (r0 == 0) goto L6f
            rz0 r0 = r4.b
            int r4 = r4.a
            v r5 = (defpackage.v) r5
            boolean r1 = r5.g()
            monitor-enter(r0)
            int r2 = r0.i     // Catch: java.lang.Throwable -> L2b
            sz r3 = r0.p(r4)     // Catch: java.lang.Throwable -> L2b
            if (r5 != r3) goto L41
            int r3 = r0.i     // Catch: java.lang.Throwable -> L2b
            if (r4 != r3) goto L1e
            goto L41
        L1e:
            sz r3 = r0.q()     // Catch: java.lang.Throwable -> L2b
            if (r3 == 0) goto L2f
            if (r1 == 0) goto L2d
            int r1 = r0.i     // Catch: java.lang.Throwable -> L2b
            if (r4 >= r1) goto L2d
            goto L2f
        L2b:
            r4 = move-exception
            goto L6d
        L2d:
            r1 = r2
            goto L32
        L2f:
            r0.i = r4     // Catch: java.lang.Throwable -> L2b
            r1 = r4
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
        L33:
            if (r2 <= r1) goto L42
            sz r3 = r0.o(r2)
            if (r3 == 0) goto L3e
            r3.close()
        L3e:
            int r2 = r2 + (-1)
            goto L33
        L41:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
        L42:
            sz r1 = r0.q()
            if (r5 != r1) goto L59
            if (r4 != 0) goto L52
            boolean r4 = r5.g()
            if (r4 == 0) goto L52
            r4 = 1
            goto L53
        L52:
            r4 = 0
        L53:
            java.util.Map r5 = r5.a
            r1 = 0
            r0.k(r1, r4, r5)
        L59:
            java.util.concurrent.atomic.AtomicInteger r4 = r0.k
            int r4 = r4.incrementAndGet()
            int r5 = r0.j
            if (r4 != r5) goto L7f
            java.lang.Throwable r4 = r0.l
            if (r4 == 0) goto L7f
            java.util.Map r5 = r0.m
            r0.i(r4, r5)
            return
        L6d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            throw r4
        L6f:
            r0 = r5
            v r0 = (defpackage.v) r0
            boolean r0 = r0.g()
            if (r0 == 0) goto L7f
            rz0 r0 = r4.b
            int r4 = r4.a
            defpackage.rz0.n(r0, r4, r5)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz0.d(sz):void");
    }
}
