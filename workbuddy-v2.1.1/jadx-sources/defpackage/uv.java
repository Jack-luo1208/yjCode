package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uv extends tv {
    public po[] A0;
    public po[] B0;
    public int C0;
    public boolean D0;
    public boolean E0;
    public WeakReference F0;
    public WeakReference G0;
    public WeakReference H0;
    public WeakReference I0;
    public final HashSet J0;
    public final ig K0;
    public ArrayList p0 = new ArrayList();
    public final rz q0 = new rz(this);
    public final y30 r0;
    public int s0;
    public jv t0;
    public boolean u0;
    public final cg1 v0;
    public int w0;
    public int x0;
    public int y0;
    public int z0;

    public uv() {
        y30 y30Var = new y30();
        y30Var.b = true;
        y30Var.c = true;
        y30Var.e = new ArrayList();
        new ArrayList();
        y30Var.f = null;
        y30Var.g = new ig();
        y30Var.h = new ArrayList();
        y30Var.a = this;
        y30Var.d = this;
        this.r0 = y30Var;
        this.t0 = null;
        this.u0 = false;
        this.v0 = new cg1();
        this.y0 = 0;
        this.z0 = 0;
        this.A0 = new po[4];
        this.B0 = new po[4];
        this.C0 = 257;
        this.D0 = false;
        this.E0 = false;
        this.F0 = null;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = new HashSet();
        this.K0 = new ig();
    }

    public static void Q(tv tvVar, jv jvVar, ig igVar) {
        int i;
        int i2;
        if (jvVar == null) {
            return;
        }
        int i3 = tvVar.f0;
        int[] iArr = tvVar.s;
        if (i3 == 8 || (tvVar instanceof ju0) || (tvVar instanceof hf)) {
            igVar.e = 0;
            igVar.f = 0;
            return;
        }
        int[] iArr2 = tvVar.o0;
        igVar.a = iArr2[0];
        igVar.b = iArr2[1];
        igVar.c = tvVar.n();
        igVar.d = tvVar.k();
        igVar.i = false;
        igVar.j = 0;
        boolean z = igVar.a == 3;
        boolean z2 = igVar.b == 3;
        boolean z3 = z && tvVar.V > 0.0f;
        boolean z4 = z2 && tvVar.V > 0.0f;
        if (z && tvVar.q(0) && tvVar.q == 0 && !z3) {
            igVar.a = 2;
            if (z2 && tvVar.r == 0) {
                igVar.a = 1;
            }
            z = false;
        }
        if (z2 && tvVar.q(1) && tvVar.r == 0 && !z4) {
            igVar.b = 2;
            if (z && tvVar.q == 0) {
                igVar.b = 1;
            }
            z2 = false;
        }
        if (tvVar.x()) {
            igVar.a = 1;
            z = false;
        }
        if (tvVar.y()) {
            igVar.b = 1;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                igVar.a = 1;
            } else if (!z2) {
                if (igVar.b == 1) {
                    i2 = igVar.d;
                } else {
                    igVar.a = 2;
                    jvVar.b(tvVar, igVar);
                    i2 = igVar.f;
                }
                igVar.a = 1;
                igVar.c = (int) (tvVar.V * i2);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                igVar.b = 1;
            } else if (!z) {
                if (igVar.a == 1) {
                    i = igVar.c;
                } else {
                    igVar.b = 2;
                    jvVar.b(tvVar, igVar);
                    i = igVar.e;
                }
                igVar.b = 1;
                int i4 = tvVar.W;
                float f = tvVar.V;
                if (i4 == -1) {
                    igVar.d = (int) (i / f);
                } else {
                    igVar.d = (int) (f * i);
                }
            }
        }
        jvVar.b(tvVar, igVar);
        tvVar.J(igVar.e);
        tvVar.G(igVar.f);
        tvVar.D = igVar.h;
        tvVar.D(igVar.g);
        igVar.j = 0;
    }

    @Override // defpackage.tv
    public final void C(rz rzVar) {
        super.C(rzVar);
        int size = this.p0.size();
        for (int i = 0; i < size; i++) {
            ((tv) this.p0.get(i)).C(rzVar);
        }
    }

    @Override // defpackage.tv
    public final void K(boolean z, boolean z2) {
        super.K(z, z2);
        int size = this.p0.size();
        for (int i = 0; i < size; i++) {
            ((tv) this.p0.get(i)).K(z, z2);
        }
    }

    public final void M(tv tvVar, int i) {
        if (i == 0) {
            int i2 = this.y0 + 1;
            po[] poVarArr = this.B0;
            if (i2 >= poVarArr.length) {
                this.B0 = (po[]) Arrays.copyOf(poVarArr, poVarArr.length * 2);
            }
            po[] poVarArr2 = this.B0;
            int i3 = this.y0;
            poVarArr2[i3] = new po(tvVar, 0, this.u0);
            this.y0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.z0 + 1;
            po[] poVarArr3 = this.A0;
            if (i4 >= poVarArr3.length) {
                this.A0 = (po[]) Arrays.copyOf(poVarArr3, poVarArr3.length * 2);
            }
            po[] poVarArr4 = this.A0;
            int i5 = this.z0;
            poVarArr4[i5] = new po(tvVar, 1, this.u0);
            this.z0 = i5 + 1;
        }
    }

    public final void N(cg1 cg1Var) {
        uv uvVar;
        cg1 cg1Var2;
        boolean R = R(64);
        b(cg1Var, R);
        int size = this.p0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            tv tvVar = (tv) this.p0.get(i);
            boolean[] zArr = tvVar.R;
            zArr[0] = false;
            zArr[1] = false;
            if (tvVar instanceof hf) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                tv tvVar2 = (tv) this.p0.get(i2);
                if (tvVar2 instanceof hf) {
                    hf hfVar = (hf) tvVar2;
                    for (int i3 = 0; i3 < hfVar.q0; i3++) {
                        tv tvVar3 = hfVar.p0[i3];
                        if (hfVar.s0 || tvVar3.c()) {
                            int i4 = hfVar.r0;
                            if (i4 == 0 || i4 == 1) {
                                tvVar3.R[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                tvVar3.R[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.J0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            tv tvVar4 = (tv) this.p0.get(i5);
            tvVar4.getClass();
            boolean z2 = tvVar4 instanceof jm0;
            if (z2 || (tvVar4 instanceof ju0)) {
                if (z2) {
                    hashSet.add(tvVar4);
                } else {
                    tvVar4.b(cg1Var, R);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                jm0 jm0Var = (jm0) ((tv) it.next());
                for (int i6 = 0; i6 < jm0Var.q0; i6++) {
                    if (hashSet.contains(jm0Var.p0[i6])) {
                        jm0Var.b(cg1Var, R);
                        hashSet.remove(jm0Var);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((tv) it2.next()).b(cg1Var, R);
                }
                hashSet.clear();
            }
        }
        if (cg1.p) {
            HashSet hashSet2 = new HashSet();
            for (int i7 = 0; i7 < size; i7++) {
                tv tvVar5 = (tv) this.p0.get(i7);
                tvVar5.getClass();
                if (!(tvVar5 instanceof jm0) && !(tvVar5 instanceof ju0)) {
                    hashSet2.add(tvVar5);
                }
            }
            uvVar = this;
            cg1Var2 = cg1Var;
            uvVar.a(this, cg1Var2, hashSet2, this.o0[0] == 2 ? 0 : 1, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                tv tvVar6 = (tv) it3.next();
                pa3.c(uvVar, cg1Var2, tvVar6);
                tvVar6.b(cg1Var2, R);
            }
        } else {
            uvVar = this;
            cg1Var2 = cg1Var;
            for (int i8 = 0; i8 < size; i8++) {
                tv tvVar7 = (tv) uvVar.p0.get(i8);
                if (tvVar7 instanceof uv) {
                    int[] iArr = tvVar7.o0;
                    int i9 = iArr[0];
                    int i10 = iArr[1];
                    if (i9 == 2) {
                        tvVar7.H(1);
                    }
                    if (i10 == 2) {
                        tvVar7.I(1);
                    }
                    tvVar7.b(cg1Var2, R);
                    if (i9 == 2) {
                        tvVar7.H(i9);
                    }
                    if (i10 == 2) {
                        tvVar7.I(i10);
                    }
                } else {
                    pa3.c(uvVar, cg1Var2, tvVar7);
                    if (!(tvVar7 instanceof jm0) && !(tvVar7 instanceof ju0)) {
                        tvVar7.b(cg1Var2, R);
                    }
                }
            }
        }
        if (uvVar.y0 > 0) {
            f73.c(uvVar, cg1Var2, null, 0);
        }
        if (uvVar.z0 > 0) {
            f73.c(uvVar, cg1Var2, null, 1);
        }
    }

    public final boolean O(int i, boolean z) {
        boolean z2;
        y30 y30Var = this.r0;
        ArrayList arrayList = y30Var.e;
        uv uvVar = y30Var.a;
        boolean z3 = false;
        int j = uvVar.j(0);
        int j2 = uvVar.j(1);
        int o = uvVar.o();
        int p = uvVar.p();
        if (z && (j == 2 || j2 == 2)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                kg3 kg3Var = (kg3) it.next();
                if (kg3Var.f == i && !kg3Var.k()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && j == 2) {
                    uvVar.H(1);
                    uvVar.J(y30Var.d(uvVar, 0));
                    uvVar.d.e.d(uvVar.n());
                }
            } else if (z && j2 == 2) {
                uvVar.I(1);
                uvVar.G(y30Var.d(uvVar, 1));
                uvVar.e.e.d(uvVar.k());
            }
        }
        int[] iArr = uvVar.o0;
        if (i == 0) {
            int i2 = iArr[0];
            if (i2 == 1 || i2 == 4) {
                int n = uvVar.n() + o;
                uvVar.d.i.d(n);
                uvVar.d.e.d(n - o);
                z2 = true;
            }
            z2 = false;
        } else {
            int i3 = iArr[1];
            if (i3 == 1 || i3 == 4) {
                int k = uvVar.k() + p;
                uvVar.e.i.d(k);
                uvVar.e.e.d(k - p);
                z2 = true;
            }
            z2 = false;
        }
        y30Var.g();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            kg3 kg3Var2 = (kg3) it2.next();
            if (kg3Var2.f == i && (kg3Var2.b != uvVar || kg3Var2.g)) {
                kg3Var2.e();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z3 = true;
                break;
            }
            kg3 kg3Var3 = (kg3) it3.next();
            if (kg3Var3.f == i && (z2 || kg3Var3.b != uvVar)) {
                if (!kg3Var3.h.j) {
                    break;
                }
                if (!kg3Var3.i.j) {
                    break;
                }
                if (!(kg3Var3 instanceof qo) && !kg3Var3.e.j) {
                    break;
                }
            }
        }
        uvVar.H(j);
        uvVar.I(j2);
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:262:0x07d7  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x082e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x083b A[LOOP:14: B:280:0x0839->B:281:0x083b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x08cb  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0905 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0651 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x066c  */
    /* JADX WARN: Type inference failed for: r10v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P() {
        /*
            Method dump skipped, instructions count: 2336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv.P():void");
    }

    public final boolean R(int i) {
        return (this.C0 & i) == i;
    }

    @Override // defpackage.tv
    public final void z() {
        this.v0.t();
        this.w0 = 0;
        this.x0 = 0;
        this.p0.clear();
        super.z();
    }
}
