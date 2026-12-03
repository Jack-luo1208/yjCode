package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v50 extends d0 {
    public final ib r;
    public final v22 s;
    public final x40 t;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public v50(defpackage.ib r11, defpackage.v22 r12, int r13) {
        /*
            r10 = this;
            java.lang.Object r0 = r11.a
            w40 r0 = (defpackage.w40) r0
            sh1 r2 = r0.a
            java.lang.Object r0 = r11.c
            r3 = r0
            k00 r3 = (defpackage.k00) r3
            v6 r4 = defpackage.js1.j
            java.lang.Object r0 = r11.b
            hp1 r0 = (defpackage.hp1) r0
            int r1 = r12.l
            gp1 r5 = defpackage.fr0.r(r0, r1)
            u22 r0 = r12.n
            r0.getClass()
            int r0 = r0.ordinal()
            if (r0 == 0) goto L34
            r1 = 1
            if (r0 == r1) goto L31
            r1 = 2
            if (r0 != r1) goto L2c
            ib3 r0 = defpackage.ib3.j
        L2a:
            r6 = r0
            goto L37
        L2c:
            defpackage.ka1.a()
            r10 = 0
            throw r10
        L31:
            ib3 r0 = defpackage.ib3.l
            goto L2a
        L34:
            ib3 r0 = defpackage.ib3.k
            goto L2a
        L37:
            boolean r7 = r12.m
            is1 r9 = defpackage.is1.t
            r1 = r10
            r8 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.r = r11
            r1.s = r12
            x40 r10 = new x40
            y0 r11 = new y0
            r12 = 11
            r11.<init>(r12, r1)
            r10.<init>(r2, r11)
            r1.t = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v50.<init>(ib, v22, int):void");
    }

    @Override // defpackage.f1
    public final List J0() {
        ib ibVar = this.r;
        List j0 = f73.j0(this.s, (vn0) ibVar.d);
        if (j0.isEmpty()) {
            return zk2.w(t40.e(this).o());
        }
        g43 g43Var = (g43) ibVar.h;
        ArrayList arrayList = new ArrayList(ws.T(j0));
        Iterator it = j0.iterator();
        while (it.hasNext()) {
            arrayList.add(g43Var.k((q22) it.next()));
        }
        return arrayList;
    }

    @Override // defpackage.o0, defpackage.d6
    public final w6 getAnnotations() {
        return this.t;
    }
}
