package defpackage;

import java.io.FilterInputStream;
import java.io.InputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z03 extends FilterInputStream {
    public final byte[] h;
    public int i;
    public int j;

    public z03(InputStream inputStream, byte[] bArr) {
        super(inputStream);
        this.h = bArr;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
        if (((FilterInputStream) this).in.markSupported()) {
            super.mark(i);
            this.j = this.i;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read = ((FilterInputStream) this).in.read();
        if (read != -1) {
            return read;
        }
        int i = this.i;
        byte[] bArr = this.h;
        if (i >= bArr.length) {
            return -1;
        }
        this.i = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        bArr.getClass();
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        bArr.getClass();
        int read = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (read != -1) {
            return read;
        }
        int i4 = 0;
        if (i2 == 0) {
            return 0;
        }
        while (i4 < i2) {
            int i5 = this.i;
            byte[] bArr2 = this.h;
            if (i5 >= bArr2.length) {
                i3 = -1;
            } else {
                this.i = i5 + 1;
                i3 = bArr2[i5] & 255;
            }
            if (i3 == -1) {
                break;
            }
            bArr[i + i4] = (byte) i3;
            i4++;
        }
        if (i4 > 0) {
            return i4;
        }
        return -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            ya.t("mark is not supported");
        } else {
            ((FilterInputStream) this).in.reset();
            this.i = this.j;
        }
    }
}
