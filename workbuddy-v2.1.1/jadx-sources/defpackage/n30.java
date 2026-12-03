package defpackage;

import java.io.IOException;
import java.util.zip.Deflater;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n30 implements rs2 {
    public final /* synthetic */ int h = 0;
    public boolean i;
    public final Object j;
    public final Object k;

    public n30(ik ikVar, Deflater deflater) {
        this.j = new qd2(ikVar);
        this.k = deflater;
    }

    public n30(xv0 xv0Var) {
        this.k = xv0Var;
        this.j = new vo0(((tk) xv0Var.h).timeout());
    }

    public void b(boolean z) {
        np2 M;
        int deflate;
        Deflater deflater = (Deflater) this.k;
        qd2 qd2Var = (qd2) this.j;
        ik ikVar = qd2Var.i;
        while (true) {
            M = ikVar.M(1);
            byte[] bArr = M.a;
            int i = M.c;
            if (z) {
                try {
                    deflate = deflater.deflate(bArr, i, 8192 - i, 2);
                } catch (NullPointerException e) {
                    throw new IOException("Deflater already closed", e);
                }
            } else {
                deflate = deflater.deflate(bArr, i, 8192 - i);
            }
            if (deflate > 0) {
                M.c += deflate;
                ikVar.i += deflate;
                qd2Var.t();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (M.b == M.c) {
            ikVar.h = M.a();
            pp2.a(M);
        }
    }

    @Override // defpackage.rs2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.h;
        Object obj = this.j;
        Object obj2 = this.k;
        switch (i) {
            case 0:
                Deflater deflater = (Deflater) obj2;
                if (this.i) {
                    return;
                }
                try {
                    deflater.finish();
                    b(false);
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    deflater.end();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                try {
                    ((qd2) obj).close();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                }
                this.i = true;
                if (th != null) {
                    throw th;
                }
                return;
            default:
                xv0 xv0Var = (xv0) obj2;
                if (this.i) {
                    return;
                }
                this.i = true;
                vo0 vo0Var = (vo0) obj;
                k33 k33Var = vo0Var.e;
                vo0Var.e = k33.d;
                k33Var.a();
                k33Var.b();
                xv0Var.b = 3;
                return;
        }
    }

    @Override // defpackage.rs2, java.io.Flushable
    public final void flush() {
        switch (this.h) {
            case 0:
                b(true);
                ((qd2) this.j).flush();
                break;
            default:
                if (!this.i) {
                    ((tk) ((xv0) this.k).h).flush();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.rs2
    public final k33 timeout() {
        switch (this.h) {
            case 0:
                return ((qd2) this.j).h.timeout();
            default:
                return (vo0) this.j;
        }
    }

    public String toString() {
        switch (this.h) {
            case 0:
                return "DeflaterSink(" + ((qd2) this.j) + ')';
            default:
                return super.toString();
        }
    }

    @Override // defpackage.rs2
    public final void write(ik ikVar, long j) {
        int i = this.h;
        Object obj = this.k;
        switch (i) {
            case 0:
                Deflater deflater = (Deflater) obj;
                ikVar.getClass();
                f00.m(ikVar.i, 0L, j);
                while (j > 0) {
                    np2 np2Var = ikVar.h;
                    np2Var.getClass();
                    int min = (int) Math.min(j, np2Var.c - np2Var.b);
                    deflater.setInput(np2Var.a, np2Var.b, min);
                    b(false);
                    long j2 = min;
                    ikVar.i -= j2;
                    int i2 = np2Var.b + min;
                    np2Var.b = i2;
                    if (i2 == np2Var.c) {
                        ikVar.h = np2Var.a();
                        pp2.a(np2Var);
                    }
                    j -= j2;
                }
                deflater.setInput(ir0.e, 0, 0);
                return;
            default:
                ikVar.getClass();
                if (this.i) {
                    w82.r("closed");
                    return;
                }
                long j3 = ikVar.i;
                byte[] bArr = ka3.a;
                if (j < 0 || 0 > j3 || j3 < j) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                ((tk) ((xv0) obj).h).write(ikVar, j);
                return;
        }
    }
}
