package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.channels.FileLock;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vh0 implements Closeable {
    public final /* synthetic */ int h = 0;
    public final Object i;
    public final AutoCloseable j;

    public vh0(File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.i = fileOutputStream;
        try {
            FileLock lock = fileOutputStream.getChannel().lock();
            if (lock == null) {
                fileOutputStream.close();
            }
            this.j = lock;
        } catch (Throwable th) {
            ((FileOutputStream) this.i).close();
            throw th;
        }
    }

    public vh0(u93 u93Var, InputStream inputStream) {
        this.i = u93Var;
        this.j = inputStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.h;
        AutoCloseable autoCloseable = this.j;
        switch (i) {
            case 0:
                FileOutputStream fileOutputStream = (FileOutputStream) this.i;
                try {
                    FileLock fileLock = (FileLock) autoCloseable;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    return;
                } finally {
                    fileOutputStream.close();
                }
            default:
                ((InputStream) autoCloseable).close();
                return;
        }
    }
}
