package defpackage;

import java.io.InputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jy1 extends InputStream {
    public final zl1 h;
    public int i;
    public int j;

    public jy1(zl1 zl1Var) {
        boolean D;
        synchronized (zl1Var) {
            D = j10.D(zl1Var.i);
        }
        aq1.l(Boolean.valueOf(D));
        this.h = zl1Var;
        this.i = 0;
        this.j = 0;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.h.n() - this.i;
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.j = this.i;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (available() <= 0) {
            return -1;
        }
        int i = this.i;
        this.i = i + 1;
        return this.h.j(i) & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i + "; regionLength=" + i2);
        }
        int available = available();
        if (available <= 0) {
            return -1;
        }
        if (i2 <= 0) {
            return 0;
        }
        int min = Math.min(available, i2);
        this.h.m(this.i, i, min, bArr);
        this.i += min;
        return min;
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.i = this.j;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        aq1.l(Boolean.valueOf(j >= 0));
        int min = Math.min((int) j, available());
        this.i += min;
        return min;
    }
}
