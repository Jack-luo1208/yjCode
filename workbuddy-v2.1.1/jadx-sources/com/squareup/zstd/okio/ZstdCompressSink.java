package com.squareup.zstd.okio;

import com.squareup.zstd.ZstdCompressor;
import defpackage.f73;
import defpackage.fk;
import defpackage.ik;
import defpackage.k33;
import defpackage.pa3;
import defpackage.rs2;
import defpackage.tk;
import defpackage.w82;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/squareup/zstd/okio/ZstdCompressSink;", "Lrs2;", "Ltk;", "sink", "Lcom/squareup/zstd/ZstdCompressor;", "compressor", "<init>", "(Ltk;Lcom/squareup/zstd/ZstdCompressor;)V", "", "mode", "", "compress", "(I)V", "Lik;", "source", "", "byteCount", "write", "(Lik;J)V", "flush", "()V", "close", "Lk33;", "timeout", "()Lk33;", "Ltk;", "Lcom/squareup/zstd/ZstdCompressor;", "inputBuffer", "Lik;", "Lfk;", "inputCursor", "Lfk;", "outputCursor", "", "closed", "Z", "zstd-kmp-okio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ZstdCompressSink implements rs2 {
    public boolean closed;
    private final ZstdCompressor compressor;
    private final ik inputBuffer;
    private final fk inputCursor;
    private final fk outputCursor;
    public final tk sink;

    public ZstdCompressSink(tk tkVar, ZstdCompressor zstdCompressor) {
        tkVar.getClass();
        zstdCompressor.getClass();
        this.sink = tkVar;
        this.compressor = zstdCompressor;
        this.inputBuffer = new ik();
        this.inputCursor = new fk();
        this.outputCursor = new fk();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:12|(1:14)|15|(16:17|18|19|20|21|22|23|24|25|(2:61|62)(2:27|60)|29|30|31|32|33|(2:35|(2:(2:38|(2:40|41)(1:42))(2:44|(2:48|49))|43)(3:52|53|54))(2:55|56))(4:86|87|88|90)|81|82|31|32|33|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:8|(2:9|10)|(10:12|(1:14)|15|(16:17|18|19|20|21|22|23|24|25|(2:61|62)(2:27|60)|29|30|31|32|33|(2:35|(2:(2:38|(2:40|41)(1:42))(2:44|(2:48|49))|43)(3:52|53|54))(2:55|56))(4:86|87|88|90)|81|82|31|32|33|(0)(0))(1:91)|63|64|65|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e2, code lost:
    
        defpackage.f73.b(r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00da, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00db, code lost:
    
        r9 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #3 {all -> 0x0098, blocks: (B:62:0x008c, B:63:0x00cd, B:27:0x009d), top: B:61:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void compress(int r22) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.zstd.okio.ZstdCompressSink.compress(int):void");
    }

    @Override // defpackage.rs2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        tk tkVar = this.sink;
        try {
            ZstdCompressor zstdCompressor = this.compressor;
            try {
                compress(2);
                th = null;
                pa3.g(zstdCompressor, null);
                if (tkVar != null) {
                    try {
                        tkVar.close();
                    } catch (Throwable th) {
                        th = th;
                    }
                }
            } finally {
            }
        } catch (Throwable th2) {
            th = th2;
            if (tkVar != null) {
                try {
                    tkVar.close();
                } catch (Throwable th3) {
                    f73.b(th, th3);
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.rs2, java.io.Flushable
    public void flush() {
        if (this.closed) {
            w82.r("closed");
        } else {
            compress(1);
            this.sink.flush();
        }
    }

    @Override // defpackage.rs2
    public k33 timeout() {
        return this.sink.timeout();
    }

    @Override // defpackage.rs2
    public void write(ik source, long byteCount) {
        source.getClass();
        if (this.closed) {
            w82.r("closed");
        } else {
            this.inputBuffer.write(source, byteCount);
            compress(0);
        }
    }
}
