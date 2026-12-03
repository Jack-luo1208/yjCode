package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t50 extends gs2 implements y40 {
    public final y12 K;
    public final hp1 L;
    public final vn0 M;
    public final zb3 N;
    public final i50 O;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public t50(defpackage.k00 r8, defpackage.gs2 r9, defpackage.w6 r10, defpackage.gp1 r11, int r12, defpackage.y12 r13, defpackage.hp1 r14, defpackage.vn0 r15, defpackage.zb3 r16, defpackage.i50 r17, defpackage.xt2 r18) {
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
            r7.K = r13
            r7.L = r14
            r7.M = r15
            r1 = r16
            r7.N = r1
            r1 = r17
            r7.O = r1
            return
        L3a:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t50.<init>(k00, gs2, w6, gp1, int, y12, hp1, vn0, zb3, i50, xt2):void");
    }

    @Override // defpackage.l50
    public final j0 C() {
        return this.K;
    }

    @Override // defpackage.gs2, defpackage.os0
    public final os0 K0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var) {
        gp1 gp1Var2;
        k00Var.getClass();
        if (i == 0) {
            throw null;
        }
        w6Var.getClass();
        gs2 gs2Var = (gs2) ms0Var;
        if (gp1Var == null) {
            gp1 name = getName();
            name.getClass();
            gp1Var2 = name;
        } else {
            gp1Var2 = gp1Var;
        }
        t50 t50Var = new t50(k00Var, gs2Var, w6Var, gp1Var2, i, this.K, this.L, this.M, this.N, this.O, xt2Var);
        t50Var.C = this.C;
        return t50Var;
    }

    @Override // defpackage.l50
    public final vn0 X() {
        return this.M;
    }

    @Override // defpackage.l50
    public final hp1 i0() {
        return this.L;
    }

    @Override // defpackage.l50
    public final i50 n() {
        return this.O;
    }
}
