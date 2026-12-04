package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z40 extends bq implements y40 {
    public final l12 L;
    public final hp1 M;
    public final vn0 N;
    public final zb3 O;
    public final i50 P;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public z40(defpackage.rn1 r8, defpackage.wv r9, defpackage.w6 r10, boolean r11, int r12, defpackage.l12 r13, defpackage.hp1 r14, defpackage.vn0 r15, defpackage.zb3 r16, defpackage.i50 r17, defpackage.xt2 r18) {
        /*
            r7 = this;
            r8.getClass()
            r10.getClass()
            if (r12 == 0) goto L3a
            r13.getClass()
            r14.getClass()
            r15.getClass()
            r16.getClass()
            if (r18 != 0) goto L20
            is1 r0 = defpackage.xt2.f
            r6 = r0
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0 = r7
            goto L28
        L20:
            r6 = r18
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
        L28:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.L = r13
            r7.M = r14
            r7.N = r15
            r1 = r16
            r7.O = r1
            r1 = r17
            r7.P = r1
            return
        L3a:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z40.<init>(rn1, wv, w6, boolean, int, l12, hp1, vn0, zb3, i50, xt2):void");
    }

    @Override // defpackage.l50
    public final j0 C() {
        return this.L;
    }

    @Override // defpackage.bq, defpackage.os0
    public final /* bridge */ /* synthetic */ os0 K0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var) {
        return Z0(k00Var, ms0Var, i, w6Var, xt2Var);
    }

    @Override // defpackage.bq
    /* renamed from: T0 */
    public final /* bridge */ /* synthetic */ bq K0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var) {
        return Z0(k00Var, ms0Var, i, w6Var, xt2Var);
    }

    @Override // defpackage.os0, defpackage.ms0
    public final boolean W() {
        return false;
    }

    @Override // defpackage.l50
    public final vn0 X() {
        return this.N;
    }

    public final z40 Z0(k00 k00Var, ms0 ms0Var, int i, w6 w6Var, xt2 xt2Var) {
        k00Var.getClass();
        if (i == 0) {
            throw null;
        }
        w6Var.getClass();
        z40 z40Var = new z40((rn1) k00Var, (wv) ms0Var, w6Var, this.K, i, this.L, this.M, this.N, this.O, this.P, xt2Var);
        z40Var.C = this.C;
        return z40Var;
    }

    @Override // defpackage.l50
    public final hp1 i0() {
        return this.M;
    }

    @Override // defpackage.os0, defpackage.il1
    public final boolean isExternal() {
        return false;
    }

    @Override // defpackage.os0, defpackage.ms0
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.os0, defpackage.ms0
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.l50
    public final i50 n() {
        return this.P;
    }
}
