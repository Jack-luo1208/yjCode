package defpackage;

import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cj extends zi {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cj(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void d(View view, float f) {
    }

    private final void e(View view, float f) {
    }

    private final void f(View view, float f) {
    }

    private final void g(View view, int i) {
    }

    @Override // defpackage.zi
    public final void b(View view, float f) {
        int reactHeight;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
            case 1:
                break;
            case 2:
                ie ieVar = (ie) obj;
                if (!ieVar.i) {
                    ((c70) ieVar.k).setAlpha((f < 0.0f ? 1.0f + f : 1.0f) * 0.3f);
                    break;
                }
                break;
            case 3:
                break;
            default:
                an2 an2Var = (an2) obj;
                an2Var.G = Math.max(f, 0.0f);
                if (!an2Var.F) {
                    int i2 = an2Var.E;
                    reactHeight = an2Var.getReactHeight();
                    an2Var.s(i2, reactHeight, an2Var.w(an2Var.G), an2Var.H);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        if (r8 != 6) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0046, code lost:
    
        if (r8 != 4) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0049, code lost:
    
        if (r8 == 3) goto L31;
     */
    @Override // defpackage.zi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(android.view.View r7, int r8) {
        /*
            r6 = this;
            int r7 = r6.a
            r0 = 5
            r1 = 3
            r2 = 4
            r3 = 6
            java.lang.Object r6 = r6.b
            switch(r7) {
                case 0: goto L68;
                case 1: goto L62;
                case 2: goto L61;
                case 3: goto L2d;
                default: goto Lb;
            }
        Lb:
            an2 r6 = (defpackage.an2) r6
            if (r8 == r1) goto L16
            if (r8 == r2) goto L16
            if (r8 == r0) goto L16
            if (r8 == r3) goto L16
            goto L2c
        L16:
            if (r8 == r1) goto L1d
            if (r8 == r2) goto L1d
            if (r8 == r3) goto L1d
            goto L2c
        L1d:
            int r7 = r6.E
            int r0 = defpackage.an2.q(r6)
            int r8 = r6.v(r8)
            int r1 = r6.H
            r6.s(r7, r0, r8, r1)
        L2c:
            return
        L2d:
            j80 r6 = (defpackage.j80) r6
            int r7 = r6.a
            r0 = -1
            r4 = 1
            if (r7 == r4) goto L49
            r5 = 2
            if (r7 == r5) goto L44
            if (r7 == r1) goto L3b
            goto L4d
        L3b:
            if (r8 == r1) goto L42
            if (r8 == r2) goto L4b
            if (r8 == r3) goto L4e
            goto L4d
        L42:
            r4 = r5
            goto L4e
        L44:
            if (r8 == r1) goto L4e
            if (r8 == r2) goto L4b
            goto L4d
        L49:
            if (r8 != r1) goto L4d
        L4b:
            r4 = 0
            goto L4e
        L4d:
            r4 = r0
        L4e:
            if (r4 == r0) goto L61
            int r7 = r6.b
            if (r4 == r7) goto L61
            r6.b = r4
            java.lang.Object r6 = r6.d
            q r6 = (defpackage.q) r6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            r6.invoke(r7)
        L61:
            return
        L62:
            gj r6 = (defpackage.gj) r6
            r6.c(r8)
            return
        L68:
            if (r8 != r0) goto L6f
            wn0 r6 = (defpackage.wn0) r6
            r6.cancel()
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj.c(android.view.View, int):void");
    }
}
