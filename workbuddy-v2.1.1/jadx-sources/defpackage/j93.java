package defpackage;

import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j93 extends im2 {
    public final ThreadLocal n;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j93(defpackage.pw r3, defpackage.vx r4) {
        /*
            r2 = this;
            k93 r0 = defpackage.k93.h
            tx r1 = r4.get(r0)
            if (r1 != 0) goto Ld
            vx r0 = r4.plus(r0)
            goto Le
        Ld:
            r0 = r4
        Le:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.n = r0
            vx r3 = r3.getContext()
            is1 r0 = defpackage.is1.l
            tx r3 = r3.get(r0)
            boolean r3 = r3 instanceof defpackage.xx
            if (r3 != 0) goto L31
            r3 = 0
            java.lang.Object r3 = defpackage.ij.d0(r4, r3)
            defpackage.ij.X(r4, r3)
            r2.Y(r4, r3)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j93.<init>(pw, vx):void");
    }

    @Override // defpackage.im2
    public final void V() {
        X();
    }

    public final boolean W() {
        boolean z = this.threadLocalIsSet && this.n.get() == null;
        this.n.remove();
        return !z;
    }

    public final void X() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.n.get();
            if (pair != null) {
                ij.X((vx) pair.h, pair.i);
            }
            this.n.remove();
        }
    }

    public final void Y(vx vxVar, Object obj) {
        this.threadLocalIsSet = true;
        this.n.set(new Pair(vxVar, obj));
    }

    @Override // defpackage.im2, defpackage.e51
    public final void f(Object obj) {
        X();
        Object Z = f00.Z(obj);
        pw pwVar = this.m;
        vx context = pwVar.getContext();
        Object d0 = ij.d0(context, null);
        j93 e0 = d0 != ij.f ? a21.e0(pwVar, context, d0) : null;
        try {
            pwVar.resumeWith(Z);
            if (e0 == null || e0.W()) {
                ij.X(context, d0);
            }
        } catch (Throwable th) {
            if (e0 == null || e0.W()) {
                ij.X(context, d0);
            }
            throw th;
        }
    }
}
