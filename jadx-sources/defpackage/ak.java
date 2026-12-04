package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ak extends InputStream {
    public final byte[] h;
    public int i;
    public int j;
    public final gx2 k;

    public ak(InputStream inputStream) {
        gx2 gx2Var = new gx2();
        this.k = gx2Var;
        if (inputStream == null) {
            ya.i("source is null");
            throw null;
        }
        this.h = new byte[16384];
        this.i = 0;
        this.j = 0;
        try {
            gx2.a(gx2Var, inputStream);
        } catch (bk e) {
            throw new IOException("Brotli decoder initialization failed", e);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        gx2 gx2Var = this.k;
        int i = gx2Var.a;
        if (i == 0) {
            w82.r("State MUST be initialized");
            return;
        }
        if (i == 11) {
            return;
        }
        gx2Var.a = 11;
        oh ohVar = gx2Var.c;
        InputStream inputStream = ohVar.d;
        ohVar.d = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        int i = this.j;
        int i2 = this.i;
        byte[] bArr = this.h;
        if (i >= i2) {
            int read = read(bArr, 0, bArr.length);
            this.i = read;
            this.j = 0;
            if (read == -1) {
                return -1;
            }
        }
        int i3 = this.j;
        this.j = i3 + 1;
        return bArr[i3] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        gx2 gx2Var = this.k;
        if (i < 0) {
            ya.i(jv1.d(i, "Bad offset: "));
            return 0;
        }
        if (i2 < 0) {
            ya.i(jv1.d(i2, "Bad length: "));
            return 0;
        }
        int i3 = i + i2;
        if (i3 > bArr.length) {
            throw new IllegalArgumentException("Buffer overflow: " + i3 + " > " + bArr.length);
        }
        if (i2 == 0) {
            return 0;
        }
        int max = Math.max(this.i - this.j, 0);
        if (max != 0) {
            max = Math.min(max, i2);
            System.arraycopy(this.h, this.j, bArr, i, max);
            this.j += max;
            i += max;
            i2 -= max;
            if (i2 == 0) {
                return max;
            }
        }
        try {
            gx2Var.Y = bArr;
            gx2Var.T = i;
            gx2Var.U = i2;
            gx2Var.V = 0;
            zk2.k(gx2Var);
            int i4 = gx2Var.V;
            if (i4 == 0) {
                return -1;
            }
            return i4 + max;
        } catch (bk e) {
            throw new IOException("Brotli stream decoding failed", e);
        }
    }
}
