package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y12 extends gt0 {
    public static final y12 F;
    public static final q61 G = new q61(15);
    public List A;
    public List B;
    public List C;
    public byte D;
    public int E;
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
    public List w;
    public w22 x;
    public List y;
    public n12 z;

    static {
        y12 y12Var = new y12();
        F = y12Var;
        y12Var.p();
    }

    public y12() {
        this.u = -1;
        this.D = (byte) -1;
        this.E = -1;
        this.i = ol.h;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x039a  */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public y12(defpackage.ls r22, defpackage.pg0 r23) {
        /*
            Method dump skipped, instructions count: 1176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y12.<init>(ls, pg0):void");
    }

    public y12(x12 x12Var) {
        super(x12Var);
        this.u = -1;
        this.D = (byte) -1;
        this.E = -1;
        this.i = x12Var.h;
    }

    @Override // defpackage.en1
    public final j0 a() {
        return F;
    }

    @Override // defpackage.en1
    public final boolean b() {
        byte b = this.D;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.j;
        if ((i & 4) != 4) {
            this.D = (byte) 0;
            return false;
        }
        if ((i & 8) == 8 && !this.n.b()) {
            this.D = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.p.size(); i2++) {
            if (!((v22) this.p.get(i2)).b()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if ((this.j & 32) == 32 && !this.q.b()) {
            this.D = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < this.s.size(); i3++) {
            if (!((q22) this.s.get(i3)).b()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.v.size(); i4++) {
            if (!((y22) this.v.get(i4)).b()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < this.w.size(); i5++) {
            if (!((y22) this.w.get(i5)).b()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if ((this.j & 128) == 128 && !this.x.b()) {
            this.D = (byte) 0;
            return false;
        }
        if ((this.j & 256) == 256 && !this.z.b()) {
            this.D = (byte) 0;
            return false;
        }
        for (int i6 = 0; i6 < this.A.size(); i6++) {
            if (!((j12) this.A.get(i6)).b()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.B.size(); i7++) {
            if (!((f12) this.B.get(i7)).b()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.C.size(); i8++) {
            if (!((f12) this.C.get(i8)).b()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if (i()) {
            this.D = (byte) 1;
            return true;
        }
        this.D = (byte) 0;
        return false;
    }

    @Override // defpackage.j0
    public final int c() {
        List list;
        List list2;
        int i = this.E;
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
        for (int i3 = 0; i3 < this.w.size(); i3++) {
            b += ms.d(6, (j0) this.w.get(i3));
        }
        if ((this.j & 16) == 16) {
            b += ms.b(7, this.o);
        }
        if ((this.j & 64) == 64) {
            b += ms.b(8, this.r);
        }
        if ((this.j & 1) == 1) {
            b += ms.b(9, this.k);
        }
        for (int i4 = 0; i4 < this.s.size(); i4++) {
            b += ms.d(10, (j0) this.s.get(i4));
        }
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int size = this.t.size();
            list = this.t;
            if (i5 >= size) {
                break;
            }
            i6 += ms.c(((Integer) list.get(i5)).intValue());
            i5++;
        }
        int i7 = b + i6;
        if (!list.isEmpty()) {
            i7 = i7 + 1 + ms.c(i6);
        }
        this.u = i6;
        for (int i8 = 0; i8 < this.B.size(); i8++) {
            i7 += ms.d(12, (j0) this.B.get(i8));
        }
        for (int i9 = 0; i9 < this.v.size(); i9++) {
            i7 += ms.d(13, (j0) this.v.get(i9));
        }
        if ((this.j & 128) == 128) {
            i7 += ms.d(30, this.x);
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int size2 = this.y.size();
            list2 = this.y;
            if (i10 >= size2) {
                break;
            }
            i11 += ms.c(((Integer) list2.get(i10)).intValue());
            i10++;
        }
        int size3 = (list2.size() * 2) + i7 + i11;
        if ((this.j & 256) == 256) {
            size3 += ms.d(32, this.z);
        }
        for (int i12 = 0; i12 < this.A.size(); i12++) {
            size3 += ms.d(33, (j0) this.A.get(i12));
        }
        for (int i13 = 0; i13 < this.C.size(); i13++) {
            size3 += ms.d(34, (j0) this.C.get(i13));
        }
        int size4 = this.i.size() + j() + size3;
        this.E = size4;
        return size4;
    }

    @Override // defpackage.j0
    public final et0 d() {
        return x12.h();
    }

    @Override // defpackage.j0
    public final et0 e() {
        x12 h = x12.h();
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
        for (int i2 = 0; i2 < this.w.size(); i2++) {
            msVar.o(6, (j0) this.w.get(i2));
        }
        if ((this.j & 16) == 16) {
            msVar.m(7, this.o);
        }
        if ((this.j & 64) == 64) {
            msVar.m(8, this.r);
        }
        if ((this.j & 1) == 1) {
            msVar.m(9, this.k);
        }
        for (int i3 = 0; i3 < this.s.size(); i3++) {
            msVar.o(10, (j0) this.s.get(i3));
        }
        if (this.t.size() > 0) {
            msVar.v(90);
            msVar.v(this.u);
        }
        for (int i4 = 0; i4 < this.t.size(); i4++) {
            msVar.n(((Integer) this.t.get(i4)).intValue());
        }
        for (int i5 = 0; i5 < this.B.size(); i5++) {
            msVar.o(12, (j0) this.B.get(i5));
        }
        for (int i6 = 0; i6 < this.v.size(); i6++) {
            msVar.o(13, (j0) this.v.get(i6));
        }
        if ((this.j & 128) == 128) {
            msVar.o(30, this.x);
        }
        for (int i7 = 0; i7 < this.y.size(); i7++) {
            msVar.m(31, ((Integer) this.y.get(i7)).intValue());
        }
        if ((this.j & 256) == 256) {
            msVar.o(32, this.z);
        }
        for (int i8 = 0; i8 < this.A.size(); i8++) {
            msVar.o(33, (j0) this.A.get(i8));
        }
        for (int i9 = 0; i9 < this.C.size(); i9++) {
            msVar.o(34, (j0) this.C.get(i9));
        }
        jp0Var.a1(19000, msVar);
        msVar.r(this.i);
    }

    public final void p() {
        this.k = 6;
        this.l = 6;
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
        this.w = list;
        this.x = w22.n;
        this.y = list;
        this.z = n12.l;
        this.A = list;
        this.B = list;
        this.C = list;
    }
}
