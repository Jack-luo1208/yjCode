package defpackage;

/* loaded from: classes.dex */
public final class b91 implements jr0 {
    public final /* synthetic */ int h = 0;
    public final d91 i;
    public final c91 j;

    public b91(c91 c91Var, d91 d91Var) {
        this.j = c91Var;
        this.i = d91Var;
    }

    public b91(d91 d91Var, c91 c91Var) {
        this.i = d91Var;
        this.j = c91Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x003c, code lost:
    
        if (((defpackage.wc1) r0.c) == defpackage.wc1.MULTIFILE_CLASS_PART) goto L12;
     */
    @Override // defpackage.jr0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke() {
        /*
            r4 = this;
            int r0 = r4.h
            c91 r1 = r4.j
            d91 r4 = r4.i
            switch(r0) {
                case 0: goto L20;
                default: goto L9;
            }
        L9:
            zg2 r0 = r1.d
            v91[] r1 = defpackage.c91.g
            r2 = 1
            r1 = r1[r2]
            java.lang.Object r0 = r0.invoke()
            r0.getClass()
            sl1 r0 = (defpackage.sl1) r0
            g81 r1 = defpackage.g81.h
            java.util.List r4 = r4.s(r0, r1)
            return r4
        L20:
            zg2 r0 = r1.c
            v91[] r1 = defpackage.c91.g
            r2 = 0
            r1 = r1[r2]
            java.lang.Object r0 = r0.invoke()
            wg2 r0 = (defpackage.wg2) r0
            r1 = 0
            if (r0 == 0) goto L3f
            xv0 r0 = r0.b
            java.lang.Object r2 = r0.h
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r0.c
            wc1 r0 = (defpackage.wc1) r0
            wc1 r3 = defpackage.wc1.MULTIFILE_CLASS_PART
            if (r0 != r3) goto L3f
            goto L40
        L3f:
            r2 = r1
        L40:
            if (r2 == 0) goto L5d
            int r0 = r2.length()
            if (r0 <= 0) goto L5d
            java.lang.Class r4 = r4.i
            java.lang.ClassLoader r4 = r4.getClassLoader()
            r0 = 47
            r1 = 46
            java.lang.String r0 = r2.replace(r0, r1)
            r0.getClass()
            java.lang.Class r1 = r4.loadClass(r0)
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b91.invoke():java.lang.Object");
    }
}
