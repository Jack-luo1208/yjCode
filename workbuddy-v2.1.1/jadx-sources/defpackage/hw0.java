package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hw0 implements Closeable {
    public static final oq2 G;
    public long A;
    public long B;
    public final Socket C;
    public final pw0 D;
    public final d1 E;
    public final LinkedHashSet F;
    public final aw0 h;
    public final LinkedHashMap i = new LinkedHashMap();
    public final String j;
    public int k;
    public int l;
    public boolean m;
    public final n13 n;
    public final l13 o;
    public final l13 p;
    public final l13 q;
    public final is1 r;
    public long s;
    public long t;
    public long u;
    public long v;
    public final oq2 w;
    public oq2 x;
    public long y;
    public long z;

    static {
        oq2 oq2Var = new oq2();
        oq2Var.b(7, WorkletsWebSocket.MAX_16_BIT_LENGTH);
        oq2Var.b(5, 16384);
        G = oq2Var;
    }

    public hw0(c9 c9Var) {
        this.h = (aw0) c9Var.m;
        String str = (String) c9Var.j;
        if (str == null) {
            a21.Z("connectionName");
            throw null;
        }
        this.j = str;
        this.l = 3;
        n13 n13Var = (n13) c9Var.n;
        this.n = n13Var;
        this.o = n13Var.e();
        this.p = n13Var.e();
        this.q = n13Var.e();
        this.r = is1.s;
        oq2 oq2Var = new oq2();
        oq2Var.b(7, WorkletsWebSocket.MAX_MESSAGE_BYTES);
        this.w = oq2Var;
        this.x = G;
        this.B = r0.a();
        Socket socket = (Socket) c9Var.i;
        if (socket == null) {
            a21.Z("socket");
            throw null;
        }
        this.C = socket;
        qd2 qd2Var = (qd2) c9Var.l;
        if (qd2Var == null) {
            a21.Z("sink");
            throw null;
        }
        this.D = new pw0(qd2Var);
        rd2 rd2Var = (rd2) c9Var.k;
        if (rd2Var == null) {
            a21.Z("source");
            throw null;
        }
        this.E = new d1(this, 6, new kw0(rd2Var));
        this.F = new LinkedHashSet();
    }

    public final void D(int i, long j) {
        this.o.c(new gw0(this.j + '[' + i + "] windowUpdate", this, i, j), 0L);
    }

    public final void b(int i, int i2, IOException iOException) {
        int i3;
        ow0[] ow0VarArr = null;
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            throw null;
        }
        byte[] bArr = ka3.a;
        try {
            n(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (!this.i.isEmpty()) {
                    Object[] array = this.i.values().toArray(new ow0[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    ow0VarArr = (ow0[]) array;
                    this.i.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ow0VarArr != null) {
            for (ow0 ow0Var : ow0VarArr) {
                try {
                    ow0Var.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.D.close();
        } catch (IOException unused3) {
        }
        try {
            this.C.close();
        } catch (IOException unused4) {
        }
        this.o.f();
        this.p.f();
        this.q.f();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b(1, 9, null);
    }

    public final void flush() {
        this.D.flush();
    }

    public final synchronized ow0 j(int i) {
        return (ow0) this.i.get(Integer.valueOf(i));
    }

    public final synchronized ow0 m(int i) {
        ow0 ow0Var;
        ow0Var = (ow0) this.i.remove(Integer.valueOf(i));
        notifyAll();
        return ow0Var;
    }

    public final void n(int i) {
        if (i == 0) {
            throw null;
        }
        synchronized (this.D) {
            synchronized (this) {
                if (this.m) {
                    return;
                }
                this.m = true;
                this.D.n(ka3.a, this.k, i);
            }
        }
    }

    public final synchronized void r(long j) {
        long j2 = this.y + j;
        this.y = j2;
        long j3 = j2 - this.z;
        if (j3 >= this.w.a() / 2) {
            D(0, j3);
            this.z += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.D.i);
        r6 = r2;
        r8.A += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(int r9, boolean r10, defpackage.ik r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            pw0 r8 = r8.D
            r8.j(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L68
            monitor-enter(r8)
        L12:
            long r4 = r8.A     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            long r6 = r8.B     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.LinkedHashMap r2 = r8.i     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            goto L12
        L2a:
            r9 = move-exception
            goto L66
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            pw0 r4 = r8.D     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.i     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.A     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.A = r4     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            pw0 r4 = r8.D
            if (r10 == 0) goto L54
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L54
            r5 = 1
            goto L55
        L54:
            r5 = r3
        L55:
            r4.j(r5, r9, r11, r2)
            goto Ld
        L59:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L66:
            monitor-exit(r8)
            throw r9
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw0.u(int, boolean, ik, long):void");
    }

    public final void y(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        this.o.c(new fw0(this.j + '[' + i + "] writeSynReset", this, i, i2, 1), 0L);
    }
}
