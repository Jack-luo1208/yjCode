package defpackage;

import android.view.View;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class tv {
    public float A;
    public final int[] B;
    public float C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public final ev H;
    public final ev I;
    public final ev J;
    public final ev K;
    public final ev L;
    public final ev M;
    public final ev N;
    public final ev O;
    public final ev[] P;
    public final ArrayList Q;
    public final boolean[] R;
    public tv S;
    public int T;
    public int U;
    public float V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public int a0;
    public qo b;
    public int b0;
    public qo c;
    public float c0;
    public float d0;
    public View e0;
    public int f0;
    public String g0;
    public int h0;
    public int i0;
    public boolean j;
    public final float[] j0;
    public boolean k;
    public final tv[] k0;
    public boolean l;
    public final tv[] l0;
    public boolean m;
    public int m0;
    public int n;
    public int n0;
    public int o;
    public final int[] o0;
    public int p;
    public int q;
    public int r;
    public final int[] s;
    public int t;
    public int u;
    public float v;
    public int w;
    public int x;
    public float y;
    public int z;
    public boolean a = false;
    public mv0 d = null;
    public dc3 e = null;
    public final boolean[] f = {true, true};
    public boolean g = true;
    public int h = -1;
    public int i = -1;

    public tv() {
        new HashMap();
        this.j = false;
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = -1;
        this.o = -1;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = new int[2];
        this.t = 0;
        this.u = 0;
        this.v = 1.0f;
        this.w = 0;
        this.x = 0;
        this.y = 1.0f;
        this.z = -1;
        this.A = 1.0f;
        this.B = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.C = 0.0f;
        this.D = false;
        this.E = false;
        this.F = 0;
        this.G = 0;
        ev evVar = new ev(this, 2);
        this.H = evVar;
        ev evVar2 = new ev(this, 3);
        this.I = evVar2;
        ev evVar3 = new ev(this, 4);
        this.J = evVar3;
        ev evVar4 = new ev(this, 5);
        this.K = evVar4;
        ev evVar5 = new ev(this, 6);
        this.L = evVar5;
        ev evVar6 = new ev(this, 8);
        this.M = evVar6;
        ev evVar7 = new ev(this, 9);
        this.N = evVar7;
        ev evVar8 = new ev(this, 7);
        this.O = evVar8;
        this.P = new ev[]{evVar, evVar3, evVar2, evVar4, evVar5, evVar8};
        ArrayList arrayList = new ArrayList();
        this.Q = arrayList;
        this.R = new boolean[2];
        this.o0 = new int[]{1, 1};
        this.S = null;
        this.T = 0;
        this.U = 0;
        this.V = 0.0f;
        this.W = -1;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.c0 = 0.5f;
        this.d0 = 0.5f;
        this.f0 = 0;
        this.g0 = null;
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = new float[]{-1.0f, -1.0f};
        this.k0 = new tv[]{null, null};
        this.l0 = new tv[]{null, null};
        this.m0 = -1;
        this.n0 = -1;
        arrayList.add(evVar);
        arrayList.add(evVar2);
        arrayList.add(evVar3);
        arrayList.add(evVar4);
        arrayList.add(evVar6);
        arrayList.add(evVar7);
        arrayList.add(evVar8);
        arrayList.add(evVar5);
    }

    public final void A() {
        tv tvVar = this.S;
        if (tvVar != null && (tvVar instanceof uv)) {
            ((uv) tvVar).getClass();
        }
        ArrayList arrayList = this.Q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ev) arrayList.get(i)).j();
        }
    }

    public final void B() {
        this.j = false;
        this.k = false;
        this.l = false;
        this.m = false;
        ArrayList arrayList = this.Q;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ev evVar = (ev) arrayList.get(i);
            evVar.c = false;
            evVar.b = 0;
        }
    }

    public void C(rz rzVar) {
        this.H.k();
        this.I.k();
        this.J.k();
        this.K.k();
        this.L.k();
        this.O.k();
        this.M.k();
        this.N.k();
    }

    public final void D(int i) {
        this.Z = i;
        this.D = i > 0;
    }

    public final void E(int i, int i2) {
        if (this.j) {
            return;
        }
        this.H.l(i);
        this.J.l(i2);
        this.X = i;
        this.T = i2 - i;
        this.j = true;
    }

    public final void F(int i, int i2) {
        if (this.k) {
            return;
        }
        this.I.l(i);
        this.K.l(i2);
        this.Y = i;
        this.U = i2 - i;
        if (this.D) {
            this.L.l(i + this.Z);
        }
        this.k = true;
    }

    public final void G(int i) {
        this.U = i;
        int i2 = this.b0;
        if (i < i2) {
            this.U = i2;
        }
    }

    public final void H(int i) {
        this.o0[0] = i;
    }

    public final void I(int i) {
        this.o0[1] = i;
    }

    public final void J(int i) {
        this.T = i;
        int i2 = this.a0;
        if (i < i2) {
            this.T = i2;
        }
    }

    public void K(boolean z, boolean z2) {
        int i;
        int i2;
        mv0 mv0Var = this.d;
        boolean z3 = z & mv0Var.g;
        dc3 dc3Var = this.e;
        boolean z4 = z2 & dc3Var.g;
        int i3 = mv0Var.h.g;
        int i4 = dc3Var.h.g;
        int i5 = mv0Var.i.g;
        int i6 = dc3Var.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.X = i3;
        }
        if (z4) {
            this.Y = i4;
        }
        if (this.f0 == 8) {
            this.T = 0;
            this.U = 0;
            return;
        }
        int[] iArr = this.o0;
        if (z3) {
            if (iArr[0] == 1 && i8 < (i2 = this.T)) {
                i8 = i2;
            }
            this.T = i8;
            int i10 = this.a0;
            if (i8 < i10) {
                this.T = i10;
            }
        }
        if (z4) {
            if (iArr[1] == 1 && i9 < (i = this.U)) {
                i9 = i;
            }
            this.U = i9;
            int i11 = this.b0;
            if (i9 < i11) {
                this.U = i11;
            }
        }
    }

    public void L(cg1 cg1Var, boolean z) {
        int i;
        int i2;
        dc3 dc3Var;
        mv0 mv0Var;
        cg1Var.getClass();
        int n = cg1.n(this.H);
        int n2 = cg1.n(this.I);
        int n3 = cg1.n(this.J);
        int n4 = cg1.n(this.K);
        if (z && (mv0Var = this.d) != null) {
            z30 z30Var = mv0Var.h;
            if (z30Var.j) {
                z30 z30Var2 = mv0Var.i;
                if (z30Var2.j) {
                    n = z30Var.g;
                    n3 = z30Var2.g;
                }
            }
        }
        if (z && (dc3Var = this.e) != null) {
            z30 z30Var3 = dc3Var.h;
            if (z30Var3.j) {
                z30 z30Var4 = dc3Var.i;
                if (z30Var4.j) {
                    n2 = z30Var3.g;
                    n4 = z30Var4.g;
                }
            }
        }
        int i3 = n4 - n2;
        if (n3 - n < 0 || i3 < 0 || n == Integer.MIN_VALUE || n == Integer.MAX_VALUE || n2 == Integer.MIN_VALUE || n2 == Integer.MAX_VALUE || n3 == Integer.MIN_VALUE || n3 == Integer.MAX_VALUE || n4 == Integer.MIN_VALUE || n4 == Integer.MAX_VALUE) {
            n = 0;
            n2 = 0;
            n3 = 0;
            n4 = 0;
        }
        int i4 = n3 - n;
        int i5 = n4 - n2;
        this.X = n;
        this.Y = n2;
        if (this.f0 == 8) {
            this.T = 0;
            this.U = 0;
            return;
        }
        int[] iArr = this.o0;
        int i6 = iArr[0];
        if (i6 == 1 && i4 < (i2 = this.T)) {
            i4 = i2;
        }
        if (iArr[1] == 1 && i5 < (i = this.U)) {
            i5 = i;
        }
        this.T = i4;
        this.U = i5;
        int i7 = this.b0;
        if (i5 < i7) {
            this.U = i7;
        }
        int i8 = this.a0;
        if (i4 < i8) {
            this.T = i8;
        }
        int i9 = this.u;
        if (i9 > 0 && i6 == 3) {
            this.T = Math.min(this.T, i9);
        }
        int i10 = this.x;
        if (i10 > 0 && iArr[1] == 3) {
            this.U = Math.min(this.U, i10);
        }
        int i11 = this.T;
        if (i4 != i11) {
            this.h = i11;
        }
        int i12 = this.U;
        if (i5 != i12) {
            this.i = i12;
        }
    }

    public final void a(uv uvVar, cg1 cg1Var, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            pa3.c(uvVar, cg1Var, this);
            hashSet.remove(this);
            b(cg1Var, uvVar.R(64));
        }
        if (i == 0) {
            HashSet hashSet2 = this.H.a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((ev) it.next()).d.a(uvVar, cg1Var, hashSet, i, true);
                }
            }
            HashSet hashSet3 = this.J.a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((ev) it2.next()).d.a(uvVar, cg1Var, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.I.a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((ev) it3.next()).d.a(uvVar, cg1Var, hashSet, i, true);
            }
        }
        HashSet hashSet5 = this.K.a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((ev) it4.next()).d.a(uvVar, cg1Var, hashSet, i, true);
            }
        }
        HashSet hashSet6 = this.L.a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((ev) it5.next()).d.a(uvVar, cg1Var, hashSet, i, true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (r12 != 3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x05d3, code lost:
    
        if (r58.f0 == r14) goto L374;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b5  */
    /* JADX WARN: Type inference failed for: r17v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r58v0, types: [tv] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(defpackage.cg1 r59, boolean r60) {
        /*
            Method dump skipped, instructions count: 1910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tv.b(cg1, boolean):void");
    }

    public boolean c() {
        return this.f0 != 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0440 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(defpackage.cg1 r30, boolean r31, boolean r32, boolean r33, boolean r34, defpackage.tt2 r35, defpackage.tt2 r36, int r37, boolean r38, defpackage.ev r39, defpackage.ev r40, int r41, int r42, int r43, int r44, float r45, boolean r46, boolean r47, boolean r48, boolean r49, boolean r50, int r51, int r52, int r53, int r54, float r55, boolean r56) {
        /*
            Method dump skipped, instructions count: 1323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tv.d(cg1, boolean, boolean, boolean, boolean, tt2, tt2, int, boolean, ev, ev, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public final void e(int i, tv tvVar, int i2, int i3) {
        boolean z;
        if (i == 7) {
            if (i2 != 7) {
                if (i2 == 2 || i2 == 4) {
                    e(2, tvVar, i2, 0);
                    e(4, tvVar, i2, 0);
                    i(7).a(tvVar.i(i2), 0);
                    return;
                } else {
                    if (i2 == 3 || i2 == 5) {
                        e(3, tvVar, i2, 0);
                        e(5, tvVar, i2, 0);
                        i(7).a(tvVar.i(i2), 0);
                        return;
                    }
                    return;
                }
            }
            ev i4 = i(2);
            ev i5 = i(4);
            ev i6 = i(3);
            ev i7 = i(5);
            boolean z2 = true;
            if ((i4 == null || !i4.h()) && (i5 == null || !i5.h())) {
                e(2, tvVar, 2, 0);
                e(4, tvVar, 4, 0);
                z = true;
            } else {
                z = false;
            }
            if ((i6 == null || !i6.h()) && (i7 == null || !i7.h())) {
                e(3, tvVar, 3, 0);
                e(5, tvVar, 5, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                i(7).a(tvVar.i(7), 0);
                return;
            } else if (z) {
                i(8).a(tvVar.i(8), 0);
                return;
            } else {
                if (z2) {
                    i(9).a(tvVar.i(9), 0);
                    return;
                }
                return;
            }
        }
        if (i == 8 && (i2 == 2 || i2 == 4)) {
            ev i8 = i(2);
            ev i9 = tvVar.i(i2);
            ev i10 = i(4);
            i8.a(i9, 0);
            i10.a(i9, 0);
            i(8).a(i9, 0);
            return;
        }
        if (i == 9 && (i2 == 3 || i2 == 5)) {
            ev i11 = tvVar.i(i2);
            i(3).a(i11, 0);
            i(5).a(i11, 0);
            i(9).a(i11, 0);
            return;
        }
        if (i == 8 && i2 == 8) {
            i(2).a(tvVar.i(2), 0);
            i(4).a(tvVar.i(4), 0);
            i(8).a(tvVar.i(i2), 0);
            return;
        }
        if (i == 9 && i2 == 9) {
            i(3).a(tvVar.i(3), 0);
            i(5).a(tvVar.i(5), 0);
            i(9).a(tvVar.i(i2), 0);
            return;
        }
        ev i12 = i(i);
        ev i13 = tvVar.i(i2);
        if (i12.i(i13)) {
            if (i == 6) {
                ev i14 = i(3);
                ev i15 = i(5);
                if (i14 != null) {
                    i14.j();
                }
                if (i15 != null) {
                    i15.j();
                }
            } else if (i == 3 || i == 5) {
                ev i16 = i(6);
                if (i16 != null) {
                    i16.j();
                }
                ev i17 = i(7);
                if (i17.f != i13) {
                    i17.j();
                }
                ev f = i(i).f();
                ev i18 = i(9);
                if (i18.h()) {
                    f.j();
                    i18.j();
                }
            } else if (i == 2 || i == 4) {
                ev i19 = i(7);
                if (i19.f != i13) {
                    i19.j();
                }
                ev f2 = i(i).f();
                ev i20 = i(8);
                if (i20.h()) {
                    f2.j();
                    i20.j();
                }
            }
            i12.a(i13, i3);
        }
    }

    public final void f(ev evVar, ev evVar2, int i) {
        if (evVar.d == this) {
            e(evVar.e, evVar2.d, evVar2.e, i);
        }
    }

    public final void g(cg1 cg1Var) {
        cg1Var.k(this.H);
        cg1Var.k(this.I);
        cg1Var.k(this.J);
        cg1Var.k(this.K);
        if (this.Z > 0) {
            cg1Var.k(this.L);
        }
    }

    public final void h() {
        if (this.d == null) {
            mv0 mv0Var = new mv0(this);
            mv0Var.h.e = 4;
            mv0Var.i.e = 5;
            mv0Var.f = 0;
            this.d = mv0Var;
        }
        if (this.e == null) {
            dc3 dc3Var = new dc3(this);
            z30 z30Var = new z30(dc3Var);
            dc3Var.k = z30Var;
            dc3Var.l = null;
            dc3Var.h.e = 6;
            dc3Var.i.e = 7;
            z30Var.e = 8;
            dc3Var.f = 1;
            this.e = dc3Var;
        }
    }

    public ev i(int i) {
        switch (st2.x(i)) {
            case 0:
                return null;
            case 1:
                return this.H;
            case 2:
                return this.I;
            case 3:
                return this.J;
            case 4:
                return this.K;
            case BinaryTag.DOUBLE /* 5 */:
                return this.L;
            case BinaryTag.LIST /* 6 */:
                return this.O;
            case BinaryTag.MAP /* 7 */:
                return this.M;
            case 8:
                return this.N;
            default:
                throw new AssertionError(st2.w(i));
        }
    }

    public final int j(int i) {
        int[] iArr = this.o0;
        if (i == 0) {
            return iArr[0];
        }
        if (i == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int k() {
        if (this.f0 == 8) {
            return 0;
        }
        return this.U;
    }

    public final tv l(int i) {
        ev evVar;
        ev evVar2;
        if (i != 0) {
            if (i == 1 && (evVar2 = (evVar = this.K).f) != null && evVar2.f == evVar) {
                return evVar2.d;
            }
            return null;
        }
        ev evVar3 = this.J;
        ev evVar4 = evVar3.f;
        if (evVar4 == null || evVar4.f != evVar3) {
            return null;
        }
        return evVar4.d;
    }

    public final tv m(int i) {
        ev evVar;
        ev evVar2;
        if (i != 0) {
            if (i == 1 && (evVar2 = (evVar = this.I).f) != null && evVar2.f == evVar) {
                return evVar2.d;
            }
            return null;
        }
        ev evVar3 = this.H;
        ev evVar4 = evVar3.f;
        if (evVar4 == null || evVar4.f != evVar3) {
            return null;
        }
        return evVar4.d;
    }

    public final int n() {
        if (this.f0 == 8) {
            return 0;
        }
        return this.T;
    }

    public final int o() {
        tv tvVar = this.S;
        return (tvVar == null || !(tvVar instanceof uv)) ? this.X : ((uv) tvVar).w0 + this.X;
    }

    public final int p() {
        tv tvVar = this.S;
        return (tvVar == null || !(tvVar instanceof uv)) ? this.Y : ((uv) tvVar).x0 + this.Y;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean q(int r5) {
        /*
            r4 = this;
            r0 = 2
            r1 = 0
            r2 = 1
            if (r5 != 0) goto L1b
            ev r5 = r4.H
            ev r5 = r5.f
            if (r5 == 0) goto Ld
            r5 = r2
            goto Le
        Ld:
            r5 = r1
        Le:
            ev r4 = r4.J
            ev r4 = r4.f
            if (r4 == 0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = r1
        L17:
            int r5 = r5 + r4
            if (r5 >= r0) goto L3b
            goto L3a
        L1b:
            ev r5 = r4.I
            ev r5 = r5.f
            if (r5 == 0) goto L23
            r5 = r2
            goto L24
        L23:
            r5 = r1
        L24:
            ev r3 = r4.K
            ev r3 = r3.f
            if (r3 == 0) goto L2c
            r3 = r2
            goto L2d
        L2c:
            r3 = r1
        L2d:
            int r5 = r5 + r3
            ev r4 = r4.L
            ev r4 = r4.f
            if (r4 == 0) goto L36
            r4 = r2
            goto L37
        L36:
            r4 = r1
        L37:
            int r5 = r5 + r4
            if (r5 >= r0) goto L3b
        L3a:
            return r2
        L3b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tv.q(int):boolean");
    }

    public final boolean r(int i, int i2) {
        ev evVar;
        ev evVar2;
        ev evVar3;
        ev evVar4;
        if (i == 0) {
            ev evVar5 = this.H;
            ev evVar6 = evVar5.f;
            if (evVar6 == null || !evVar6.c || (evVar4 = (evVar3 = this.J).f) == null || !evVar4.c) {
                return false;
            }
            return (evVar4.d() - evVar3.e()) - (evVar5.e() + evVar5.f.d()) >= i2;
        }
        ev evVar7 = this.I;
        ev evVar8 = evVar7.f;
        if (evVar8 == null || !evVar8.c || (evVar2 = (evVar = this.K).f) == null || !evVar2.c) {
            return false;
        }
        return (evVar2.d() - evVar.e()) - (evVar7.e() + evVar7.f.d()) >= i2;
    }

    public final void s(int i, int i2, int i3, int i4, tv tvVar) {
        i(i).b(tvVar.i(i2), i3, i4, true);
    }

    public final boolean t(int i) {
        ev evVar;
        ev evVar2;
        int i2 = i * 2;
        ev[] evVarArr = this.P;
        ev evVar3 = evVarArr[i2];
        ev evVar4 = evVar3.f;
        return (evVar4 == null || evVar4.f == evVar3 || (evVar2 = (evVar = evVarArr[i2 + 1]).f) == null || evVar2.f != evVar) ? false : true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(this.g0 != null ? st2.o(new StringBuilder("id: "), this.g0, " ") : "");
        sb.append("(");
        sb.append(this.X);
        sb.append(", ");
        sb.append(this.Y);
        sb.append(") - (");
        sb.append(this.T);
        sb.append(" x ");
        return st2.m(sb, this.U, ")");
    }

    public final boolean u() {
        ev evVar = this.H;
        ev evVar2 = evVar.f;
        if (evVar2 != null && evVar2.f == evVar) {
            return true;
        }
        ev evVar3 = this.J;
        ev evVar4 = evVar3.f;
        return evVar4 != null && evVar4.f == evVar3;
    }

    public final boolean v() {
        ev evVar = this.I;
        ev evVar2 = evVar.f;
        if (evVar2 != null && evVar2.f == evVar) {
            return true;
        }
        ev evVar3 = this.K;
        ev evVar4 = evVar3.f;
        return evVar4 != null && evVar4.f == evVar3;
    }

    public final boolean w() {
        return this.g && this.f0 != 8;
    }

    public boolean x() {
        if (this.j) {
            return true;
        }
        return this.H.c && this.J.c;
    }

    public boolean y() {
        if (this.k) {
            return true;
        }
        return this.I.c && this.K.c;
    }

    public void z() {
        this.H.j();
        this.I.j();
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.S = null;
        this.C = 0.0f;
        this.T = 0;
        this.U = 0;
        this.V = 0.0f;
        this.W = -1;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0.5f;
        this.d0 = 0.5f;
        int[] iArr = this.o0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.e0 = null;
        this.f0 = 0;
        this.h0 = 0;
        this.i0 = 0;
        float[] fArr = this.j0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.n = -1;
        this.o = -1;
        int[] iArr2 = this.B;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.q = 0;
        this.r = 0;
        this.v = 1.0f;
        this.y = 1.0f;
        this.u = Integer.MAX_VALUE;
        this.x = Integer.MAX_VALUE;
        this.t = 0;
        this.w = 0;
        this.z = -1;
        this.A = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.E = false;
        boolean[] zArr2 = this.R;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
        int[] iArr3 = this.s;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.h = -1;
        this.i = -1;
    }
}
