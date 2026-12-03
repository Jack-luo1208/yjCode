package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f50 extends p {
    public final /* synthetic */ int c = 0;
    public final qh1 d;
    public final /* synthetic */ o e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f50(defpackage.g50 r4) {
        /*
            r3 = this;
            r0 = 0
            r3.c = r0
            r3.e = r4
            ib r0 = r4.s
            java.lang.Object r1 = r0.a
            w40 r1 = (defpackage.w40) r1
            sh1 r1 = r1.a
            r3.<init>(r1)
            java.lang.Object r0 = r0.a
            w40 r0 = (defpackage.w40) r0
            sh1 r0 = r0.a
            a50 r1 = new a50
            r2 = 6
            r1.<init>(r4, r2)
            r0.getClass()
            qh1 r4 = new qh1
            r4.<init>(r0, r1)
            r3.d = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f50.<init>(g50):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f50(defpackage.ud1 r4) {
        /*
            r3 = this;
            r0 = 1
            r3.c = r0
            r3.e = r4
            l r0 = r4.q
            java.lang.Object r1 = r0.i
            v31 r1 = (defpackage.v31) r1
            sh1 r1 = r1.a
            r3.<init>(r1)
            java.lang.Object r0 = r0.i
            v31 r0 = (defpackage.v31) r0
            sh1 r0 = r0.a
            td1 r1 = new td1
            r2 = 2
            r1.<init>(r4, r2)
            r0.getClass()
            qh1 r4 = new qh1
            r4.<init>(r0, r1)
            r3.d = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f50.<init>(ud1):void");
    }

    @Override // defpackage.k63
    public final boolean a() {
        switch (this.c) {
        }
        return true;
    }

    @Override // defpackage.p, defpackage.k63
    public final cr c() {
        int i = this.c;
        o oVar = this.e;
        switch (i) {
            case 0:
                return (g50) oVar;
            default:
                return (ud1) oVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0109, code lost:
    
        if (r4 == null) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0297  */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.Collection] */
    @Override // defpackage.b1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Collection e() {
        /*
            Method dump skipped, instructions count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f50.e():java.util.Collection");
    }

    @Override // defpackage.b1
    public final is1 g() {
        switch (this.c) {
            case 0:
                return is1.t;
            default:
                return ((v31) ((ud1) this.e).q.i).m;
        }
    }

    @Override // defpackage.k63
    public final List getParameters() {
        switch (this.c) {
        }
        return (List) this.d.invoke();
    }

    @Override // defpackage.p
    /* renamed from: m */
    public final rn1 c() {
        int i = this.c;
        o oVar = this.e;
        switch (i) {
            case 0:
                return (g50) oVar;
            default:
                return (ud1) oVar;
        }
    }

    public final String toString() {
        int i = this.c;
        o oVar = this.e;
        switch (i) {
            case 0:
                String str = ((g50) oVar).getName().h;
                str.getClass();
                return str;
            default:
                String b = ((ud1) oVar).getName().b();
                b.getClass();
                return b;
        }
    }
}
