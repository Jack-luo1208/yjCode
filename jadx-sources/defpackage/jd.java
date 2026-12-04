package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jd implements vt2 {
    public final /* synthetic */ int h = 1;
    public final Object i;
    public final Object j;

    public jd(InputStream inputStream, k33 k33Var) {
        inputStream.getClass();
        this.i = inputStream;
        this.j = k33Var;
    }

    public jd(ot2 ot2Var, jd jdVar) {
        this.i = ot2Var;
        this.j = jdVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                ot2 ot2Var = (ot2) obj;
                jd jdVar = (jd) this.j;
                ot2Var.i();
                try {
                    jdVar.close();
                    if (ot2Var.j()) {
                        throw ot2Var.l(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!ot2Var.j()) {
                        throw e;
                    }
                    throw ot2Var.l(e);
                } finally {
                    ot2Var.j();
                }
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.vt2
    public final long read(ik ikVar, long j) {
        int i = this.h;
        Object obj = this.i;
        Object obj2 = this.j;
        ikVar.getClass();
        switch (i) {
            case 0:
                ot2 ot2Var = (ot2) obj;
                jd jdVar = (jd) obj2;
                ot2Var.i();
                try {
                    long read = jdVar.read(ikVar, 8192L);
                    if (ot2Var.j()) {
                        throw ot2Var.l(null);
                    }
                    return read;
                } catch (IOException e) {
                    if (ot2Var.j()) {
                        throw ot2Var.l(e);
                    }
                    throw e;
                } finally {
                    ot2Var.j();
                }
            default:
                try {
                    ((k33) obj2).f();
                    np2 M = ikVar.M(1);
                    int read2 = ((InputStream) obj).read(M.a, M.c, (int) Math.min(8192L, 8192 - M.c));
                    if (read2 == -1) {
                        if (M.b == M.c) {
                            ikVar.h = M.a();
                            pp2.a(M);
                        }
                        return -1L;
                    }
                    M.c += read2;
                    long j2 = read2;
                    ikVar.i += j2;
                    return j2;
                } catch (AssertionError e2) {
                    Logger logger = qj3.a;
                    if (e2.getCause() != null) {
                        String message = e2.getMessage();
                        if (message != null ? yx2.F0(message, "getsockname failed") : false) {
                            throw new IOException(e2);
                        }
                    }
                    throw e2;
                }
        }
    }

    @Override // defpackage.vt2
    public final k33 timeout() {
        switch (this.h) {
            case 0:
                return (ot2) this.i;
            default:
                return (k33) this.j;
        }
    }

    public final String toString() {
        switch (this.h) {
            case 0:
                return "AsyncTimeout.source(" + ((jd) this.j) + ')';
            default:
                return "source(" + ((InputStream) this.i) + ')';
        }
    }
}
