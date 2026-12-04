package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class r extends e51 implements pw, ey {
    public final vx l;

    public r(vx vxVar, boolean z) {
        super(z);
        A((u41) vxVar.get(is1.q));
        this.l = vxVar.plus(this);
    }

    @Override // defpackage.e51
    public final void I(Object obj) {
        if (obj instanceof vt) {
            vt.b.get((vt) obj);
        }
    }

    public final void U(hy hyVar, r rVar, Function2 function2) {
        Object invoke;
        int ordinal = hyVar.ordinal();
        if (ordinal == 0) {
            try {
                ij.Y(Unit.INSTANCE, a21.G(a21.s(rVar, this, function2)));
                return;
            } finally {
                th = th;
                if (th instanceof f80) {
                    th = ((f80) th).h;
                }
                resumeWith(f73.q(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                function2.getClass();
                a21.G(a21.s(rVar, this, function2)).resumeWith(Unit.INSTANCE);
                return;
            }
            if (ordinal != 3) {
                ka1.a();
                return;
            }
            try {
                vx vxVar = this.l;
                Object d0 = ij.d0(vxVar, null);
                try {
                    if (function2 instanceof mf) {
                        f73.k(function2);
                        invoke = function2.invoke(rVar, this);
                    } else {
                        invoke = a21.h0(function2, rVar, this);
                    }
                    ij.X(vxVar, d0);
                    if (invoke != fy.h) {
                        resumeWith(invoke);
                    }
                } catch (Throwable th) {
                    ij.X(vxVar, d0);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // defpackage.ey
    public final vx a() {
        return this.l;
    }

    @Override // defpackage.pw
    public final vx getContext() {
        return this.l;
    }

    @Override // defpackage.e51
    public final String k() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // defpackage.pw
    public final void resumeWith(Object obj) {
        Throwable a = dj2.a(obj);
        if (a != null) {
            obj = new vt(a, false);
        }
        Object F = F(obj);
        if (F == bq1.g) {
            return;
        }
        f(F);
    }

    @Override // defpackage.e51
    public final void z(qf qfVar) {
        bq1.B(this.l, qfVar);
    }
}
