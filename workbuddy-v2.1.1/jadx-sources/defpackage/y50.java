package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y50 extends aq1 {
    public final o31 u;

    public y50(a60 a60Var, o31 o31Var) {
        this.u = o31Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (defpackage.pa3.m(r7, r6, r8, r0, 8) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (defpackage.pa3.m(r7, r6, null, r0, 12) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.aq1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e0(defpackage.n93 r7, defpackage.rw r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.x50
            if (r0 == 0) goto L13
            r0 = r8
            x50 r0 = (defpackage.x50) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            x50 r0 = new x50
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.h
            int r1 = r0.j
            r2 = 0
            r3 = 2
            r4 = 1
            o31 r6 = r6.u
            if (r1 == 0) goto L32
            if (r1 == r4) goto L2e
            if (r1 != r3) goto L28
            goto L2e
        L28:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r6)
            return r2
        L2e:
            defpackage.f73.f0(r8)
            goto L9c
        L32:
            defpackage.f73.f0(r8)
            boolean r8 = r7 instanceof defpackage.o31
            if (r8 == 0) goto L8c
            r8 = r7
            o31 r8 = (defpackage.o31) r8
            boolean r1 = r8.isDirectory()
            r5 = 26
            if (r1 == 0) goto L69
            r6.mkdir()
            int r8 = android.os.Build.VERSION.SDK_INT
            fy r1 = defpackage.fy.h
            if (r8 < r5) goto L5e
            pt r8 = new pt
            r2 = 5
            r8.<init>(r2)
            r0.j = r4
            r2 = 8
            java.lang.Object r7 = defpackage.pa3.m(r7, r6, r8, r0, r2)
            if (r7 != r1) goto L9c
            goto L68
        L5e:
            r0.j = r3
            r8 = 12
            java.lang.Object r7 = defpackage.pa3.m(r7, r6, r2, r0, r8)
            if (r7 != r1) goto L9c
        L68:
            return r1
        L69:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r5) goto L88
            java.nio.file.Path r7 = defpackage.vz.f(r8)
            r7.getClass()
            java.nio.file.Path r8 = defpackage.q1.p(r6)
            r8.getClass()
            java.nio.file.CopyOption[] r0 = new java.nio.file.CopyOption[r4]
            r1 = 0
            java.nio.file.StandardCopyOption r2 = defpackage.vz.i()
            r0[r1] = r2
            defpackage.vz.D(r7, r8, r0)
            goto L9c
        L88:
            defpackage.pa3.o(r7, r6)
            goto L9c
        L8c:
            boolean r8 = r7.isDirectory()
            if (r8 == 0) goto L99
            r6.mkdir()
            defpackage.pa3.n(r7, r6)
            goto L9c
        L99:
            defpackage.pa3.p(r7, r6)
        L9c:
            android.net.Uri r6 = r6.h
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y50.e0(n93, rw):java.lang.Object");
    }
}
