package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mv0 extends kg3 {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x0243, code lost:
    
        if (r5 != 1) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02aa  */
    @Override // defpackage.x30
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.x30 r24) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv0.a(x30):void");
    }

    @Override // defpackage.kg3
    public final void d() {
        tv tvVar;
        tv tvVar2;
        int i;
        tv tvVar3;
        tv tvVar4;
        int i2;
        tv tvVar5 = this.b;
        boolean z = tvVar5.a;
        b70 b70Var = this.e;
        if (z) {
            b70Var.d(tvVar5.n());
        }
        boolean z2 = b70Var.j;
        ArrayList arrayList = b70Var.k;
        ArrayList arrayList2 = b70Var.l;
        z30 z30Var = this.i;
        z30 z30Var2 = this.h;
        if (!z2) {
            tv tvVar6 = this.b;
            int i3 = tvVar6.o0[0];
            this.d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (tvVar4 = tvVar6.S) != null && ((i2 = tvVar4.o0[0]) == 1 || i2 == 4)) {
                    int n = (tvVar4.n() - this.b.H.e()) - this.b.J.e();
                    kg3.b(z30Var2, tvVar4.d.h, this.b.H.e());
                    kg3.b(z30Var, tvVar4.d.i, -this.b.J.e());
                    b70Var.d(n);
                    return;
                }
                if (i3 == 1) {
                    b70Var.d(tvVar6.n());
                }
            }
        } else if (this.d == 4 && (tvVar2 = (tvVar = this.b).S) != null && ((i = tvVar2.o0[0]) == 1 || i == 4)) {
            kg3.b(z30Var2, tvVar2.d.h, tvVar.H.e());
            kg3.b(z30Var, tvVar2.d.i, -this.b.J.e());
            return;
        }
        if (b70Var.j) {
            tv tvVar7 = this.b;
            if (tvVar7.a) {
                ev[] evVarArr = tvVar7.P;
                ev evVar = evVarArr[0];
                ev evVar2 = evVar.f;
                if (evVar2 != null && evVarArr[1].f != null) {
                    boolean u = tvVar7.u();
                    tv tvVar8 = this.b;
                    if (u) {
                        z30Var2.f = tvVar8.P[0].e();
                        z30Var.f = -this.b.P[1].e();
                        return;
                    }
                    z30 h = kg3.h(tvVar8.P[0]);
                    if (h != null) {
                        kg3.b(z30Var2, h, this.b.P[0].e());
                    }
                    z30 h2 = kg3.h(this.b.P[1]);
                    if (h2 != null) {
                        kg3.b(z30Var, h2, -this.b.P[1].e());
                    }
                    z30Var2.b = true;
                    z30Var.b = true;
                    return;
                }
                if (evVar2 != null) {
                    z30 h3 = kg3.h(evVar);
                    if (h3 != null) {
                        kg3.b(z30Var2, h3, this.b.P[0].e());
                        kg3.b(z30Var, z30Var2, b70Var.g);
                        return;
                    }
                    return;
                }
                ev evVar3 = evVarArr[1];
                if (evVar3.f != null) {
                    z30 h4 = kg3.h(evVar3);
                    if (h4 != null) {
                        kg3.b(z30Var, h4, -this.b.P[1].e());
                        kg3.b(z30Var2, z30Var, -b70Var.g);
                        return;
                    }
                    return;
                }
                if ((tvVar7 instanceof dv0) || tvVar7.S == null || tvVar7.i(7).f != null) {
                    return;
                }
                tv tvVar9 = this.b;
                kg3.b(z30Var2, tvVar9.S.d.h, tvVar9.o());
                kg3.b(z30Var, z30Var2, b70Var.g);
                return;
            }
        }
        if (this.d == 3) {
            tv tvVar10 = this.b;
            int i4 = tvVar10.q;
            if (i4 == 2) {
                tv tvVar11 = tvVar10.S;
                if (tvVar11 != null) {
                    b70 b70Var2 = tvVar11.e.e;
                    arrayList2.add(b70Var2);
                    b70Var2.k.add(b70Var);
                    b70Var.b = true;
                    arrayList.add(z30Var2);
                    arrayList.add(z30Var);
                }
            } else if (i4 == 3) {
                if (tvVar10.r == 3) {
                    z30Var2.a = this;
                    z30Var.a = this;
                    dc3 dc3Var = tvVar10.e;
                    dc3Var.h.a = this;
                    dc3Var.i.a = this;
                    b70Var.a = this;
                    if (tvVar10.v()) {
                        arrayList2.add(this.b.e.e);
                        this.b.e.e.k.add(b70Var);
                        dc3 dc3Var2 = this.b.e;
                        dc3Var2.e.a = this;
                        arrayList2.add(dc3Var2.h);
                        arrayList2.add(this.b.e.i);
                        this.b.e.h.k.add(b70Var);
                        this.b.e.i.k.add(b70Var);
                    } else {
                        boolean u2 = this.b.u();
                        tv tvVar12 = this.b;
                        if (u2) {
                            tvVar12.e.e.l.add(b70Var);
                            arrayList.add(this.b.e.e);
                        } else {
                            tvVar12.e.e.l.add(b70Var);
                        }
                    }
                } else {
                    b70 b70Var3 = tvVar10.e.e;
                    arrayList2.add(b70Var3);
                    b70Var3.k.add(b70Var);
                    this.b.e.h.k.add(b70Var);
                    this.b.e.i.k.add(b70Var);
                    b70Var.b = true;
                    arrayList.add(z30Var2);
                    arrayList.add(z30Var);
                    z30Var2.l.add(b70Var);
                    z30Var.l.add(b70Var);
                }
            }
        }
        tv tvVar13 = this.b;
        ev[] evVarArr2 = tvVar13.P;
        ev evVar4 = evVarArr2[0];
        ev evVar5 = evVar4.f;
        if (evVar5 != null && evVarArr2[1].f != null) {
            boolean u3 = tvVar13.u();
            tv tvVar14 = this.b;
            if (u3) {
                z30Var2.f = tvVar14.P[0].e();
                z30Var.f = -this.b.P[1].e();
                return;
            }
            z30 h5 = kg3.h(tvVar14.P[0]);
            z30 h6 = kg3.h(this.b.P[1]);
            if (h5 != null) {
                h5.b(this);
            }
            if (h6 != null) {
                h6.b(this);
            }
            this.j = 4;
            return;
        }
        if (evVar5 != null) {
            z30 h7 = kg3.h(evVar4);
            if (h7 != null) {
                kg3.b(z30Var2, h7, this.b.P[0].e());
                c(z30Var, z30Var2, 1, b70Var);
                return;
            }
            return;
        }
        ev evVar6 = evVarArr2[1];
        if (evVar6.f != null) {
            z30 h8 = kg3.h(evVar6);
            if (h8 != null) {
                kg3.b(z30Var, h8, -this.b.P[1].e());
                c(z30Var2, z30Var, -1, b70Var);
                return;
            }
            return;
        }
        if ((tvVar13 instanceof dv0) || (tvVar3 = tvVar13.S) == null) {
            return;
        }
        kg3.b(z30Var2, tvVar3.d.h, tvVar13.o());
        c(z30Var, z30Var2, 1, b70Var);
    }

    @Override // defpackage.kg3
    public final void e() {
        z30 z30Var = this.h;
        if (z30Var.j) {
            this.b.X = z30Var.g;
        }
    }

    @Override // defpackage.kg3
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.kg3
    public final boolean k() {
        return this.d != 3 || this.b.q == 0;
    }

    public final void n() {
        this.g = false;
        z30 z30Var = this.h;
        z30Var.c();
        z30Var.j = false;
        z30 z30Var2 = this.i;
        z30Var2.c();
        z30Var2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.g0;
    }
}
