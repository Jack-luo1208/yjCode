package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hf extends dv0 {
    public int r0;
    public boolean s0;
    public int t0;
    public boolean u0;

    public final boolean O() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.q0;
            if (i4 >= i) {
                break;
            }
            tv tvVar = this.p0[i4];
            if ((this.s0 || tvVar.c()) && ((((i2 = this.r0) == 0 || i2 == 1) && !tvVar.x()) || (((i3 = this.r0) == 2 || i3 == 3) && !tvVar.y()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int i5 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.q0; i6++) {
            tv tvVar2 = this.p0[i6];
            if (this.s0 || tvVar2.c()) {
                if (!z2) {
                    int i7 = this.r0;
                    if (i7 == 0) {
                        i5 = tvVar2.i(2).d();
                    } else if (i7 == 1) {
                        i5 = tvVar2.i(4).d();
                    } else if (i7 == 2) {
                        i5 = tvVar2.i(3).d();
                    } else if (i7 == 3) {
                        i5 = tvVar2.i(5).d();
                    }
                    z2 = true;
                }
                int i8 = this.r0;
                if (i8 == 0) {
                    i5 = Math.min(i5, tvVar2.i(2).d());
                } else if (i8 == 1) {
                    i5 = Math.max(i5, tvVar2.i(4).d());
                } else if (i8 == 2) {
                    i5 = Math.min(i5, tvVar2.i(3).d());
                } else if (i8 == 3) {
                    i5 = Math.max(i5, tvVar2.i(5).d());
                }
            }
        }
        int i9 = i5 + this.t0;
        int i10 = this.r0;
        if (i10 == 0 || i10 == 1) {
            E(i9, i9);
        } else {
            F(i9, i9);
        }
        this.u0 = true;
        return true;
    }

    public final int P() {
        int i = this.r0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // defpackage.tv
    public final void b(cg1 cg1Var, boolean z) {
        boolean z2;
        int i;
        int i2;
        ev[] evVarArr = this.P;
        ev evVar = this.H;
        evVarArr[0] = evVar;
        int i3 = 2;
        ev evVar2 = this.I;
        evVarArr[2] = evVar2;
        ev evVar3 = this.J;
        evVarArr[1] = evVar3;
        ev evVar4 = this.K;
        evVarArr[3] = evVar4;
        for (ev evVar5 : evVarArr) {
            evVar5.i = cg1Var.k(evVar5);
        }
        int i4 = this.r0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        ev evVar6 = evVarArr[i4];
        if (!this.u0) {
            O();
        }
        if (this.u0) {
            this.u0 = false;
            int i5 = this.r0;
            if (i5 == 0 || i5 == 1) {
                cg1Var.d(evVar.i, this.X);
                cg1Var.d(evVar3.i, this.X);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    cg1Var.d(evVar2.i, this.Y);
                    cg1Var.d(evVar4.i, this.Y);
                    return;
                }
                return;
            }
        }
        for (int i6 = 0; i6 < this.q0; i6++) {
            tv tvVar = this.p0[i6];
            if ((this.s0 || tvVar.c()) && ((((i2 = this.r0) == 0 || i2 == 1) && tvVar.o0[0] == 3 && tvVar.H.f != null && tvVar.J.f != null) || ((i2 == 2 || i2 == 3) && tvVar.o0[1] == 3 && tvVar.I.f != null && tvVar.K.f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = evVar.g() || evVar3.g();
        boolean z4 = evVar2.g() || evVar4.g();
        int i7 = !(!z2 && (((i = this.r0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.q0) {
            tv tvVar2 = this.p0[i8];
            if (this.s0 || tvVar2.c()) {
                tt2 k = cg1Var.k(tvVar2.P[this.r0]);
                ev[] evVarArr2 = tvVar2.P;
                int i9 = this.r0;
                ev evVar7 = evVarArr2[i9];
                evVar7.i = k;
                ev evVar8 = evVar7.f;
                int i10 = (evVar8 == null || evVar8.d != this) ? 0 : evVar7.g;
                if (i9 == 0 || i9 == i3) {
                    tt2 tt2Var = evVar6.i;
                    int i11 = this.t0 - i10;
                    ic l = cg1Var.l();
                    tt2 m = cg1Var.m();
                    m.k = 0;
                    l.c(tt2Var, k, m, i11);
                    cg1Var.c(l);
                } else {
                    tt2 tt2Var2 = evVar6.i;
                    int i12 = this.t0 + i10;
                    ic l2 = cg1Var.l();
                    tt2 m2 = cg1Var.m();
                    m2.k = 0;
                    l2.b(tt2Var2, k, m2, i12);
                    cg1Var.c(l2);
                }
                cg1Var.e(evVar6.i, k, this.t0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.r0;
        if (i13 == 0) {
            cg1Var.e(evVar3.i, evVar.i, 0, 8);
            cg1Var.e(evVar.i, this.S.J.i, 0, 4);
            cg1Var.e(evVar.i, this.S.H.i, 0, 0);
            return;
        }
        if (i13 == 1) {
            cg1Var.e(evVar.i, evVar3.i, 0, 8);
            cg1Var.e(evVar.i, this.S.H.i, 0, 4);
            cg1Var.e(evVar.i, this.S.J.i, 0, 0);
        } else if (i13 == 2) {
            cg1Var.e(evVar4.i, evVar2.i, 0, 8);
            cg1Var.e(evVar2.i, this.S.K.i, 0, 4);
            cg1Var.e(evVar2.i, this.S.I.i, 0, 0);
        } else if (i13 == 3) {
            cg1Var.e(evVar2.i, evVar4.i, 0, 8);
            cg1Var.e(evVar2.i, this.S.I.i, 0, 4);
            cg1Var.e(evVar2.i, this.S.K.i, 0, 0);
        }
    }

    @Override // defpackage.tv
    public final boolean c() {
        return true;
    }

    @Override // defpackage.tv
    public final String toString() {
        String o = st2.o(new StringBuilder("[Barrier] "), this.g0, " {");
        for (int i = 0; i < this.q0; i++) {
            tv tvVar = this.p0[i];
            if (i > 0) {
                o = o.concat(", ");
            }
            o = o + tvVar.g0;
        }
        return o.concat("}");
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
