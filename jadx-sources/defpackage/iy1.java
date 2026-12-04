package defpackage;

import java.io.InputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iy1 extends InputStream {
    public final InputStream h;
    public final byte[] i;
    public final ri2 j;
    public int k = 0;
    public int l = 0;
    public boolean m = false;

    public iy1(InputStream inputStream, byte[] bArr, ri2 ri2Var) {
        this.h = inputStream;
        this.i = bArr;
        this.j = ri2Var;
    }

    @Override // java.io.InputStream
    public final int available() {
        aq1.p(this.l <= this.k);
        b();
        return this.h.available() + (this.k - this.l);
    }

    public final void b() {
        if (this.m) {
            ya.t("stream already closed");
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.j.a(this.i);
        super.close();
    }

    public final void finalize() {
        if (!this.m) {
            wg0.g("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public final int read() {
        aq1.p(this.l <= this.k);
        b();
        int i = this.l;
        int i2 = this.k;
        byte[] bArr = this.i;
        if (i >= i2) {
            int read = this.h.read(bArr);
            if (read <= 0) {
                return -1;
            }
            this.k = read;
            this.l = 0;
        }
        int i3 = this.l;
        this.l = i3 + 1;
        return bArr[i3] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        aq1.p(this.l <= this.k);
        b();
        int i3 = this.l;
        int i4 = this.k;
        byte[] bArr2 = this.i;
        if (i3 >= i4) {
            int read = this.h.read(bArr2);
            if (read <= 0) {
                return -1;
            }
            this.k = read;
            this.l = 0;
        }
        int min = Math.min(this.k - this.l, i2);
        System.arraycopy(bArr2, this.l, bArr, i, min);
        this.l += min;
        return min;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        aq1.p(this.l <= this.k);
        b();
        int i = this.k;
        int i2 = this.l;
        long j2 = i - i2;
        if (j2 >= j) {
            this.l = (int) (i2 + j);
            return j;
        }
        this.l = i;
        return this.h.skip(j - j2) + j2;
    }
}
