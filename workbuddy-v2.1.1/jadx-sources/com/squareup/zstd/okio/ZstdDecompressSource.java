package com.squareup.zstd.okio;

import com.squareup.zstd.Zstd;
import com.squareup.zstd.ZstdDecompressor;
import defpackage.b;
import defpackage.f00;
import defpackage.f73;
import defpackage.fk;
import defpackage.ik;
import defpackage.k33;
import defpackage.pa3;
import defpackage.uk;
import defpackage.vt2;
import defpackage.w82;
import defpackage.ya;
import java.io.EOFException;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/squareup/zstd/okio/ZstdDecompressSource;", "Lvt2;", "Luk;", "source", "Lcom/squareup/zstd/ZstdDecompressor;", "decompressor", "<init>", "(Luk;Lcom/squareup/zstd/ZstdDecompressor;)V", "", "refillIfNecessary", "()V", "Lik;", "sink", "", "byteCount", "read", "(Lik;J)J", "close", "Lk33;", "timeout", "()Lk33;", "Luk;", "Lcom/squareup/zstd/ZstdDecompressor;", "Lfk;", "inputCursor", "Lfk;", "outputBuffer", "Lik;", "outputCursor", "lastDecompressResult", "J", "", "closed", "Z", "zstd-kmp-okio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ZstdDecompressSource implements vt2 {
    public boolean closed;
    private final ZstdDecompressor decompressor;
    private final fk inputCursor;
    private long lastDecompressResult;
    private final ik outputBuffer;
    private final fk outputCursor;
    public final uk source;

    public ZstdDecompressSource(uk ukVar, ZstdDecompressor zstdDecompressor) {
        ukVar.getClass();
        zstdDecompressor.getClass();
        this.source = ukVar;
        this.decompressor = zstdDecompressor;
        this.inputCursor = new fk();
        this.outputBuffer = new ik();
        this.outputCursor = new fk();
    }

    private final void refillIfNecessary() {
        Throwable th;
        long j;
        ik c;
        fk fkVar;
        Throwable th2;
        while (this.outputBuffer.q()) {
            long j2 = 0;
            if (!this.source.l(1L)) {
                if (this.lastDecompressResult != 0) {
                    throw new EOFException("EOF before end of stream");
                }
                return;
            }
            fk u = this.outputBuffer.u(this.outputCursor);
            try {
                j = this.outputBuffer.i;
                u.b();
                c = this.source.c();
                fkVar = this.inputCursor;
                c.getClass();
                fkVar.getClass();
                byte[] bArr = b.a;
                if (fkVar == f00.b) {
                    fkVar = new fk();
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    u.close();
                } catch (Throwable th4) {
                    f73.b(th, th4);
                }
            }
            if (fkVar.h != null) {
                throw new IllegalStateException("already attached to a buffer");
            }
            fkVar.h = c;
            fkVar.i = false;
            th = null;
            try {
                fkVar.j();
                ZstdDecompressor zstdDecompressor = this.decompressor;
                byte[] bArr2 = u.l;
                bArr2.getClass();
                int i = u.n;
                int i2 = u.m;
                byte[] bArr3 = fkVar.l;
                bArr3.getClass();
                j2 = zstdDecompressor.decompressStream(bArr2, i, i2, bArr3, fkVar.n, fkVar.m);
                try {
                    fkVar.close();
                    th2 = null;
                } catch (Throwable th5) {
                    th2 = th5;
                }
            } catch (Throwable th6) {
                try {
                    fkVar.close();
                } catch (Throwable th7) {
                    f73.b(th6, th7);
                }
                th2 = th6;
            }
            if (th2 != null) {
                throw th2;
            }
            this.source.skip(this.decompressor.inputBytesProcessed);
            u.m(j + this.decompressor.outputBytesProcessed);
            try {
                u.close();
            } catch (Throwable th8) {
                th = th8;
            }
            if (th != null) {
                throw th;
            }
            this.lastDecompressResult = j2;
            String errorName = Zstd.getErrorName(j2);
            if (errorName != null) {
                ya.t("zstd decompress failed: ".concat(errorName));
                return;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Throwable th;
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.outputBuffer.b();
        uk ukVar = this.source;
        try {
            th = null;
            pa3.g(this.decompressor, null);
            if (ukVar != null) {
                try {
                    ukVar.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (ukVar != null) {
                try {
                    ukVar.close();
                } catch (Throwable th4) {
                    f73.b(th, th4);
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.vt2
    public long read(ik sink, long byteCount) {
        sink.getClass();
        if (byteCount < 0) {
            ya.k("byteCount < 0: ", byteCount);
            return 0L;
        }
        if (this.closed) {
            w82.r("closed");
            return 0L;
        }
        if (byteCount == 0) {
            return 0L;
        }
        refillIfNecessary();
        return this.outputBuffer.read(sink, byteCount);
    }

    @Override // defpackage.vt2
    public k33 timeout() {
        return this.source.timeout();
    }
}
