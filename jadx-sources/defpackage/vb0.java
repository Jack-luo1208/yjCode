package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vb0 implements tb0 {
    public InputStream h;
    public final ZipEntry i;
    public final ZipFile j;
    public final long k;
    public boolean l = true;
    public long m = 0;

    public vb0(ZipFile zipFile, ZipEntry zipEntry) {
        this.j = zipFile;
        this.i = zipEntry;
        this.k = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.h = inputStream;
        if (inputStream != null) {
            return;
        }
        throw new IOException(zipEntry.getName() + "'s InputStream is null");
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream inputStream = this.h;
        if (inputStream != null) {
            inputStream.close();
            this.l = false;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.l;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        return w(byteBuffer, this.m);
    }

    @Override // defpackage.tb0
    public final int w(ByteBuffer byteBuffer, long j) {
        if (this.h == null) {
            ya.t("InputStream is null");
            return 0;
        }
        int remaining = byteBuffer.remaining();
        long j2 = this.k;
        long j3 = j2 - j;
        if (j3 <= 0) {
            return -1;
        }
        int i = (int) j3;
        if (remaining > i) {
            remaining = i;
        }
        InputStream inputStream = this.h;
        ZipEntry zipEntry = this.i;
        if (inputStream == null) {
            throw new IOException(zipEntry.getName() + "'s InputStream is null");
        }
        long j4 = this.m;
        if (j != j4) {
            if (j > j2) {
                j = j2;
            }
            if (j >= j4) {
                inputStream.skip(j - j4);
            } else {
                inputStream.close();
                InputStream inputStream2 = this.j.getInputStream(zipEntry);
                this.h = inputStream2;
                if (inputStream2 == null) {
                    throw new IOException(zipEntry.getName() + "'s InputStream is null");
                }
                inputStream2.skip(j);
            }
            this.m = j;
        }
        if (byteBuffer.hasArray()) {
            this.h.read(byteBuffer.array(), 0, remaining);
            byteBuffer.position(byteBuffer.position() + remaining);
        } else {
            byte[] bArr = new byte[remaining];
            this.h.read(bArr, 0, remaining);
            byteBuffer.put(bArr, 0, remaining);
        }
        this.m += remaining;
        return remaining;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
