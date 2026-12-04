package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y30 {
    public uv a;
    public boolean b;
    public boolean c;
    public uv d;
    public ArrayList e;
    public jv f;
    public ig g;
    public ArrayList h;

    public final void a(z30 z30Var, int i, ArrayList arrayList, ok2 ok2Var) {
        kg3 kg3Var = z30Var.d;
        ok2 ok2Var2 = kg3Var.c;
        z30 z30Var2 = kg3Var.i;
        z30 z30Var3 = kg3Var.h;
        if (ok2Var2 == null) {
            uv uvVar = this.a;
            if (kg3Var == uvVar.d || kg3Var == uvVar.e) {
                return;
            }
            if (ok2Var == null) {
                ok2Var = new ok2();
                ok2Var.a = null;
                ok2Var.b = new ArrayList();
                ok2Var.a = kg3Var;
                arrayList.add(ok2Var);
            }
            kg3Var.c = ok2Var;
            ok2Var.b.add(kg3Var);
            Iterator it = z30Var3.k.iterator();
            while (it.hasNext()) {
                x30 x30Var = (x30) it.next();
                if (x30Var instanceof z30) {
                    a((z30) x30Var, i, arrayList, ok2Var);
                }
            }
            Iterator it2 = z30Var2.k.iterator();
            while (it2.hasNext()) {
                x30 x30Var2 = (x30) it2.next();
                if (x30Var2 instanceof z30) {
                    a((z30) x30Var2, i, arrayList, ok2Var);
                }
            }
            if (i == 1 && (kg3Var instanceof dc3)) {
                Iterator it3 = ((dc3) kg3Var).k.k.iterator();
                while (it3.hasNext()) {
                    x30 x30Var3 = (x30) it3.next();
                    if (x30Var3 instanceof z30) {
                        a((z30) x30Var3, i, arrayList, ok2Var);
                    }
                }
            }
            Iterator it4 = z30Var3.l.iterator();
            while (it4.hasNext()) {
                a((z30) it4.next(), i, arrayList, ok2Var);
            }
            Iterator it5 = z30Var2.l.iterator();
            while (it5.hasNext()) {
                a((z30) it5.next(), i, arrayList, ok2Var);
            }
            if (i == 1 && (kg3Var instanceof dc3)) {
                Iterator it6 = ((dc3) kg3Var).k.l.iterator();
                while (it6.hasNext()) {
                    a((z30) it6.next(), i, arrayList, ok2Var);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x028c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x019d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x000a A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(defpackage.uv r25) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y30.b(uv):void");
    }

    public final void c() {
        uv uvVar = this.a;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.e;
        arrayList2.clear();
        uv uvVar2 = this.d;
        uvVar2.d.f();
        uvVar2.e.f();
        arrayList2.add(uvVar2.d);
        arrayList2.add(uvVar2.e);
        Iterator it = uvVar2.p0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            tv tvVar = (tv) it.next();
            if (tvVar instanceof ju0) {
                ku0 ku0Var = new ku0(tvVar);
                tvVar.d.f();
                tvVar.e.f();
                ku0Var.f = ((ju0) tvVar).t0;
                arrayList2.add(ku0Var);
            } else {
                if (tvVar.u()) {
                    if (tvVar.b == null) {
                        tvVar.b = new qo(tvVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(tvVar.b);
                } else {
                    arrayList2.add(tvVar.d);
                }
                if (tvVar.v()) {
                    if (tvVar.c == null) {
                        tvVar.c = new qo(tvVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(tvVar.c);
                } else {
                    arrayList2.add(tvVar.e);
                }
                if (tvVar instanceof dv0) {
                    arrayList2.add(new cv0(tvVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((kg3) it2.next()).f();
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            kg3 kg3Var = (kg3) it3.next();
            if (kg3Var.b != uvVar2) {
                kg3Var.d();
            }
        }
        arrayList.clear();
        e(uvVar.d, 0, arrayList);
        e(uvVar.e, 1, arrayList);
        this.b = false;
    }

    public final int d(uv uvVar, int i) {
        ArrayList arrayList;
        int i2;
        long max;
        float f;
        uv uvVar2 = uvVar;
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        long j = 0;
        int i3 = 0;
        long j2 = 0;
        while (i3 < size) {
            kg3 kg3Var = ((ok2) arrayList2.get(i3)).a;
            if (!(kg3Var instanceof qo) ? !(i != 0 ? (kg3Var instanceof dc3) : (kg3Var instanceof mv0)) : ((qo) kg3Var).f != i) {
                z30 z30Var = (i == 0 ? uvVar2.d : uvVar2.e).h;
                z30 z30Var2 = (i == 0 ? uvVar2.d : uvVar2.e).i;
                z30 z30Var3 = kg3Var.h;
                z30 z30Var4 = kg3Var.i;
                boolean contains = z30Var3.l.contains(z30Var);
                boolean contains2 = z30Var4.l.contains(z30Var2);
                long j3 = kg3Var.j();
                if (contains && contains2) {
                    long b = ok2.b(z30Var3, j);
                    arrayList = arrayList2;
                    long a = ok2.a(z30Var4, j);
                    long j4 = b - j3;
                    int i4 = z30Var4.f;
                    i2 = i3;
                    if (j4 >= (-i4)) {
                        j4 += i4;
                    }
                    long j5 = z30Var3.f;
                    long j6 = ((-a) - j3) - j5;
                    if (j6 >= j5) {
                        j6 -= j5;
                    }
                    tv tvVar = kg3Var.b;
                    if (i == 0) {
                        f = tvVar.c0;
                    } else if (i == 1) {
                        f = tvVar.d0;
                    } else {
                        tvVar.getClass();
                        f = -1.0f;
                    }
                    float f2 = f > 0.0f ? (long) ((j4 / (1.0f - f)) + (j6 / f)) : 0L;
                    max = (z30Var3.f + ((((long) ((f2 * f) + 0.5f)) + j3) + ((long) (((1.0f - f) * f2) + 0.5f)))) - z30Var4.f;
                } else {
                    arrayList = arrayList2;
                    i2 = i3;
                    max = contains ? Math.max(ok2.b(z30Var3, z30Var3.f), z30Var3.f + j3) : contains2 ? Math.max(-ok2.a(z30Var4, z30Var4.f), (-z30Var4.f) + j3) : (kg3Var.j() + z30Var3.f) - z30Var4.f;
                }
            } else {
                arrayList = arrayList2;
                max = j;
                i2 = i3;
            }
            j2 = Math.max(j2, max);
            i3 = i2 + 1;
            arrayList2 = arrayList;
            uvVar2 = uvVar;
            j = 0;
        }
        return (int) j2;
    }

    public final void e(kg3 kg3Var, int i, ArrayList arrayList) {
        z30 z30Var = kg3Var.h;
        z30 z30Var2 = kg3Var.i;
        Iterator it = z30Var.k.iterator();
        while (it.hasNext()) {
            x30 x30Var = (x30) it.next();
            if (x30Var instanceof z30) {
                a((z30) x30Var, i, arrayList, null);
            } else if (x30Var instanceof kg3) {
                a(((kg3) x30Var).h, i, arrayList, null);
            }
        }
        Iterator it2 = z30Var2.k.iterator();
        while (it2.hasNext()) {
            x30 x30Var2 = (x30) it2.next();
            if (x30Var2 instanceof z30) {
                a((z30) x30Var2, i, arrayList, null);
            } else if (x30Var2 instanceof kg3) {
                a(((kg3) x30Var2).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            Iterator it3 = ((dc3) kg3Var).k.k.iterator();
            while (it3.hasNext()) {
                x30 x30Var3 = (x30) it3.next();
                if (x30Var3 instanceof z30) {
                    a((z30) x30Var3, i, arrayList, null);
                }
            }
        }
    }

    public final void f(int i, int i2, int i3, int i4, tv tvVar) {
        ig igVar = this.g;
        igVar.a = i;
        igVar.b = i3;
        igVar.c = i2;
        igVar.d = i4;
        this.f.b(tvVar, igVar);
        tvVar.J(igVar.e);
        tvVar.G(igVar.f);
        tvVar.D = igVar.h;
        tvVar.D(igVar.g);
    }

    public final void g() {
        y30 y30Var;
        fg fgVar;
        Iterator it = this.a.p0.iterator();
        while (it.hasNext()) {
            tv tvVar = (tv) it.next();
            if (!tvVar.a) {
                int[] iArr = tvVar.o0;
                boolean z = false;
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = tvVar.q;
                int i4 = tvVar.r;
                boolean z2 = i == 2 || (i == 3 && i3 == 1);
                if (i2 == 2 || (i2 == 3 && i4 == 1)) {
                    z = true;
                }
                b70 b70Var = tvVar.d.e;
                boolean z3 = b70Var.j;
                b70 b70Var2 = tvVar.e.e;
                boolean z4 = b70Var2.j;
                boolean z5 = z2;
                if (z3 && z4) {
                    y30Var = this;
                    y30Var.f(1, b70Var.g, 1, b70Var2.g, tvVar);
                    tvVar.a = true;
                } else if (z3 && z) {
                    y30Var = this;
                    y30Var.f(1, b70Var.g, 2, b70Var2.g, tvVar);
                    dc3 dc3Var = tvVar.e;
                    if (i2 == 3) {
                        dc3Var.e.m = tvVar.k();
                    } else {
                        dc3Var.e.d(tvVar.k());
                        tvVar.a = true;
                    }
                } else {
                    y30Var = this;
                    if (z4 && z5) {
                        y30Var.f(2, b70Var.g, 1, b70Var2.g, tvVar);
                        mv0 mv0Var = tvVar.d;
                        if (i == 3) {
                            mv0Var.e.m = tvVar.n();
                        } else {
                            mv0Var.e.d(tvVar.n());
                            tvVar.a = true;
                        }
                    }
                }
                if (tvVar.a && (fgVar = tvVar.e.l) != null) {
                    fgVar.d(tvVar.Z);
                }
                this = y30Var;
            }
        }
    }
}
