package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class im0 {
    public int a;
    public ev d;
    public ev e;
    public ev f;
    public ev g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int q;
    public final /* synthetic */ jm0 r;
    public tv b = null;
    public int c = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;

    public im0(jm0 jm0Var, int i, ev evVar, ev evVar2, ev evVar3, ev evVar4, int i2) {
        this.r = jm0Var;
        this.a = i;
        this.d = evVar;
        this.e = evVar2;
        this.f = evVar3;
        this.g = evVar4;
        this.h = jm0Var.v0;
        this.i = jm0Var.r0;
        this.j = jm0Var.w0;
        this.k = jm0Var.s0;
        this.q = i2;
    }

    public final void a(tv tvVar) {
        int i = this.a;
        int i2 = this.q;
        jm0 jm0Var = this.r;
        if (i == 0) {
            int P = jm0Var.P(tvVar, i2);
            if (tvVar.o0[0] == 3) {
                this.p++;
                P = 0;
            }
            this.l = P + (tvVar.f0 != 8 ? jm0Var.O0 : 0) + this.l;
            int O = jm0Var.O(tvVar, this.q);
            if (this.b == null || this.c < O) {
                this.b = tvVar;
                this.c = O;
                this.m = O;
            }
        } else {
            int P2 = jm0Var.P(tvVar, i2);
            int O2 = jm0Var.O(tvVar, this.q);
            if (tvVar.o0[1] == 3) {
                this.p++;
                O2 = 0;
            }
            this.m = O2 + (tvVar.f0 != 8 ? jm0Var.P0 : 0) + this.m;
            if (this.b == null || this.c < P2) {
                this.b = tvVar;
                this.c = P2;
                this.l = P2;
            }
        }
        this.o++;
    }

    public final void b(int i, boolean z, boolean z2) {
        jm0 jm0Var;
        int i2;
        int i3;
        tv tvVar;
        char c;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = this.o;
        int i10 = 0;
        while (true) {
            jm0Var = this.r;
            if (i10 >= i9 || (i8 = this.n + i10) >= jm0Var.a1) {
                break;
            }
            tv tvVar2 = jm0Var.Z0[i8];
            if (tvVar2 != null) {
                tvVar2.A();
            }
            i10++;
        }
        if (i9 == 0 || this.b == null) {
            return;
        }
        boolean z3 = z2 && i == 0;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = this.n + (z ? (i9 - 1) - i13 : i13);
            if (i14 >= jm0Var.a1) {
                break;
            }
            if (jm0Var.Z0[i14].f0 == 0) {
                if (i11 == -1) {
                    i11 = i13;
                }
                i12 = i13;
            }
        }
        int i15 = this.a;
        tv tvVar3 = this.b;
        if (i15 != 0) {
            tvVar3.h0 = jm0Var.C0;
            ev evVar = tvVar3.H;
            ev evVar2 = tvVar3.J;
            int i16 = this.h;
            if (i > 0) {
                i16 += jm0Var.O0;
            }
            if (z) {
                evVar2.a(this.f, i16);
                if (z2) {
                    evVar.a(this.d, this.j);
                }
                if (i > 0) {
                    this.f.d.H.a(evVar2, 0);
                }
            } else {
                evVar.a(this.d, i16);
                if (z2) {
                    evVar2.a(this.f, this.j);
                }
                if (i > 0) {
                    this.d.d.J.a(evVar, 0);
                }
            }
            tv tvVar4 = null;
            int i17 = 0;
            while (i17 < i9) {
                int i18 = this.n + i17;
                if (i18 >= jm0Var.a1) {
                    return;
                }
                tv tvVar5 = jm0Var.Z0[i18];
                if (i17 == 0) {
                    tvVar5.f(tvVar5.I, this.e, this.i);
                    int i19 = jm0Var.D0;
                    float f = jm0Var.J0;
                    if (this.n == 0) {
                        i3 = jm0Var.F0;
                        i2 = -1;
                        if (i3 != -1) {
                            f = jm0Var.L0;
                            i19 = i3;
                            tvVar5.i0 = i19;
                            tvVar5.d0 = f;
                        }
                    } else {
                        i2 = -1;
                    }
                    if (z2 && (i3 = jm0Var.H0) != i2) {
                        f = jm0Var.N0;
                        i19 = i3;
                    }
                    tvVar5.i0 = i19;
                    tvVar5.d0 = f;
                }
                if (i17 == i9 - 1) {
                    tvVar5.f(tvVar5.K, this.g, this.k);
                }
                if (tvVar4 != null) {
                    ev evVar3 = tvVar4.K;
                    ev evVar4 = tvVar5.I;
                    evVar4.a(evVar3, jm0Var.P0);
                    if (i17 == i11) {
                        int i20 = this.i;
                        if (evVar4.h()) {
                            evVar4.h = i20;
                        }
                    }
                    evVar3.a(evVar4, 0);
                    if (i17 == i12 + 1) {
                        int i21 = this.k;
                        if (evVar3.h()) {
                            evVar3.h = i21;
                        }
                    }
                }
                if (tvVar5 != tvVar3) {
                    int i22 = jm0Var.Q0;
                    if (!z) {
                        if (i22 == 0) {
                            tvVar5.H.a(evVar, 0);
                        } else if (i22 == 1) {
                            tvVar5.J.a(evVar2, 0);
                        } else if (i22 == 2) {
                            if (z3) {
                                tvVar5.H.a(this.d, this.h);
                                tvVar5.J.a(this.f, this.j);
                            } else {
                                tvVar5.H.a(evVar, 0);
                                tvVar5.J.a(evVar2, 0);
                            }
                        }
                        i17++;
                        tvVar4 = tvVar5;
                    } else if (i22 == 0) {
                        tvVar5.J.a(evVar2, 0);
                    } else if (i22 == 1) {
                        tvVar5.H.a(evVar, 0);
                    } else if (i22 == 2) {
                        tvVar5.H.a(evVar, 0);
                        tvVar5.J.a(evVar2, 0);
                    }
                }
                i17++;
                tvVar4 = tvVar5;
            }
            return;
        }
        tvVar3.i0 = jm0Var.D0;
        ev evVar5 = tvVar3.K;
        ev evVar6 = tvVar3.I;
        int i23 = this.i;
        if (i > 0) {
            i23 += jm0Var.P0;
        }
        evVar6.a(this.e, i23);
        if (z2) {
            evVar5.a(this.g, this.k);
        }
        if (i > 0) {
            this.e.d.K.a(evVar6, 0);
        }
        if (jm0Var.R0 == 3 && !tvVar3.D) {
            for (int i24 = 0; i24 < i9; i24++) {
                int i25 = this.n + (z ? (i9 - 1) - i24 : i24);
                if (i25 >= jm0Var.a1) {
                    break;
                }
                tvVar = jm0Var.Z0[i25];
                if (tvVar.D) {
                    break;
                }
            }
        }
        tvVar = tvVar3;
        int i26 = 0;
        tv tvVar6 = null;
        while (i26 < i9) {
            int i27 = z ? (i9 - 1) - i26 : i26;
            int i28 = this.n + i27;
            if (i28 >= jm0Var.a1) {
                return;
            }
            tv tvVar7 = jm0Var.Z0[i28];
            if (i26 == 0) {
                tvVar7.f(tvVar7.H, this.d, this.h);
            }
            if (i27 == 0) {
                int i29 = jm0Var.C0;
                float f2 = jm0Var.I0;
                if (z) {
                    f2 = 1.0f - f2;
                }
                if (this.n == 0) {
                    i7 = jm0Var.E0;
                    i4 = i29;
                    i5 = -1;
                    if (i7 != -1) {
                        f2 = jm0Var.K0;
                        if (z) {
                            f2 = 1.0f - f2;
                        }
                        i6 = i7;
                        tvVar7.h0 = i6;
                        tvVar7.c0 = f2;
                    }
                } else {
                    i4 = i29;
                    i5 = -1;
                }
                if (!z2 || (i7 = jm0Var.G0) == i5) {
                    i6 = i4;
                    tvVar7.h0 = i6;
                    tvVar7.c0 = f2;
                } else {
                    float f3 = jm0Var.M0;
                    if (z) {
                        f3 = 1.0f - f3;
                    }
                    f2 = f3;
                    i6 = i7;
                    tvVar7.h0 = i6;
                    tvVar7.c0 = f2;
                }
            }
            if (i26 == i9 - 1) {
                tvVar7.f(tvVar7.J, this.f, this.j);
            }
            if (tvVar6 != null) {
                ev evVar7 = tvVar6.J;
                ev evVar8 = tvVar7.H;
                evVar8.a(evVar7, jm0Var.O0);
                if (i26 == i11) {
                    int i30 = this.h;
                    if (evVar8.h()) {
                        evVar8.h = i30;
                    }
                }
                evVar7.a(evVar8, 0);
                if (i26 == i12 + 1) {
                    int i31 = this.j;
                    if (evVar7.h()) {
                        evVar7.h = i31;
                    }
                }
            }
            if (tvVar7 != tvVar3) {
                int i32 = jm0Var.R0;
                c = 3;
                if (i32 == 3 && tvVar.D && tvVar7 != tvVar && tvVar7.D) {
                    tvVar7.L.a(tvVar.L, 0);
                } else if (i32 == 0) {
                    tvVar7.I.a(evVar6, 0);
                } else if (i32 == 1) {
                    tvVar7.K.a(evVar5, 0);
                } else if (z3) {
                    tvVar7.I.a(this.e, this.i);
                    tvVar7.K.a(this.g, this.k);
                } else {
                    tvVar7.I.a(evVar6, 0);
                    tvVar7.K.a(evVar5, 0);
                }
            } else {
                c = 3;
            }
            i26++;
            tvVar6 = tvVar7;
        }
    }

    public final int c() {
        int i = this.a;
        int i2 = this.m;
        return i == 1 ? i2 - this.r.P0 : i2;
    }

    public final int d() {
        int i = this.a;
        int i2 = this.l;
        return i == 0 ? i2 - this.r.O0 : i2;
    }

    public final void e(int i) {
        jm0 jm0Var;
        int i2;
        int i3 = this.p;
        if (i3 == 0) {
            return;
        }
        int i4 = this.o;
        int i5 = i / i3;
        int i6 = 0;
        while (true) {
            jm0Var = this.r;
            if (i6 >= i4 || (i2 = this.n + i6) >= jm0Var.a1) {
                break;
            }
            tv tvVar = jm0Var.Z0[i2];
            if (this.a == 0) {
                if (tvVar != null) {
                    int[] iArr = tvVar.o0;
                    if (iArr[0] == 3 && tvVar.q == 0) {
                        jm0Var.Q(1, i5, iArr[1], tvVar.k(), tvVar);
                    }
                }
            } else if (tvVar != null) {
                int[] iArr2 = tvVar.o0;
                if (iArr2[1] == 3 && tvVar.r == 0) {
                    int i7 = i5;
                    jm0Var.Q(iArr2[0], tvVar.n(), 1, i7, tvVar);
                    i5 = i7;
                }
            }
            i6++;
        }
        this.l = 0;
        this.m = 0;
        this.b = null;
        this.c = 0;
        int i8 = this.o;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.n + i9;
            if (i10 >= jm0Var.a1) {
                return;
            }
            tv tvVar2 = jm0Var.Z0[i10];
            if (this.a == 0) {
                int n = tvVar2.n();
                int i11 = jm0Var.O0;
                if (tvVar2.f0 == 8) {
                    i11 = 0;
                }
                this.l = n + i11 + this.l;
                int O = jm0Var.O(tvVar2, this.q);
                if (this.b == null || this.c < O) {
                    this.b = tvVar2;
                    this.c = O;
                    this.m = O;
                }
            } else {
                int P = jm0Var.P(tvVar2, this.q);
                int O2 = jm0Var.O(tvVar2, this.q);
                int i12 = jm0Var.P0;
                if (tvVar2.f0 == 8) {
                    i12 = 0;
                }
                this.m = O2 + i12 + this.m;
                if (this.b == null || this.c < P) {
                    this.b = tvVar2;
                    this.c = P;
                    this.l = P;
                }
            }
        }
    }

    public final void f(int i, ev evVar, ev evVar2, ev evVar3, ev evVar4, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.d = evVar;
        this.e = evVar2;
        this.f = evVar3;
        this.g = evVar4;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.q = i6;
    }
}
