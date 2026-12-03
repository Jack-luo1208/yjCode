package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t73 extends q30 {
    public final String i;

    public t73(String str) {
        this.i = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void v0(int r9) {
        /*
            r0 = 4
            r1 = 1
            if (r9 == r1) goto L9
            if (r9 == r0) goto L9
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Lb
        L9:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Lb:
            r3 = 3
            r4 = 2
            if (r9 == r1) goto L13
            if (r9 == r0) goto L13
            r5 = r3
            goto L14
        L13:
            r5 = r4
        L14:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType"
            r7 = 0
            if (r9 == r1) goto L30
            if (r9 == r4) goto L2b
            if (r9 == r3) goto L26
            if (r9 == r0) goto L30
            java.lang.String r8 = "newAttributes"
            r5[r7] = r8
            goto L32
        L26:
            java.lang.String r8 = "kotlinTypeRefiner"
            r5[r7] = r8
            goto L32
        L2b:
            java.lang.String r8 = "delegate"
            r5[r7] = r8
            goto L32
        L30:
            r5[r7] = r6
        L32:
            java.lang.String r7 = "refine"
            if (r9 == r1) goto L3e
            if (r9 == r0) goto L3b
            r5[r1] = r6
            goto L42
        L3b:
            r5[r1] = r7
            goto L42
        L3e:
            java.lang.String r6 = "toString"
            r5[r1] = r6
        L42:
            if (r9 == r1) goto L56
            if (r9 == r4) goto L52
            if (r9 == r3) goto L4f
            if (r9 == r0) goto L56
            java.lang.String r3 = "replaceAttributes"
            r5[r4] = r3
            goto L56
        L4f:
            r5[r4] = r7
            goto L56
        L52:
            java.lang.String r3 = "replaceDelegate"
            r5[r4] = r3
        L56:
            java.lang.String r2 = java.lang.String.format(r2, r5)
            if (r9 == r1) goto L64
            if (r9 == r0) goto L64
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            goto L69
        L64:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
        L69:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t73.v0(int):void");
    }

    @Override // defpackage.q30, defpackage.ed1
    /* renamed from: l0 */
    public final ed1 o0(kd1 kd1Var) {
        if (kd1Var != null) {
            return this;
        }
        v0(3);
        throw null;
    }

    @Override // defpackage.ks2, defpackage.ea3
    public final /* bridge */ /* synthetic */ ea3 n0(boolean z) {
        n0(z);
        throw null;
    }

    @Override // defpackage.q30, defpackage.ea3
    /* renamed from: o0 */
    public final ea3 l0(kd1 kd1Var) {
        if (kd1Var != null) {
            return this;
        }
        v0(3);
        throw null;
    }

    @Override // defpackage.ks2, defpackage.ea3
    public final /* bridge */ /* synthetic */ ea3 p0(f63 f63Var) {
        p0(f63Var);
        throw null;
    }

    @Override // defpackage.ks2
    /* renamed from: q0 */
    public final ks2 n0(boolean z) {
        throw new IllegalStateException(this.i);
    }

    @Override // defpackage.ks2
    /* renamed from: r0 */
    public final ks2 p0(f63 f63Var) {
        if (f63Var != null) {
            throw new IllegalStateException(this.i);
        }
        v0(0);
        throw null;
    }

    @Override // defpackage.q30
    public final ks2 s0() {
        throw new IllegalStateException(this.i);
    }

    @Override // defpackage.q30
    /* renamed from: t0 */
    public final ks2 l0(kd1 kd1Var) {
        if (kd1Var != null) {
            return this;
        }
        v0(3);
        throw null;
    }

    @Override // defpackage.ks2
    public final String toString() {
        return this.i;
    }

    @Override // defpackage.q30
    public final q30 u0(ks2 ks2Var) {
        throw new IllegalStateException(this.i);
    }
}
