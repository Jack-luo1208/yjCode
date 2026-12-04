package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ae1 extends aw1 {
    public static final /* synthetic */ v91[] t;
    public final pg2 n;
    public final l o;
    public final qh1 p;
    public final j61 q;
    public final lh1 r;
    public final w6 s;

    static {
        v02 v02Var = new v02(ae1.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0);
        bh2 bh2Var = ah2.a;
        t = new v91[]{bh2Var.f(v02Var), st2.c(ae1.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0, bh2Var)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ae1(defpackage.l r5, defpackage.pg2 r6) {
        /*
            r4 = this;
            r5.getClass()
            java.lang.Object r0 = r5.i
            v31 r0 = (defpackage.v31) r0
            vn1 r1 = r0.o
            xo0 r2 = r6.a
            r4.<init>(r1, r2)
            r4.n = r6
            r1 = 0
            r2 = 6
            l r5 = defpackage.n20.g(r5, r4, r1, r2)
            r4.o = r5
            k50 r0 = r0.d
            w40 r0 = r0.c()
            h10 r0 = r0.c
            r0.getClass()
            kn1 r0 = defpackage.kn1.g
            java.lang.Object r0 = r5.i
            v31 r0 = (defpackage.v31) r0
            sh1 r1 = r0.a
            zd1 r2 = new zd1
            r3 = 0
            r2.<init>(r4, r3)
            r1.getClass()
            qh1 r3 = new qh1
            r3.<init>(r1, r2)
            r4.p = r3
            j61 r2 = new j61
            r2.<init>(r5, r6, r4)
            r4.q = r2
            zd1 r2 = new zd1
            r3 = 1
            r2.<init>(r4, r3)
            r1.getClass()
            lh1 r3 = new lh1
            r3.<init>(r1, r2)
            r4.r = r3
            ie r0 = r0.v
            boolean r0 = r0.i
            if (r0 == 0) goto L5b
            v6 r5 = defpackage.js1.j
            goto L5f
        L5b:
            sd1 r5 = defpackage.ij.T(r5, r6)
        L5f:
            r4.s = r5
            zd1 r5 = new zd1
            r6 = 2
            r5.<init>(r4, r6)
            r1.a(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae1.<init>(l, pg2):void");
    }

    @Override // defpackage.zv1
    public final sl1 c0() {
        return this.q;
    }

    @Override // defpackage.aw1, defpackage.n00, defpackage.m00
    public final xt2 d() {
        return new oc0(16, this);
    }

    @Override // defpackage.o0, defpackage.d6
    public final w6 getAnnotations() {
        return this.s;
    }

    @Override // defpackage.aw1, defpackage.l00
    public final String toString() {
        return "Lazy Java package fragment: " + this.l + " of module " + ((v31) this.o.i).o;
    }
}
