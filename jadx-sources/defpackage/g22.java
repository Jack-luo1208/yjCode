package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g22 extends gt0 {
    public static final g22 J;
    public static final q61 K = new q61(18);
    public List A;
    public List B;
    public List C;
    public List D;
    public List E;
    public List F;
    public List G;
    public byte H;
    public int I;
    public final ol i;
    public int j;
    public int k;
    public int l;
    public int m;
    public q22 n;
    public int o;
    public List p;
    public q22 q;
    public int r;
    public List s;
    public List t;
    public int u;
    public List v;
    public y22 w;
    public int x;
    public int y;
    public List z;

    static {
        g22 g22Var = new g22();
        J = g22Var;
        g22Var.p();
    }

    public g22() {
        this.u = -1;
        this.H = (byte) -1;
        this.I = -1;
        this.i = ol.h;
    }

    public g22(f22 f22Var) {
        super(f22Var);
        this.u = -1;
        this.H = (byte) -1;
        this.I = -1;
        this.i = f22Var.h;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0413  */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g22(defpackage.ls r23, defpackage.pg0 r24) {
        /*
            Method dump skipped, instructions count: 1354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g22.<init>(ls, pg0):void");
    }

    @Override // defpackage.en1
    public final j0 a() {
        return J;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.H;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.j;
        if ((i & 4) != 4) {
            this.H = (byte) 0;
            return false;
        }
        if ((i & 8) == 8 && !this.n.b()) {
            this.H = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.p.size(); i2++) {
            if (!((v22) this.p.get(i2)).b()) {
                this.H = (byte) 0;
                return false;
            }
        }
        if ((this.j & 32) == 32 && !this.q.b()) {
            this.H = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < this.s.size(); i3++) {
            if (!((q22) this.s.get(i3)).b()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.v.size(); i4++) {
            if (!((y22) this.v.get(i4)).b()) {
                this.H = (byte) 0;
                return false;
            }
        }
        if ((this.j & 128) == 128 && !this.w.b()) {
            this.H = (byte) 0;
            return false;
        }
        for (int i5 = 0; i5 < this.A.size(); i5++) {
            if (!((j12) this.A.get(i5)).b()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < this.B.size(); i6++) {
            if (!((f12) this.B.get(i6)).b()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.C.size(); i7++) {
            if (!((f12) this.C.get(i7)).b()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.D.size(); i8++) {
            if (!((f12) this.D.get(i8)).b()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i9 = 0; i9 < this.E.size(); i9++) {
            if (!((f12) this.E.get(i9)).b()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < this.F.size(); i10++) {
            if (!((f12) this.F.get(i10)).b()) {
                this.H = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.G.size(); i11++) {
            if (!((f12) this.G.get(i11)).b()) {
                this.H = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.H = (byte) 1;
            return true;
        }
        this.H = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        List list;
        List list2;
        int i = this.I;
        if (i != -1) {
            return i;
        }
        int b = (this.j & 2) == 2 ? ms.b(1, this.l) : 0;
        if ((this.j & 4) == 4) {
            b += ms.b(2, this.m);
        }
        if ((this.j & 8) == 8) {
            b += ms.d(3, this.n);
        }
        for (int i2 = 0; i2 < this.p.size(); i2++) {
            b += ms.d(4, (j0) this.p.get(i2));
        }
        if ((this.j & 32) == 32) {
            b += ms.d(5, this.q);
        }
        if ((this.j & 128) == 128) {
            b += ms.d(6, this.w);
        }
        if ((this.j & 256) == 256) {
            b += ms.b(7, this.x);
        }
        if ((this.j & 512) == 512) {
            b += ms.b(8, this.y);
        }
        if ((this.j & 16) == 16) {
            b += ms.b(9, this.o);
        }
        if ((this.j & 64) == 64) {
            b += ms.b(10, this.r);
        }
        if ((this.j & 1) == 1) {
            b += ms.b(11, this.k);
        }
        for (int i3 = 0; i3 < this.s.size(); i3++) {
            b += ms.d(12, (j0) this.s.get(i3));
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int size = this.t.size();
            list = this.t;
            if (i4 >= size) {
                break;
            }
            i5 += ms.c(((Integer) list.get(i4)).intValue());
            i4++;
        }
        int i6 = b + i5;
        if (!list.isEmpty()) {
            i6 = i6 + 1 + ms.c(i5);
        }
        this.u = i5;
        for (int i7 = 0; i7 < this.B.size(); i7++) {
            i6 += ms.d(14, (j0) this.B.get(i7));
        }
        for (int i8 = 0; i8 < this.C.size(); i8++) {
            i6 += ms.d(15, (j0) this.C.get(i8));
        }
        for (int i9 = 0; i9 < this.D.size(); i9++) {
            i6 += ms.d(16, (j0) this.D.get(i9));
        }
        for (int i10 = 0; i10 < this.v.size(); i10++) {
            i6 += ms.d(17, (j0) this.v.get(i10));
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size2 = this.z.size();
            list2 = this.z;
            if (i11 >= size2) {
                break;
            }
            i12 += ms.c(((Integer) list2.get(i11)).intValue());
            i11++;
        }
        int size3 = (list2.size() * 2) + i6 + i12;
        for (int i13 = 0; i13 < this.A.size(); i13++) {
            size3 += ms.d(32, (j0) this.A.get(i13));
        }
        for (int i14 = 0; i14 < this.E.size(); i14++) {
            size3 += ms.d(33, (j0) this.E.get(i14));
        }
        for (int i15 = 0; i15 < this.F.size(); i15++) {
            size3 += ms.d(34, (j0) this.F.get(i15));
        }
        for (int i16 = 0; i16 < this.G.size(); i16++) {
            size3 += ms.d(35, (j0) this.G.get(i16));
        }
        int size4 = this.i.size() + j() + size3;
        this.I = size4;
        return size4;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return f22.h();
    }

    @Override // defpackage.j0
    public final et0 e() {
        f22 h = f22.h();
        h.i(this);
        return h;
    }

    @Override // defpackage.j0
    public final void f(ms msVar) {
        c();
        jp0 jp0Var = new jp0(this);
        if ((this.j & 2) == 2) {
            msVar.m(1, this.l);
        }
        if ((this.j & 4) == 4) {
            msVar.m(2, this.m);
        }
        if ((this.j & 8) == 8) {
            msVar.o(3, this.n);
        }
        for (int i = 0; i < this.p.size(); i++) {
            msVar.o(4, (j0) this.p.get(i));
        }
        if ((this.j & 32) == 32) {
            msVar.o(5, this.q);
        }
        if ((this.j & 128) == 128) {
            msVar.o(6, this.w);
        }
        if ((this.j & 256) == 256) {
            msVar.m(7, this.x);
        }
        if ((this.j & 512) == 512) {
            msVar.m(8, this.y);
        }
        if ((this.j & 16) == 16) {
            msVar.m(9, this.o);
        }
        if ((this.j & 64) == 64) {
            msVar.m(10, this.r);
        }
        if ((this.j & 1) == 1) {
            msVar.m(11, this.k);
        }
        for (int i2 = 0; i2 < this.s.size(); i2++) {
            msVar.o(12, (j0) this.s.get(i2));
        }
        if (this.t.size() > 0) {
            msVar.v(106);
            msVar.v(this.u);
        }
        for (int i3 = 0; i3 < this.t.size(); i3++) {
            msVar.n(((Integer) this.t.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.B.size(); i4++) {
            msVar.o(14, (j0) this.B.get(i4));
        }
        for (int i5 = 0; i5 < this.C.size(); i5++) {
            msVar.o(15, (j0) this.C.get(i5));
        }
        for (int i6 = 0; i6 < this.D.size(); i6++) {
            msVar.o(16, (j0) this.D.get(i6));
        }
        for (int i7 = 0; i7 < this.v.size(); i7++) {
            msVar.o(17, (j0) this.v.get(i7));
        }
        for (int i8 = 0; i8 < this.z.size(); i8++) {
            msVar.m(31, ((Integer) this.z.get(i8)).intValue());
        }
        for (int i9 = 0; i9 < this.A.size(); i9++) {
            msVar.o(32, (j0) this.A.get(i9));
        }
        for (int i10 = 0; i10 < this.E.size(); i10++) {
            msVar.o(33, (j0) this.E.get(i10));
        }
        for (int i11 = 0; i11 < this.F.size(); i11++) {
            msVar.o(34, (j0) this.F.get(i11));
        }
        for (int i12 = 0; i12 < this.G.size(); i12++) {
            msVar.o(35, (j0) this.G.get(i12));
        }
        jp0Var.a1(19000, msVar);
        msVar.r(this.i);
    }

    public final void p() {
        this.k = 518;
        this.l = 2054;
        this.m = 0;
        q22 q22Var = q22.A;
        this.n = q22Var;
        this.o = 0;
        List list = Collections.EMPTY_LIST;
        this.p = list;
        this.q = q22Var;
        this.r = 0;
        this.s = list;
        this.t = list;
        this.v = list;
        this.w = y22.u;
        this.x = 0;
        this.y = 0;
        this.z = list;
        this.A = list;
        this.B = list;
        this.C = list;
        this.D = list;
        this.E = list;
        this.F = list;
        this.G = list;
    }
}
