package defpackage;

import android.os.Build;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uy0 {
    public static uy0 q;
    public static ry0 r;
    public final qs2 a;
    public final ty0 b;
    public final tw2 c;
    public final u70 d;
    public xi1 e;
    public jp0 f;
    public jp0 g;
    public xi1 h;
    public jp0 i;
    public x10 j;
    public ro1 k;
    public pz1 l;
    public sz1 m;
    public qc n;
    public qx1 o;
    public AnimatedFactoryV2Impl p;

    public uy0(ty0 ty0Var) {
        ir0.d0();
        this.b = ty0Var;
        gr0 gr0Var = ty0Var.t;
        gr0Var.getClass();
        ExecutorService executorService = (ExecutorService) ty0Var.g.l;
        executorService.getClass();
        qs2 qs2Var = new qs2();
        qs2Var.h = executorService;
        qs2Var.i = new ArrayDeque();
        this.a = qs2Var;
        this.c = new tw2(ty0Var.v);
        ir0.d0();
        this.d = ty0Var.e;
        if (gr0Var.h) {
            ((hy0) hy0.d.getValue()).c = true;
        }
    }

    public final ky a() {
        if (this.e == null) {
            ty0 ty0Var = this.b;
            ms1 ms1Var = ty0Var.w;
            gr0 gr0Var = ty0Var.t;
            e10 e10Var = ty0Var.a;
            ls1 ls1Var = ty0Var.k;
            gr0Var.getClass();
            gr0Var.getClass();
            ms1Var.getClass();
            xi1 xi1Var = new xi1(new ls1(15), e10Var);
            ls1Var.getClass();
            this.e = xi1Var;
        }
        return this.e;
    }

    public final jp0 b() {
        if (this.i == null) {
            ty0 ty0Var = this.b;
            ty0Var.getClass();
            if (this.h == null) {
                tz tzVar = ty0Var.f;
                ls1 ls1Var = ty0Var.k;
                xi1 xi1Var = new xi1(new is1(18), tzVar);
                ls1Var.getClass();
                this.h = xi1Var;
            }
            xi1 xi1Var2 = this.h;
            ks1 ks1Var = ty0Var.h;
            ks1Var.getClass();
            this.i = new jp0(xi1Var2, 6, new fd0(ks1Var, 0));
        }
        return this.i;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 ry0, still in use, count: 6, list:
          (r2v0 ry0) from 0x019b: MOVE (r21v0 ry0) = (r2v0 ry0)
          (r2v0 ry0) from 0x016a: MOVE (r21v2 ry0) = (r2v0 ry0)
          (r2v0 ry0) from 0x00d3: MOVE (r21v4 ry0) = (r2v0 ry0)
          (r2v0 ry0) from 0x0086: MOVE (r21v6 ry0) = (r2v0 ry0)
          (r2v0 ry0) from 0x0089: MOVE (r21v7 ry0) = (r2v0 ry0)
          (r2v0 ry0) from 0x006a: MOVE (r21v10 ry0) = (r2v0 ry0)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final defpackage.ry0 c() {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy0.c():ry0");
    }

    public final px1 d() {
        qc qcVar;
        if (this.n == null) {
            fy1 fy1Var = this.b.m;
            qx1 e = e();
            fy1Var.getClass();
            e.getClass();
            tw2 tw2Var = this.c;
            tw2Var.getClass();
            if (Build.VERSION.SDK_INT >= 31) {
                yh a = fy1Var.a();
                a.getClass();
                qcVar = new k7(a, tw2Var);
            } else {
                qcVar = new qc(fy1Var.a(), tw2Var);
            }
            this.n = qcVar;
        }
        return this.n;
    }

    public final qx1 e() {
        rc rcVar;
        if (this.o == null) {
            ty0 ty0Var = this.b;
            fy1 fy1Var = ty0Var.m;
            gr0 gr0Var = ty0Var.t;
            gr0Var.getClass();
            ks1 ks1Var = (ks1) gr0Var.k;
            fy1Var.getClass();
            ks1Var.getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                d10 d10Var = new d10(fr0.i(fy1Var), ks1Var, fy1Var.a(), new rx1(0));
                yh a = fy1Var.a();
                a.getClass();
                rcVar = new rc(a, ks1Var, d10Var);
            } else {
                d10 d10Var2 = new d10(fr0.i(fy1Var), ks1Var, fy1Var.a(), new rx1(1));
                yh a2 = fy1Var.a();
                a2.getClass();
                rcVar = new rc(a2, ks1Var, d10Var2);
            }
            this.o = rcVar;
        }
        return this.o;
    }
}
