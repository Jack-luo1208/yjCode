package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class qw0 {
    static {
        nl nlVar = nl.k;
        nb0.m("\"\\");
        nb0.m("\t ,=");
    }

    public static final boolean a(xi2 xi2Var) {
        if (a21.h((String) xi2Var.i.k, "HEAD")) {
            return false;
        }
        int i = xi2Var.l;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || ka3.j(xi2Var) != -1) {
            return true;
        }
        String c = xi2Var.n.c("Transfer-Encoding");
        if (c == null) {
            c = null;
        }
        return "chunked".equalsIgnoreCase(c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01bc, code lost:
    
        if (defpackage.ka3.f.b(r0) == false) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(defpackage.ww r35, defpackage.sw0 r36, defpackage.xu0 r37) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qw0.b(ww, sw0, xu0):void");
    }
}
