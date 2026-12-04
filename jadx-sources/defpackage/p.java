package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class p extends b1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(sh1 sh1Var) {
        super(sh1Var);
        if (sh1Var != null) {
        } else {
            l(0);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void l(int r9) {
        /*
            r0 = 4
            r1 = 3
            r2 = 1
            if (r9 == r2) goto Lc
            if (r9 == r1) goto Lc
            if (r9 == r0) goto Lc
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Le
        Lc:
            java.lang.String r3 = "@NotNull method %s.%s must not return null"
        Le:
            r4 = 2
            if (r9 == r2) goto L17
            if (r9 == r1) goto L17
            if (r9 == r0) goto L17
            r5 = r1
            goto L18
        L17:
            r5 = r4
        L18:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor"
            r7 = 0
            if (r9 == r2) goto L2f
            if (r9 == r4) goto L2a
            if (r9 == r1) goto L2f
            if (r9 == r0) goto L2f
            java.lang.String r8 = "storageManager"
            r5[r7] = r8
            goto L31
        L2a:
            java.lang.String r8 = "classifier"
            r5[r7] = r8
            goto L31
        L2f:
            r5[r7] = r6
        L31:
            if (r9 == r2) goto L3f
            if (r9 == r1) goto L3a
            if (r9 == r0) goto L3a
            r5[r2] = r6
            goto L43
        L3a:
            java.lang.String r6 = "getAdditionalNeighboursInSupertypeGraph"
            r5[r2] = r6
            goto L43
        L3f:
            java.lang.String r6 = "getBuiltIns"
            r5[r2] = r6
        L43:
            if (r9 == r2) goto L54
            if (r9 == r4) goto L50
            if (r9 == r1) goto L54
            if (r9 == r0) goto L54
            java.lang.String r6 = "<init>"
            r5[r4] = r6
            goto L54
        L50:
            java.lang.String r6 = "isSameClassifier"
            r5[r4] = r6
        L54:
            java.lang.String r3 = java.lang.String.format(r3, r5)
            if (r9 == r2) goto L64
            if (r9 == r1) goto L64
            if (r9 == r0) goto L64
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r3)
            goto L69
        L64:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r3)
        L69:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p.l(int):void");
    }

    @Override // defpackage.b1
    public final ed1 f() {
        rn1 c = c();
        if (c == null) {
            vc1.a(107);
            throw null;
        }
        gp1 gp1Var = vc1.e;
        if (vc1.b(c, zw2.a) || vc1.b(c, zw2.b)) {
            return null;
        }
        return h().e();
    }

    @Override // defpackage.k63
    public final vc1 h() {
        vc1 e = t40.e(c());
        if (e != null) {
            return e;
        }
        l(1);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004d, code lost:
    
        if (defpackage.a21.h(((defpackage.aw1) ((defpackage.zv1) r4)).l, ((defpackage.aw1) ((defpackage.zv1) r5)).l) != false) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0070 A[RETURN] */
    @Override // defpackage.b1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(defpackage.cr r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.rn1
            r1 = 0
            if (r0 == 0) goto L71
            rn1 r4 = r4.c()
            r4.getClass()
            gp1 r0 = r4.getName()
            gp1 r2 = r5.getName()
            boolean r0 = defpackage.a21.h(r0, r2)
            r2 = 1
            if (r0 != 0) goto L1d
        L1b:
            r4 = r1
            goto L6e
        L1d:
            k00 r4 = r4.i()
            k00 r5 = r5.i()
        L25:
            if (r4 == 0) goto L4f
            if (r5 == 0) goto L4f
            boolean r0 = r4 instanceof defpackage.vn1
            if (r0 == 0) goto L30
            boolean r4 = r5 instanceof defpackage.vn1
            goto L6e
        L30:
            boolean r0 = r5 instanceof defpackage.vn1
            if (r0 == 0) goto L35
            goto L1b
        L35:
            boolean r0 = r4 instanceof defpackage.zv1
            if (r0 == 0) goto L51
            boolean r0 = r5 instanceof defpackage.zv1
            if (r0 == 0) goto L1b
            zv1 r4 = (defpackage.zv1) r4
            aw1 r4 = (defpackage.aw1) r4
            xo0 r4 = r4.l
            zv1 r5 = (defpackage.zv1) r5
            aw1 r5 = (defpackage.aw1) r5
            xo0 r5 = r5.l
            boolean r4 = defpackage.a21.h(r4, r5)
            if (r4 == 0) goto L1b
        L4f:
            r4 = r2
            goto L6e
        L51:
            boolean r0 = r5 instanceof defpackage.zv1
            if (r0 == 0) goto L56
            goto L1b
        L56:
            gp1 r0 = r4.getName()
            gp1 r3 = r5.getName()
            boolean r0 = defpackage.a21.h(r0, r3)
            if (r0 != 0) goto L65
            goto L1b
        L65:
            k00 r4 = r4.i()
            k00 r5 = r5.i()
            goto L25
        L6e:
            if (r4 == 0) goto L71
            return r2
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p.j(cr):boolean");
    }

    @Override // defpackage.k63
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public abstract rn1 c();
}
