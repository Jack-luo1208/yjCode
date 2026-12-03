package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class np2 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public np2 f;
    public np2 g;

    public np2() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public np2(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final np2 a() {
        np2 np2Var = this.f;
        if (np2Var == this) {
            np2Var = null;
        }
        np2 np2Var2 = this.g;
        np2Var2.getClass();
        np2Var2.f = this.f;
        np2 np2Var3 = this.f;
        np2Var3.getClass();
        np2Var3.g = this.g;
        this.f = null;
        this.g = null;
        return np2Var;
    }

    public final void b(np2 np2Var) {
        np2Var.getClass();
        np2Var.g = this;
        np2Var.f = this.f;
        np2 np2Var2 = this.f;
        np2Var2.getClass();
        np2Var2.g = np2Var;
        this.f = np2Var;
    }

    public final np2 c() {
        this.d = true;
        return new np2(this.a, this.b, this.c, true, false);
    }

    public final void d(np2 np2Var, int i) {
        np2Var.getClass();
        byte[] bArr = np2Var.a;
        if (!np2Var.e) {
            w82.r("only owner can write");
            return;
        }
        int i2 = np2Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (np2Var.d) {
                w82.a();
                return;
            }
            int i4 = np2Var.b;
            if (i3 - i4 > 8192) {
                w82.a();
                return;
            } else {
                mc.h0(bArr, bArr, i4, i2, 2);
                np2Var.c -= np2Var.b;
                np2Var.b = 0;
            }
        }
        int i5 = np2Var.c;
        int i6 = this.b;
        mc.e0(this.a, bArr, i5, i6, i6 + i);
        np2Var.c += i;
        this.b += i;
    }
}
