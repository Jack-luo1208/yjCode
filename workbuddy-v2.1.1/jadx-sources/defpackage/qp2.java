package defpackage;

import java.security.MessageDigest;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qp2 extends nl {
    public final transient byte[][] l;
    public final transient int[] m;

    public qp2(byte[][] bArr, int[] iArr) {
        super(nl.k.h);
        this.l = bArr;
        this.m = iArr;
    }

    @Override // defpackage.nl
    public final String a() {
        return new nl(j()).a();
    }

    @Override // defpackage.nl
    public final nl b(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.l;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.m;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] digest = messageDigest.digest();
        digest.getClass();
        return new nl(digest);
    }

    @Override // defpackage.nl
    public final int c() {
        return this.m[this.l.length - 1];
    }

    @Override // defpackage.nl
    public final String d() {
        return new nl(j()).d();
    }

    @Override // defpackage.nl
    public final byte[] e() {
        return j();
    }

    @Override // defpackage.nl
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nl)) {
            return false;
        }
        nl nlVar = (nl) obj;
        return nlVar.c() == c() && h(nlVar, c());
    }

    @Override // defpackage.nl
    public final byte f(int i) {
        byte[][] bArr = this.l;
        int length = bArr.length - 1;
        int[] iArr = this.m;
        f00.m(iArr[length], i, 1L);
        int j0 = aq1.j0(this, i);
        return bArr[j0][(i - (j0 == 0 ? 0 : iArr[j0 - 1])) + iArr[bArr.length + j0]];
    }

    @Override // defpackage.nl
    public final boolean g(int i, int i2, int i3, byte[] bArr) {
        bArr.getClass();
        if (i >= 0 && i <= c() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int j0 = aq1.j0(this, i);
            while (i < i4) {
                int[] iArr = this.m;
                int i5 = j0 == 0 ? 0 : iArr[j0 - 1];
                int i6 = iArr[j0] - i5;
                byte[][] bArr2 = this.l;
                int i7 = iArr[bArr2.length + j0];
                int min = Math.min(i4, i6 + i5) - i;
                int i8 = (i - i5) + i7;
                byte[] bArr3 = bArr2[j0];
                bArr3.getClass();
                for (int i9 = 0; i9 < min; i9++) {
                    if (bArr3[i9 + i8] == bArr[i9 + i2]) {
                    }
                }
                i2 += min;
                i += min;
                j0++;
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.nl
    public final boolean h(nl nlVar, int i) {
        nlVar.getClass();
        if (c() - i >= 0) {
            int j0 = aq1.j0(this, 0);
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int[] iArr = this.m;
                int i4 = j0 == 0 ? 0 : iArr[j0 - 1];
                int i5 = iArr[j0] - i4;
                byte[][] bArr = this.l;
                int i6 = iArr[bArr.length + j0];
                int min = Math.min(i, i5 + i4) - i2;
                if (nlVar.g(i3, (i2 - i4) + i6, min, bArr[j0])) {
                    i3 += min;
                    i2 += min;
                    j0++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.nl
    public final int hashCode() {
        int i = this.i;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.l;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.m;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.i = i3;
        return i3;
    }

    @Override // defpackage.nl
    public final nl i() {
        return new nl(j()).i();
    }

    @Override // defpackage.nl
    public final byte[] j() {
        byte[] bArr = new byte[c()];
        byte[][] bArr2 = this.l;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.m;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            mc.e0(bArr2[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // defpackage.nl
    public final void l(ik ikVar, int i) {
        int j0 = aq1.j0(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.m;
            int i3 = j0 == 0 ? 0 : iArr[j0 - 1];
            int i4 = iArr[j0] - i3;
            byte[][] bArr = this.l;
            int i5 = iArr[bArr.length + j0];
            int min = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            np2 np2Var = new np2(bArr[j0], i6, i6 + min, true, false);
            np2 np2Var2 = ikVar.h;
            if (np2Var2 == null) {
                np2Var.g = np2Var;
                np2Var.f = np2Var;
                ikVar.h = np2Var;
            } else {
                np2 np2Var3 = np2Var2.g;
                np2Var3.getClass();
                np2Var3.b(np2Var);
            }
            i2 += min;
            j0++;
        }
        ikVar.i += i;
    }

    @Override // defpackage.nl
    public final String toString() {
        return new nl(j()).toString();
    }
}
