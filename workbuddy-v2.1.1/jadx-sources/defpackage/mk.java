package defpackage;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mk implements xl1, Closeable {
    public final int h;
    public ByteBuffer i;
    public final long j = System.identityHashCode(this);

    public mk(int i) {
        this.h = i;
        this.i = ByteBuffer.allocateDirect(i);
    }

    @Override // defpackage.xl1
    public final int D() {
        return this.h;
    }

    public final void J(xl1 xl1Var, int i) {
        if (!(xl1Var instanceof mk)) {
            ya.i("Cannot copy two incompatible MemoryChunks");
            return;
        }
        if (isClosed()) {
            w82.r("Check failed.");
            return;
        }
        mk mkVar = (mk) xl1Var;
        if (mkVar.isClosed()) {
            w82.r("Check failed.");
            return;
        }
        if (j() == null) {
            w82.r("Required value was null.");
            return;
        }
        wa2.d(0, mkVar.h, 0, i, this.h);
        ByteBuffer j = j();
        j.getClass();
        j.position(0);
        ByteBuffer j2 = mkVar.j();
        if (j2 == null) {
            w82.r("Required value was null.");
            return;
        }
        j2.position(0);
        byte[] bArr = new byte[i];
        ByteBuffer j3 = j();
        j3.getClass();
        j3.get(bArr, 0, i);
        j2.put(bArr, 0, i);
    }

    @Override // defpackage.xl1
    public final long b() {
        return this.j;
    }

    @Override // defpackage.xl1, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.i = null;
    }

    @Override // defpackage.xl1
    public final synchronized boolean isClosed() {
        return j() == null;
    }

    @Override // defpackage.xl1
    public final synchronized ByteBuffer j() {
        return this.i;
    }

    @Override // defpackage.xl1
    public final synchronized int m(int i, int i2, int i3, byte[] bArr) {
        int a;
        if (isClosed()) {
            throw new IllegalStateException("Check failed.");
        }
        if (j() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        a = wa2.a(i, i3, this.h);
        wa2.d(i, bArr.length, i2, a, this.h);
        ByteBuffer j = j();
        j.getClass();
        j.position(i);
        ByteBuffer j2 = j();
        j2.getClass();
        j2.get(bArr, i2, a);
        return a;
    }

    @Override // defpackage.xl1
    public final synchronized int n(int i, int i2, int i3, byte[] bArr) {
        int a;
        if (isClosed()) {
            throw new IllegalStateException("Check failed.");
        }
        if (j() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        a = wa2.a(i, i3, this.h);
        wa2.d(i, bArr.length, i2, a, this.h);
        ByteBuffer j = j();
        j.getClass();
        j.position(i);
        ByteBuffer j2 = j();
        j2.getClass();
        j2.put(bArr, i2, a);
        return a;
    }

    @Override // defpackage.xl1
    public final void r(xl1 xl1Var, int i) {
        long b = xl1Var.b();
        long j = this.j;
        if (b == j) {
            Log.w("BufferMemoryChunk", st2.l("Copying from BufferMemoryChunk ", Long.toHexString(j), " to BufferMemoryChunk ", Long.toHexString(xl1Var.b()), " which are the same "));
            ya.i("Failed requirement.");
        } else if (xl1Var.b() < this.j) {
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
        ByteBuffer j;
        if (isClosed()) {
            throw new IllegalStateException("Check failed.");
        }
        if (i < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i >= this.h) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (j() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        j = j();
        j.getClass();
        return j.get(i);
    }

    @Override // defpackage.xl1
    public final long y() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }
}
