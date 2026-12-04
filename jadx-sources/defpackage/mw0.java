package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mw0 implements vt2 {
    public final ik h = new ik();
    public final ik i = new ik();
    public boolean j;
    public final long k;
    public boolean l;
    public final /* synthetic */ ow0 m;

    public mw0(ow0 ow0Var, long j, boolean z) {
        this.m = ow0Var;
        this.k = j;
        this.l = z;
    }

    public final void b(long j) {
        byte[] bArr = ka3.a;
        this.m.n.r(j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        synchronized (this.m) {
            this.j = true;
            ik ikVar = this.i;
            j = ikVar.i;
            ikVar.b();
            this.m.notifyAll();
        }
        if (j > 0) {
            b(j);
        }
        this.m.a();
    }

    @Override // defpackage.vt2
    public final long read(ik ikVar, long j) {
        Throwable th;
        boolean z;
        long j2;
        ikVar.getClass();
        do {
            synchronized (this.m) {
                this.m.i.i();
                try {
                    th = null;
                    if (this.m.f() != 0) {
                        ow0 ow0Var = this.m;
                        Throwable th2 = ow0Var.l;
                        if (th2 == null) {
                            int f = ow0Var.f();
                            if (f == 0) {
                                throw null;
                            }
                            th2 = new vx2(f);
                        }
                        th = th2;
                    }
                    if (this.j) {
                        throw new IOException("stream closed");
                    }
                    ik ikVar2 = this.i;
                    long j3 = ikVar2.i;
                    z = false;
                    if (j3 > 0) {
                        j2 = ikVar2.read(ikVar, Math.min(8192L, j3));
                        ow0 ow0Var2 = this.m;
                        long j4 = ow0Var2.a + j2;
                        ow0Var2.a = j4;
                        long j5 = j4 - ow0Var2.b;
                        if (th == null && j5 >= ow0Var2.n.w.a() / 2) {
                            ow0 ow0Var3 = this.m;
                            ow0Var3.n.D(ow0Var3.m, j5);
                            ow0 ow0Var4 = this.m;
                            ow0Var4.b = ow0Var4.a;
                        }
                    } else {
                        if (!this.l && th == null) {
                            try {
                                this.m.wait();
                                z = true;
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        }
                        j2 = -1;
                    }
                    this.m.i.l();
                } catch (Throwable th3) {
                    this.m.i.l();
                    throw th3;
                }
            }
        } while (z);
        if (j2 != -1) {
            b(j2);
            return j2;
        }
        if (th == null) {
            return -1L;
        }
        throw th;
    }

    @Override // defpackage.vt2
    public final k33 timeout() {
        return this.m.i;
    }
}
