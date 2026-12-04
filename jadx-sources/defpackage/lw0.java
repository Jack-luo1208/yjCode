package defpackage;

import java.io.InterruptedIOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lw0 implements rs2 {
    public final ik h = new ik();
    public boolean i;
    public final boolean j;
    public final /* synthetic */ ow0 k;

    public lw0(ow0 ow0Var, boolean z) {
        this.k = ow0Var;
        this.j = z;
    }

    /* JADX WARN: Finally extract failed */
    public final void b(boolean z) {
        long min;
        boolean z2;
        synchronized (this.k) {
            this.k.j.i();
            while (true) {
                try {
                    ow0 ow0Var = this.k;
                    if (ow0Var.c < ow0Var.d || this.j || this.i || ow0Var.f() != 0) {
                        break;
                    }
                    try {
                        this.k.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.k.j.l();
            this.k.b();
            ow0 ow0Var2 = this.k;
            min = Math.min(ow0Var2.d - ow0Var2.c, this.h.i);
            ow0 ow0Var3 = this.k;
            ow0Var3.c += min;
            z2 = z && min == this.h.i && ow0Var3.f() == 0;
        }
        this.k.j.i();
        try {
            ow0 ow0Var4 = this.k;
            ow0Var4.n.u(ow0Var4.m, z2, this.h, min);
        } finally {
            this.k.j.l();
        }
    }

    @Override // defpackage.rs2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ow0 ow0Var = this.k;
        byte[] bArr = ka3.a;
        synchronized (ow0Var) {
            if (this.i) {
                return;
            }
            boolean z = this.k.f() == 0;
            ow0 ow0Var2 = this.k;
            if (!ow0Var2.h.j) {
                if (this.h.i > 0) {
                    while (this.h.i > 0) {
                        b(true);
                    }
                } else if (z) {
                    ow0Var2.n.u(ow0Var2.m, true, null, 0L);
                }
            }
            synchronized (this.k) {
                this.i = true;
            }
            this.k.n.flush();
            this.k.a();
        }
    }

    @Override // defpackage.rs2, java.io.Flushable
    public final void flush() {
        ow0 ow0Var = this.k;
        byte[] bArr = ka3.a;
        synchronized (ow0Var) {
            this.k.b();
        }
        while (this.h.i > 0) {
            b(false);
            this.k.n.flush();
        }
    }

    @Override // defpackage.rs2
    public final k33 timeout() {
        return this.k.j;
    }

    @Override // defpackage.rs2
    public final void write(ik ikVar, long j) {
        ikVar.getClass();
        byte[] bArr = ka3.a;
        ik ikVar2 = this.h;
        ikVar2.write(ikVar, j);
        while (ikVar2.i >= 16384) {
            b(false);
        }
    }
}
