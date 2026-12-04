package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sl0 extends tl0 {
    public final j11[] c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public sl0(int r6, defpackage.j11[] r7) {
        /*
            r5 = this;
            r0 = 0
            if (r7 == 0) goto L26
            int r1 = r7.length
            r2 = 1
            int r1 = r1 - r2
            if (r1 != 0) goto L9
            goto L13
        L9:
            r3 = 31
        Lb:
            if (r3 < 0) goto L1c
            int r4 = r2 << r3
            r4 = r4 & r1
            if (r4 == 0) goto L19
            int r2 = r2 + r3
        L13:
            r5.<init>(r6, r2)
            r5.c = r7
            return
        L19:
            int r3 = r3 + (-1)
            goto Lb
        L1c:
            java.lang.String r5 = "Empty enum: "
            java.lang.Class r6 = r7.getClass()
            defpackage.ka1.h(r5, r6)
            throw r0
        L26:
            java.lang.String r5 = "Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null"
            defpackage.ya.i(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl0.<init>(int, j11[]):void");
    }

    @Override // defpackage.tl0
    public final Object c(int i) {
        int i2 = (1 << this.b) - 1;
        int i3 = this.a;
        int i4 = (i & (i2 << i3)) >> i3;
        for (j11 j11Var : this.c) {
            if (j11Var.a() == i4) {
                return j11Var;
            }
        }
        return null;
    }
}
