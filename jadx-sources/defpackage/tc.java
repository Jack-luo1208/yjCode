package defpackage;

import android.os.SharedMemory;
import android.system.ErrnoException;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tc implements xl1, Closeable {
    public SharedMemory h;
    public ByteBuffer i;
    public final long j;

    public tc(int i) {
        SharedMemory create;
        ByteBuffer mapReadWrite;
        aq1.l(Boolean.valueOf(i > 0));
        try {
            create = SharedMemory.create("AshmemMemoryChunk", i);
            this.h = create;
            mapReadWrite = create.mapReadWrite();
            this.i = mapReadWrite;
            this.j = System.identityHashCode(this);
        } catch (ErrnoException e) {
            w82.l("Fail to create AshmemMemory", e);
            throw null;
        }
    }

    @Override // defpackage.xl1
    public final int D() {
        int size;
        this.h.getClass();
        size = this.h.getSize();
        return size;
    }

    public final void J(xl1 xl1Var, int i) {
        if (!(xl1Var instanceof tc)) {
            ya.i("Cannot copy two incompatible MemoryChunks");
            return;
        }
        aq1.p(!isClosed());
        tc tcVar = (tc) xl1Var;
        aq1.p(!tcVar.isClosed());
        this.i.getClass();
        tcVar.i.getClass();
        wa2.d(0, tcVar.D(), 0, i, D());
        this.i.position(0);
        tcVar.i.position(0);
        byte[] bArr = new byte[i];
        this.i.get(bArr, 0, i);
        tcVar.i.put(bArr, 0, i);
    }

    @Override // defpackage.xl1
    public final long b() {
        return this.j;
    }

    @Override // defpackage.xl1, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.h;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.i;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.i = null;
                this.h = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.xl1
    public final synchronized boolean isClosed() {
        boolean z;
        if (this.i != null) {
            z = this.h == null;
        }
        return z;
    }

    @Override // defpackage.xl1
    public final ByteBuffer j() {
        return this.i;
    }

    @Override // defpackage.xl1
    public final synchronized int m(int i, int i2, int i3, byte[] bArr) {
        int a;
        this.i.getClass();
        a = wa2.a(i, i3, D());
        wa2.d(i, bArr.length, i2, a, D());
        this.i.position(i);
        this.i.get(bArr, i2, a);
        return a;
    }

    @Override // defpackage.xl1
    public final synchronized int n(int i, int i2, int i3, byte[] bArr) {
        int a;
        this.i.getClass();
        a = wa2.a(i, i3, D());
        wa2.d(i, bArr.length, i2, a, D());
        this.i.position(i);
        this.i.put(bArr, i2, a);
        return a;
    }

    @Override // defpackage.xl1
    public final void r(xl1 xl1Var, int i) {
        if (xl1Var.b() == this.j) {
            Log.w("AshmemMemoryChunk", "Copying from AshmemMemoryChunk " + Long.toHexString(this.j) + " to AshmemMemoryChunk " + Long.toHexString(xl1Var.b()) + " which are the same ");
            aq1.l(Boolean.FALSE);
        }
        if (xl1Var.b() < this.j) {
            synchronized (xl1Var) {
                synchronized (this) {
                    J(xl1Var, i);
                }
            }
        } else {
            synchronized (this) {
                synchronized (xl1Var) {
                    J(xl1Var, i);
                }
            }
        }
    }

    @Override // defpackage.xl1
    public final synchronized byte u(int i) {
        boolean z = true;
        aq1.p(!isClosed());
        aq1.l(Boolean.valueOf(i >= 0));
        if (i >= D()) {
            z = false;
        }
        aq1.l(Boolean.valueOf(z));
        this.i.getClass();
        return this.i.get(i);
    }

    @Override // defpackage.xl1
    public final long y() {
        throw new UnsupportedOperationException("Cannot get the pointer of an  AshmemMemoryChunk");
    }
}
