package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ub0 implements tb0 {
    public File h;
    public FileInputStream i;
    public FileChannel j;

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.close();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.j.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        return this.j.read(byteBuffer);
    }

    @Override // defpackage.tb0
    public final int w(ByteBuffer byteBuffer, long j) {
        return this.j.read(byteBuffer, j);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        return this.j.write(byteBuffer);
    }
}
