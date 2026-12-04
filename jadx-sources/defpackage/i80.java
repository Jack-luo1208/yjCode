package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class i80 extends h13 {
    public int j;

    public i80(int i) {
        super(0L, false);
        this.j = i;
    }

    public void b(CancellationException cancellationException) {
    }

    public abstract pw e();

    public Throwable f(Object obj) {
        vt vtVar = obj instanceof vt ? (vt) obj : null;
        if (vtVar != null) {
            return vtVar.a;
        }
        return null;
    }

    public Object h(Object obj) {
        return obj;
    }

    public final void i(Throwable th) {
        bq1.B(e().getContext(), new iy("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object j();

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        r4 = (defpackage.u41) r5.get(defpackage.is1.q);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            pw r0 = r11.e()     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            r0.getClass()     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            g80 r0 = (defpackage.g80) r0     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            pw r1 = r0.l     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            java.lang.Object r0 = r0.n     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            vx r2 = r1.getContext()     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            java.lang.Object r0 = defpackage.ij.d0(r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            kc0 r3 = defpackage.ij.f     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            r4 = 0
            if (r0 == r3) goto L25
            j93 r3 = defpackage.a21.e0(r1, r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            goto L26
        L1f:
            r0 = move-exception
            goto L8c
        L22:
            r0 = move-exception
            goto L90
        L25:
            r3 = r4
        L26:
            vx r5 = r1.getContext()     // Catch: java.lang.Throwable -> L49
            java.lang.Object r6 = r11.j()     // Catch: java.lang.Throwable -> L49
            java.lang.Throwable r7 = r11.f(r6)     // Catch: java.lang.Throwable -> L49
            if (r7 != 0) goto L4b
            int r8 = r11.j     // Catch: java.lang.Throwable -> L49
            r9 = 1
            if (r8 == r9) goto L3e
            r10 = 2
            if (r8 != r10) goto L3d
            goto L3e
        L3d:
            r9 = 0
        L3e:
            if (r9 == 0) goto L4b
            is1 r4 = defpackage.is1.q     // Catch: java.lang.Throwable -> L49
            tx r4 = r5.get(r4)     // Catch: java.lang.Throwable -> L49
            u41 r4 = (defpackage.u41) r4     // Catch: java.lang.Throwable -> L49
            goto L4b
        L49:
            r1 = move-exception
            goto L80
        L4b:
            if (r4 == 0) goto L62
            boolean r5 = r4.b()     // Catch: java.lang.Throwable -> L49
            if (r5 != 0) goto L62
            java.util.concurrent.CancellationException r4 = r4.n()     // Catch: java.lang.Throwable -> L49
            r11.b(r4)     // Catch: java.lang.Throwable -> L49
            cj2 r4 = defpackage.f73.q(r4)     // Catch: java.lang.Throwable -> L49
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L49
            goto L74
        L62:
            if (r7 == 0) goto L6d
            cj2 r4 = new cj2     // Catch: java.lang.Throwable -> L49
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L49
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L49
            goto L74
        L6d:
            java.lang.Object r4 = r11.h(r6)     // Catch: java.lang.Throwable -> L49
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L49
        L74:
            if (r3 == 0) goto L7c
            boolean r1 = r3.W()     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            if (r1 == 0) goto L9d
        L7c:
            defpackage.ij.X(r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            return
        L80:
            if (r3 == 0) goto L88
            boolean r3 = r3.W()     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
            if (r3 == 0) goto L8b
        L88:
            defpackage.ij.X(r2, r0)     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
        L8b:
            throw r1     // Catch: java.lang.Throwable -> L1f defpackage.f80 -> L22
        L8c:
            r11.i(r0)
            goto L9d
        L90:
            pw r11 = r11.e()
            vx r11 = r11.getContext()
            java.lang.Throwable r0 = r0.h
            defpackage.bq1.B(r11, r0)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i80.run():void");
    }
}
