package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jm0 extends dv0 {
    public ig A0;
    public jv B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public float I0;
    public float J0;
    public float K0;
    public float L0;
    public float M0;
    public float N0;
    public int O0;
    public int P0;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public int U0;
    public ArrayList V0;
    public tv[] W0;
    public tv[] X0;
    public int[] Y0;
    public tv[] Z0;
    public int a1;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public boolean x0;
    public int y0;
    public int z0;

    @Override // defpackage.dv0
    public final void N() {
        for (int i = 0; i < this.q0; i++) {
            tv tvVar = this.p0[i];
            if (tvVar != null) {
                tvVar.E = true;
            }
        }
    }

    public final int O(tv tvVar, int i) {
        tv tvVar2;
        if (tvVar != null) {
            int[] iArr = tvVar.o0;
            if (iArr[1] == 3) {
                int i2 = tvVar.r;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (tvVar.y * i);
                        if (i3 != tvVar.k()) {
                            tvVar.g = true;
                            Q(iArr[0], tvVar.n(), 1, i3, tvVar);
                        }
                        return i3;
                    }
                    tvVar2 = tvVar;
                    if (i2 == 1) {
                        return tvVar2.k();
                    }
                    if (i2 == 3) {
                        return (int) ((tvVar2.n() * tvVar2.V) + 0.5f);
                    }
                }
            } else {
                tvVar2 = tvVar;
            }
            return tvVar2.k();
        }
        return 0;
    }

    public final int P(tv tvVar, int i) {
        tv tvVar2;
        if (tvVar != null) {
            int[] iArr = tvVar.o0;
            if (iArr[0] == 3) {
                int i2 = tvVar.q;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (tvVar.v * i);
                        if (i3 != tvVar.n()) {
                            tvVar.g = true;
                            Q(1, i3, iArr[1], tvVar.k(), tvVar);
                        }
                        return i3;
                    }
                    tvVar2 = tvVar;
                    if (i2 == 1) {
                        return tvVar2.n();
                    }
                    if (i2 == 3) {
                        return (int) ((tvVar2.k() * tvVar2.V) + 0.5f);
                    }
                }
            } else {
                tvVar2 = tvVar;
            }
            return tvVar2.n();
        }
        return 0;
    }

    public final void Q(int i, int i2, int i3, int i4, tv tvVar) {
        jv jvVar;
        tv tvVar2;
        ig igVar = this.A0;
        while (true) {
            jvVar = this.B0;
            if (jvVar != null || (tvVar2 = this.S) == null) {
                break;
            } else {
                this.B0 = ((uv) tvVar2).t0;
            }
        }
        igVar.a = i;
        igVar.b = i3;
        igVar.c = i2;
        igVar.d = i4;
        jvVar.b(tvVar, igVar);
        tvVar.J(igVar.e);
        tvVar.G(igVar.f);
        tvVar.D = igVar.h;
        tvVar.D(igVar.g);
    }

    @Override // defpackage.tv
    public final void b(cg1 cg1Var, boolean z) {
        tv tvVar;
        float f;
        int i;
        ArrayList arrayList = this.V0;
        super.b(cg1Var, z);
        tv tvVar2 = this.S;
        boolean z2 = tvVar2 != null && ((uv) tvVar2).u0;
        int i2 = this.S0;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    ((im0) arrayList.get(i3)).b(i3, z2, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 == 2 && this.Y0 != null && this.X0 != null && this.W0 != null) {
                for (int i4 = 0; i4 < this.a1; i4++) {
                    this.Z0[i4].A();
                }
                int[] iArr = this.Y0;
                int i5 = iArr[0];
                int i6 = iArr[1];
                float f2 = this.I0;
                tv tvVar3 = null;
                int i7 = 0;
                while (i7 < i5) {
                    if (z2) {
                        i = (i5 - i7) - 1;
                        f = 1.0f - this.I0;
                    } else {
                        f = f2;
                        i = i7;
                    }
                    tv tvVar4 = this.X0[i];
                    if (tvVar4 != null) {
                        ev evVar = tvVar4.H;
                        if (tvVar4.f0 != 8) {
                            if (i7 == 0) {
                                tvVar4.f(evVar, this.H, this.v0);
                                tvVar4.h0 = this.C0;
                                tvVar4.c0 = f;
                            }
                            if (i7 == i5 - 1) {
                                tvVar4.f(tvVar4.J, this.J, this.w0);
                            }
                            if (i7 > 0 && tvVar3 != null) {
                                ev evVar2 = tvVar3.J;
                                tvVar4.f(evVar, evVar2, this.O0);
                                tvVar3.f(evVar2, evVar, 0);
                            }
                            tvVar3 = tvVar4;
                        }
                    }
                    i7++;
                    f2 = f;
                }
                for (int i8 = 0; i8 < i6; i8++) {
                    tv tvVar5 = this.W0[i8];
                    if (tvVar5 != null) {
                        ev evVar3 = tvVar5.I;
                        if (tvVar5.f0 != 8) {
                            if (i8 == 0) {
                                tvVar5.f(evVar3, this.I, this.r0);
                                tvVar5.i0 = this.D0;
                                tvVar5.d0 = this.J0;
                            }
                            if (i8 == i6 - 1) {
                                tvVar5.f(tvVar5.K, this.K, this.s0);
                            }
                            if (i8 > 0 && tvVar3 != null) {
                                ev evVar4 = tvVar3.K;
                                tvVar5.f(evVar3, evVar4, this.P0);
                                tvVar3.f(evVar4, evVar3, 0);
                            }
                            tvVar3 = tvVar5;
                        }
                    }
                }
                for (int i9 = 0; i9 < i5; i9++) {
                    for (int i10 = 0; i10 < i6; i10++) {
                        int i11 = (i10 * i5) + i9;
                        if (this.U0 == 1) {
                            i11 = (i9 * i6) + i10;
                        }
                        tv[] tvVarArr = this.Z0;
                        if (i11 < tvVarArr.length && (tvVar = tvVarArr[i11]) != null && tvVar.f0 != 8) {
                            tv tvVar6 = this.X0[i9];
                            tv tvVar7 = this.W0[i10];
                            if (tvVar != tvVar6) {
                                tvVar.f(tvVar.H, tvVar6.H, 0);
                                tvVar.f(tvVar.J, tvVar6.J, 0);
                            }
                            if (tvVar != tvVar7) {
                                tvVar.f(tvVar.I, tvVar7.I, 0);
                                tvVar.f(tvVar.K, tvVar7.K, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((im0) arrayList.get(0)).b(0, z2, true);
        }
        this.x0 = false;
    }
}
