package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ju0 extends tv {
    public float p0 = -1.0f;
    public int q0 = -1;
    public int r0 = -1;
    public ev s0 = this.I;
    public int t0 = 0;
    public boolean u0;

    public ju0() {
        this.Q.clear();
        this.Q.add(this.s0);
        int length = this.P.length;
        for (int i = 0; i < length; i++) {
            this.P[i] = this.s0;
        }
    }

    @Override // defpackage.tv
    public final void L(cg1 cg1Var, boolean z) {
        if (this.S == null) {
            return;
        }
        ev evVar = this.s0;
        cg1Var.getClass();
        int n = cg1.n(evVar);
        if (this.t0 == 1) {
            this.X = n;
            this.Y = 0;
            G(this.S.k());
            J(0);
            return;
        }
        this.X = 0;
        this.Y = n;
        J(this.S.n());
        G(0);
    }

    public final void M(int i) {
        this.s0.l(i);
        this.u0 = true;
    }

    public final void N(int i) {
        if (this.t0 == i) {
            return;
        }
        this.t0 = i;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        if (this.t0 == 1) {
            this.s0 = this.H;
        } else {
            this.s0 = this.I;
        }
        arrayList.add(this.s0);
        ev[] evVarArr = this.P;
        int length = evVarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            evVarArr[i2] = this.s0;
        }
    }

    @Override // defpackage.tv
    public final void b(cg1 cg1Var, boolean z) {
        uv uvVar = (uv) this.S;
        if (uvVar == null) {
            return;
        }
        Object i = uvVar.i(2);
        Object i2 = uvVar.i(4);
        tv tvVar = this.S;
        boolean z2 = tvVar != null && tvVar.o0[0] == 2;
        if (this.t0 == 0) {
            i = uvVar.i(3);
            i2 = uvVar.i(5);
            tv tvVar2 = this.S;
            z2 = tvVar2 != null && tvVar2.o0[1] == 2;
        }
        if (this.u0) {
            ev evVar = this.s0;
            if (evVar.c) {
                tt2 k = cg1Var.k(evVar);
                cg1Var.d(k, this.s0.d());
                if (this.q0 != -1) {
                    if (z2) {
                        cg1Var.f(cg1Var.k(i2), k, 0, 5);
                    }
                } else if (this.r0 != -1 && z2) {
                    tt2 k2 = cg1Var.k(i2);
                    cg1Var.f(k, cg1Var.k(i), 0, 5);
                    cg1Var.f(k2, k, 0, 5);
                }
                this.u0 = false;
                return;
            }
        }
        if (this.q0 != -1) {
            tt2 k3 = cg1Var.k(this.s0);
            cg1Var.e(k3, cg1Var.k(i), this.q0, 8);
            if (z2) {
                cg1Var.f(cg1Var.k(i2), k3, 0, 5);
                return;
            }
            return;
        }
        if (this.r0 != -1) {
            tt2 k4 = cg1Var.k(this.s0);
            tt2 k5 = cg1Var.k(i2);
            cg1Var.e(k4, k5, -this.r0, 8);
            if (z2) {
                cg1Var.f(k4, cg1Var.k(i), 0, 5);
                cg1Var.f(k5, k4, 0, 5);
                return;
            }
            return;
        }
        if (this.p0 != -1.0f) {
            tt2 k6 = cg1Var.k(this.s0);
            tt2 k7 = cg1Var.k(i2);
            float f = this.p0;
            ic l = cg1Var.l();
            l.d.g(k6, -1.0f);
            l.d.g(k7, f);
            cg1Var.c(l);
        }
    }

    @Override // defpackage.tv
    public final boolean c() {
        return true;
    }

    @Override // defpackage.tv
    public final ev i(int i) {
        int x = st2.x(i);
        if (x != 1) {
            if (x != 2) {
                if (x != 3) {
                    if (x != 4) {
                        return null;
                    }
                }
            }
            if (this.t0 == 0) {
                return this.s0;
            }
            return null;
        }
        if (this.t0 == 1) {
            return this.s0;
        }
        return null;
    }

    @Override // defpackage.tv
    public final boolean x() {
        return this.u0;
    }

    @Override // defpackage.tv
    public final boolean y() {
        return this.u0;
    }
}
