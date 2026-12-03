package com.facebook.imagepipeline.memory;

import android.util.Log;
import defpackage.aq1;
import defpackage.bq1;
import defpackage.wa2;
import defpackage.xl1;
import defpackage.ya;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class NativeMemoryChunk implements xl1, Closeable {
    public final long h;
    public final int i;
    public boolean j;

    static {
        bq1.H("imagepipeline");
    }

    public NativeMemoryChunk(int i) {
        aq1.l(Boolean.valueOf(i > 0));
        this.i = i;
        this.h = nativeAllocate(i);
        this.j = false;
    }

    private static native long nativeAllocate(int i);

    private static native void nativeCopyFromByteArray(long j, byte[] bArr, int i, int i2);

    private static native void nativeCopyToByteArray(long j, byte[] bArr, int i, int i2);

    private static native void nativeFree(long j);

    private static native void nativeMemcpy(long j, long j2, int i);

    private static native byte nativeReadByte(long j);

    @Override // defpackage.xl1
    public final int D() {
        return this.i;
    }

    public final void J(xl1 xl1Var, int i) {
        if (!(xl1Var instanceof NativeMemoryChunk)) {
            ya.i("Cannot copy two incompatible MemoryChunks");
            return;
        }
        aq1.p(!isClosed());
        NativeMemoryChunk nativeMemoryChunk = (NativeMemoryChunk) xl1Var;
        aq1.p(!nativeMemoryChunk.isClosed());
        wa2.d(0, nativeMemoryChunk.i, 0, i, this.i);
        nativeMemcpy(nativeMemoryChunk.h, this.h, i);
    }

    @Override // defpackage.xl1
    public final long b() {
        return this.h;
    }

    @Override // defpackage.xl1, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.j) {
            this.j = true;
            nativeFree(this.h);
        }
    }

    public final void finalize() {
        if (isClosed()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // defpackage.xl1
    public final synchronized boolean isClosed() {
        return this.j;
    }

    @Override // defpackage.xl1
    public final ByteBuffer j() {
        return null;
    }

    @Override // defpackage.xl1
    public final synchronized int m(int i, int i2, int i3, byte[] bArr) {
        int a;
        aq1.p(!isClosed());
        a = wa2.a(i, i3, this.i);
        wa2.d(i, bArr.length, i2, a, this.i);
        nativeCopyToByteArray(this.h + i, bArr, i2, a);
        return a;
    }

    @Override // defpackage.xl1
    public final synchronized int n(int i, int i2, int i3, byte[] bArr) {
        int a;
        aq1.p(!isClosed());
        a = wa2.a(i, i3, this.i);
        wa2.d(i, bArr.length, i2, a, this.i);
        nativeCopyFromByteArray(this.h + i, bArr, i2, a);
        return a;
    }

    @Override // defpackage.xl1
    public final void r(xl1 xl1Var, int i) {
        if (xl1Var.b() == this.h) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(xl1Var)) + " which share the same address " + Long.toHexString(this.h));
            aq1.l(Boolean.FALSE);
        }
        if (xl1Var.b() < this.h) {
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
        if (i >= this.i) {
            z = false;
        }
        aq1.l(Boolean.valueOf(z));
        return nativeReadByte(this.h + i);
    }

    @Override // defpackage.xl1
    public final long y() {
        return this.h;
    }
}
