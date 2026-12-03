package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dc3 extends kg3 {
    public z30 k;
    public fg l;

    @Override // defpackage.x30
    public final void a(x30 x30Var) {
        float f;
        float f2;
        float f3;
        int i;
        if (st2.x(this.j) == 3) {
            tv tvVar = this.b;
            l(tvVar.I, tvVar.K, 1);
            return;
        }
        b70 b70Var = this.e;
        if (b70Var.c && !b70Var.j && this.d == 3) {
            tv tvVar2 = this.b;
            int i2 = tvVar2.r;
            if (i2 == 2) {
                tv tvVar3 = tvVar2.S;
                if (tvVar3 != null) {
                    if (tvVar3.e.e.j) {
                        b70Var.d((int) ((r5.g * tvVar2.y) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                b70 b70Var2 = tvVar2.d.e;
                if (b70Var2.j) {
                    int i3 = tvVar2.W;
                    if (i3 == -1) {
                        f = b70Var2.g;
                        f2 = tvVar2.V;
                    } else if (i3 == 0) {
                        f3 = b70Var2.g * tvVar2.V;
                        i = (int) (f3 + 0.5f);
                        b70Var.d(i);
                    } else if (i3 != 1) {
                        i = 0;
                        b70Var.d(i);
                    } else {
                        f = b70Var2.g;
                        f2 = tvVar2.V;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    b70Var.d(i);
                }
            }
        }
        z30 z30Var = this.h;
        boolean z = z30Var.c;
        ArrayList arrayList = z30Var.l;
        if (z) {
            z30 z30Var2 = this.i;
            boolean z2 = z30Var2.c;
            ArrayList arrayList2 = z30Var2.l;
            if (z2) {
                if (z30Var.j && z30Var2.j && b70Var.j) {
                    return;
                }
                if (!b70Var.j && this.d == 3) {
                    tv tvVar4 = this.b;
                    if (tvVar4.q == 0 && !tvVar4.v()) {
                        z30 z30Var3 = (z30) arrayList.get(0);
                        z30 z30Var4 = (z30) arrayList2.get(0);
                        int i4 = z30Var3.g + z30Var.f;
                        int i5 = z30Var4.g + z30Var2.f;
                        z30Var.d(i4);
                        z30Var2.d(i5);
                        b70Var.d(i5 - i4);
                        return;
                    }
                }
                if (!b70Var.j && this.d == 3 && this.a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    z30 z30Var5 = (z30) arrayList.get(0);
                    int i6 = (((z30) arrayList2.get(0)).g + z30Var2.f) - (z30Var5.g + z30Var.f);
                    int i7 = b70Var.m;
                    if (i6 < i7) {
                        b70Var.d(i6);
                    } else {
                        b70Var.d(i7);
                    }
                }
                if (b70Var.j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    z30 z30Var6 = (z30) arrayList.get(0);
                    z30 z30Var7 = (z30) arrayList2.get(0);
                    int i8 = z30Var6.g;
                    int i9 = z30Var.f + i8;
                    int i10 = z30Var7.g;
                    int i11 = z30Var2.f + i10;
                    float f4 = this.b.d0;
                    if (z30Var6 == z30Var7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    z30Var.d((int) ((((i10 - i8) - b70Var.g) * f4) + i8 + 0.5f));
                    z30Var2.d(z30Var.g + b70Var.g);
                }
            }
        }
    }

    @Override // defpackage.kg3
    public final void d() {
        tv tvVar;
        tv tvVar2;
        tv tvVar3;
        tv tvVar4;
        z30 z30Var = this.k;
        tv tvVar5 = this.b;
        boolean z = tvVar5.a;
        b70 b70Var = this.e;
        if (z) {
            b70Var.d(tvVar5.k());
        }
        boolean z2 = b70Var.j;
        ArrayList arrayList = b70Var.k;
        ArrayList arrayList2 = b70Var.l;
        z30 z30Var2 = this.i;
        z30 z30Var3 = this.h;
        if (!z2) {
            tv tvVar6 = this.b;
            this.d = tvVar6.o0[1];
            if (tvVar6.D) {
                this.l = new fg(this);
            }
            int i = this.d;
            if (i != 3) {
                if (i == 4 && (tvVar4 = this.b.S) != null && tvVar4.o0[1] == 1) {
                    int k = (tvVar4.k() - this.b.I.e()) - this.b.K.e();
                    kg3.b(z30Var3, tvVar4.e.h, this.b.I.e());
                    kg3.b(z30Var2, tvVar4.e.i, -this.b.K.e());
                    b70Var.d(k);
                    return;
                }
                if (i == 1) {
                    b70Var.d(this.b.k());
                }
            }
        } else if (this.d == 4 && (tvVar2 = (tvVar = this.b).S) != null && tvVar2.o0[1] == 1) {
            kg3.b(z30Var3, tvVar2.e.h, tvVar.I.e());
            kg3.b(z30Var2, tvVar2.e.i, -this.b.K.e());
            return;
        }
        boolean z3 = b70Var.j;
        if (z3) {
            tv tvVar7 = this.b;
            if (tvVar7.a) {
                ev[] evVarArr = tvVar7.P;
                ev evVar = evVarArr[2];
                ev evVar2 = evVar.f;
                if (evVar2 != null && evVarArr[3].f != null) {
                    boolean v = tvVar7.v();
                    tv tvVar8 = this.b;
                    if (v) {
                        z30Var3.f = tvVar8.P[2].e();
                        z30Var2.f = -this.b.P[3].e();
                    } else {
                        z30 h = kg3.h(tvVar8.P[2]);
                        if (h != null) {
                            kg3.b(z30Var3, h, this.b.P[2].e());
                        }
                        z30 h2 = kg3.h(this.b.P[3]);
                        if (h2 != null) {
                            kg3.b(z30Var2, h2, -this.b.P[3].e());
                        }
                        z30Var3.b = true;
                        z30Var2.b = true;
                    }
                    tv tvVar9 = this.b;
                    if (tvVar9.D) {
                        kg3.b(z30Var, z30Var3, tvVar9.Z);
                        return;
                    }
                    return;
                }
                if (evVar2 != null) {
                    z30 h3 = kg3.h(evVar);
                    if (h3 != null) {
                        kg3.b(z30Var3, h3, this.b.P[2].e());
                        kg3.b(z30Var2, z30Var3, b70Var.g);
                        tv tvVar10 = this.b;
                        if (tvVar10.D) {
                            kg3.b(z30Var, z30Var3, tvVar10.Z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ev evVar3 = evVarArr[3];
                if (evVar3.f != null) {
                    z30 h4 = kg3.h(evVar3);
                    if (h4 != null) {
                        kg3.b(z30Var2, h4, -this.b.P[3].e());
                        kg3.b(z30Var3, z30Var2, -b70Var.g);
                    }
                    tv tvVar11 = this.b;
                    if (tvVar11.D) {
                        kg3.b(z30Var, z30Var3, tvVar11.Z);
                        return;
                    }
                    return;
                }
                ev evVar4 = evVarArr[4];
                if (evVar4.f != null) {
                    z30 h5 = kg3.h(evVar4);
                    if (h5 != null) {
                        kg3.b(z30Var, h5, 0);
                        kg3.b(z30Var3, z30Var, -this.b.Z);
                        kg3.b(z30Var2, z30Var3, b70Var.g);
                        return;
                    }
                    return;
                }
                if ((tvVar7 instanceof dv0) || tvVar7.S == null || tvVar7.i(7).f != null) {
                    return;
                }
                tv tvVar12 = this.b;
                kg3.b(z30Var3, tvVar12.S.e.h, tvVar12.p());
                kg3.b(z30Var2, z30Var3, b70Var.g);
                tv tvVar13 = this.b;
                if (tvVar13.D) {
                    kg3.b(z30Var, z30Var3, tvVar13.Z);
                    return;
                }
                return;
            }
        }
        if (z3 || this.d != 3) {
            b70Var.b(this);
        } else {
            tv tvVar14 = this.b;
            int i2 = tvVar14.r;
            if (i2 == 2) {
                tv tvVar15 = tvVar14.S;
                if (tvVar15 != null) {
                    b70 b70Var2 = tvVar15.e.e;
                    arrayList2.add(b70Var2);
                    b70Var2.k.add(b70Var);
                    b70Var.b = true;
                    arrayList.add(z30Var3);
                    arrayList.add(z30Var2);
                }
            } else if (i2 == 3 && !tvVar14.v()) {
                tv tvVar16 = this.b;
                if (tvVar16.q != 3) {
                    b70 b70Var3 = tvVar16.d.e;
                    arrayList2.add(b70Var3);
                    b70Var3.k.add(b70Var);
                    b70Var.b = true;
                    arrayList.add(z30Var3);
                    arrayList.add(z30Var2);
                }
            }
        }
        tv tvVar17 = this.b;
        ev[] evVarArr2 = tvVar17.P;
        ev evVar5 = evVarArr2[2];
        ev evVar6 = evVar5.f;
        if (evVar6 != null && evVarArr2[3].f != null) {
            boolean v2 = tvVar17.v();
            tv tvVar18 = this.b;
            if (v2) {
                z30Var3.f = tvVar18.P[2].e();
                z30Var2.f = -this.b.P[3].e();
            } else {
                z30 h6 = kg3.h(tvVar18.P[2]);
                z30 h7 = kg3.h(this.b.P[3]);
                if (h6 != null) {
                    h6.b(this);
                }
                if (h7 != null) {
                    h7.b(this);
                }
                this.j = 4;
            }
            if (this.b.D) {
                c(z30Var, z30Var3, 1, this.l);
            }
        } else if (evVar6 != null) {
            z30 h8 = kg3.h(evVar5);
            if (h8 != null) {
                kg3.b(z30Var3, h8, this.b.P[2].e());
                c(z30Var2, z30Var3, 1, b70Var);
                if (this.b.D) {
                    c(z30Var, z30Var3, 1, this.l);
                }
                if (this.d == 3) {
                    tv tvVar19 = this.b;
                    if (tvVar19.V > 0.0f) {
                        mv0 mv0Var = tvVar19.d;
                        if (mv0Var.d == 3) {
                            mv0Var.e.k.add(b70Var);
                            arrayList2.add(this.b.d.e);
                            b70Var.a = this;
                        }
                    }
                }
            }
        } else {
            ev evVar7 = evVarArr2[3];
            if (evVar7.f != null) {
                z30 h9 = kg3.h(evVar7);
                if (h9 != null) {
                    kg3.b(z30Var2, h9, -this.b.P[3].e());
                    c(z30Var3, z30Var2, -1, b70Var);
                    if (this.b.D) {
                        c(z30Var, z30Var3, 1, this.l);
                    }
                }
            } else {
                ev evVar8 = evVarArr2[4];
                if (evVar8.f != null) {
                    z30 h10 = kg3.h(evVar8);
                    if (h10 != null) {
                        kg3.b(z30Var, h10, 0);
                        c(z30Var3, z30Var, -1, this.l);
                        c(z30Var2, z30Var3, 1, b70Var);
                    }
                } else if (!(tvVar17 instanceof dv0) && (tvVar3 = tvVar17.S) != null) {
                    kg3.b(z30Var3, tvVar3.e.h, tvVar17.p());
                    c(z30Var2, z30Var3, 1, b70Var);
                    if (this.b.D) {
                        c(z30Var, z30Var3, 1, this.l);
                    }
                    if (this.d == 3) {
                        tv tvVar20 = this.b;
                        if (tvVar20.V > 0.0f) {
                            mv0 mv0Var2 = tvVar20.d;
                            if (mv0Var2.d == 3) {
                                mv0Var2.e.k.add(b70Var);
                                arrayList2.add(this.b.d.e);
                                b70Var.a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            b70Var.c = true;
        }
    }

    @Override // defpackage.kg3
    public final void e() {
        z30 z30Var = this.h;
        if (z30Var.j) {
            this.b.Y = z30Var.g;
        }
    }

    @Override // defpackage.kg3
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.kg3
    public final boolean k() {
        return this.d != 3 || this.b.r == 0;
    }

    public final void m() {
        this.g = false;
        z30 z30Var = this.h;
        z30Var.c();
        z30Var.j = false;
        z30 z30Var2 = this.i;
        z30Var2.c();
        z30Var2.j = false;
        z30 z30Var3 = this.k;
        z30Var3.c();
        z30Var3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.g0;
    }
}
