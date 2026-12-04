package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bb3 extends ql1 {
    public final /* synthetic */ int c = 1;
    public final int d;

    public bb3() {
        super("must have exactly 2 value parameters", 1);
        this.d = 2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bb3(int r4) {
        /*
            r3 = this;
            r0 = 0
            r3.c = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "must have at least "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r1 = " value parameter"
            r0.append(r1)
            r1 = 1
            if (r4 <= r1) goto L18
            java.lang.String r2 = "s"
            goto L1a
        L18:
            java.lang.String r2 = ""
        L1a:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0, r1)
            r3.d = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb3.<init>(int):void");
    }

    @Override // defpackage.ap
    public final boolean c(r31 r31Var) {
        int i = this.c;
        int i2 = this.d;
        switch (i) {
            case 0:
                if (r31Var.f0().size() >= i2) {
                    break;
                }
                break;
            default:
                if (r31Var.f0().size() == i2) {
                    break;
                }
                break;
        }
        return true;
    }
}
