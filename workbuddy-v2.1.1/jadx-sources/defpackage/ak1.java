package defpackage;

import android.window.OnBackInvokedCallback;
import java.util.Objects;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ak1 {
    public OnBackInvokedCallback a;

    public OnBackInvokedCallback a(zj1 zj1Var) {
        Objects.requireNonNull(zj1Var);
        return new r8(1, zj1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0005, code lost:
    
        r3 = r3.findOnBackInvokedDispatcher();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(defpackage.zj1 r2, android.view.View r3, boolean r4) {
        /*
            r1 = this;
            android.window.OnBackInvokedCallback r0 = r1.a
            if (r0 == 0) goto L5
            goto Lb
        L5:
            android.window.OnBackInvokedDispatcher r3 = defpackage.t1.h(r3)
            if (r3 != 0) goto Lc
        Lb:
            return
        Lc:
            android.window.OnBackInvokedCallback r2 = r1.a(r2)
            r1.a = r2
            if (r4 == 0) goto L18
            r1 = 1000000(0xf4240, float:1.401298E-39)
            goto L19
        L18:
            r1 = 0
        L19:
            defpackage.t1.n(r3, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak1.b(zj1, android.view.View, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0005, code lost:
    
        r2 = r2.findOnBackInvokedDispatcher();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(android.view.View r2) {
        /*
            r1 = this;
            android.window.OnBackInvokedCallback r0 = r1.a
            if (r0 != 0) goto L5
            goto Lb
        L5:
            android.window.OnBackInvokedDispatcher r2 = defpackage.t1.h(r2)
            if (r2 != 0) goto Lc
        Lb:
            return
        Lc:
            android.window.OnBackInvokedCallback r0 = r1.a
            defpackage.t1.t(r2, r0)
            r2 = 0
            r1.a = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak1.c(android.view.View):void");
    }
}
