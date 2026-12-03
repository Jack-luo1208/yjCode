package expo.modules.filesystem;

import android.os.ParcelFileDescriptor;
import defpackage.tl2;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0005¨\u0006\u0006"}, d2 = {"Lexpo/modules/filesystem/FileSystemFileHandle;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Ljava/nio/channels/FileChannel;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "fr0", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FileSystemFileHandle extends SharedRef<FileChannel> implements AutoCloseable {
    public final FileMode l;
    public final ParcelFileDescriptor m;
    public final FileChannel n;
    public final Object o;

    public FileSystemFileHandle(FileChannel fileChannel, FileMode fileMode, ParcelFileDescriptor parcelFileDescriptor) {
        super(fileChannel);
        this.l = fileMode;
        this.m = parcelFileDescriptor;
        this.n = this.j;
        this.o = new Object();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.o) {
            try {
                this.n.close();
            } finally {
                ParcelFileDescriptor parcelFileDescriptor = this.m;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                }
            }
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final void n() {
        close();
    }

    public final byte[] r(long j) {
        synchronized (this.o) {
            if (!this.n.isOpen()) {
                throw new tl2("file handle is closed", 7);
            }
            this.l.ensureCanRead();
            try {
                long min = Math.min(j, this.n.size() - this.n.position());
                if (min > 2147483647L) {
                    min = 2147483647L;
                }
                int i = (int) min;
                int i2 = 0;
                if (i <= 0) {
                    return new byte[0];
                }
                ByteBuffer allocate = ByteBuffer.allocate(i);
                while (i2 < i) {
                    int read = this.n.read(allocate);
                    if (read == -1) {
                        break;
                    }
                    i2 += read;
                }
                byte[] array = allocate.array();
                array.getClass();
                return array;
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                throw new tl2(message, 7);
            }
        }
    }

    public final void write(byte[] bArr) {
        bArr.getClass();
        synchronized (this.o) {
            if (!this.n.isOpen()) {
                throw new tl2("file handle is closed", 7);
            }
            this.l.ensureCanWrite();
            try {
                ByteBuffer wrap = ByteBuffer.wrap(bArr);
                while (wrap.hasRemaining()) {
                    this.n.write(wrap);
                }
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                throw new tl2("Unable to write to a file handle: '" + message + "'", (Throwable) null);
            }
        }
    }
}
