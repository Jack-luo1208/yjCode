package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vd2 implements km {
    public final zi0 h;
    public final ud2 i;
    public final AtomicBoolean j;
    public Object k;
    public hf0 l;
    public yd2 m;
    public boolean n;
    public c5 o;
    public boolean p;
    public boolean q;
    public boolean r;
    public volatile boolean s;
    public volatile c5 t;
    public volatile yd2 u;
    public final vt1 v;
    public final c9 w;
    public final boolean x;

    public vd2(vt1 vt1Var, c9 c9Var, boolean z) {
        vt1Var.getClass();
        this.v = vt1Var;
        this.w = c9Var;
        this.x = z;
        this.h = (zi0) vt1Var.i.i;
        vt1Var.l.getClass();
        ud2 ud2Var = new ud2(this);
        ud2Var.g(vt1Var.D, TimeUnit.MILLISECONDS);
        this.i = ud2Var;
        this.j = new AtomicBoolean();
        this.r = true;
    }

    public static final String a(vd2 vd2Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(vd2Var.s ? "canceled " : "");
        sb.append(vd2Var.x ? "web socket" : "call");
        sb.append(" to ");
        sb.append(((sw0) vd2Var.w.j).f());
        return sb.toString();
    }

    public final void b(yd2 yd2Var) {
        byte[] bArr = ka3.a;
        if (this.m != null) {
            w82.r("Check failed.");
        } else {
            this.m = yd2Var;
            yd2Var.o.add(new td2(this, this.k));
        }
    }

    public final IOException c(IOException iOException) {
        IOException iOException2;
        Socket k;
        byte[] bArr = ka3.a;
        yd2 yd2Var = this.m;
        if (yd2Var != null) {
            synchronized (yd2Var) {
                k = k();
            }
            if (this.m == null) {
                if (k != null) {
                    ka3.d(k);
                }
            } else if (k != null) {
                w82.r("Check failed.");
                return null;
            }
        }
        if (!this.n && this.i.j()) {
            iOException2 = new InterruptedIOException("timeout");
            if (iOException != null) {
                iOException2.initCause(iOException);
            }
        } else {
            iOException2 = iOException;
        }
        if (iOException != null) {
            iOException2.getClass();
        }
        return iOException2;
    }

    public final Object clone() {
        return new vd2(this.v, this.w, this.x);
    }

    public final void d() {
        Socket socket;
        if (this.s) {
            return;
        }
        this.s = true;
        c5 c5Var = this.t;
        if (c5Var != null) {
            ((gf0) c5Var.e).cancel();
        }
        yd2 yd2Var = this.u;
        if (yd2Var == null || (socket = yd2Var.b) == null) {
            return;
        }
        ka3.d(socket);
    }

    public final void e(rm rmVar) {
        sd2 sd2Var;
        rmVar.getClass();
        if (!this.j.compareAndSet(false, true)) {
            w82.r("Already Executed");
            return;
        }
        ox1 ox1Var = ox1.a;
        this.k = ox1.a.g();
        j80 j80Var = this.v.h;
        sd2 sd2Var2 = new sd2(this, rmVar);
        j80Var.getClass();
        synchronized (j80Var) {
            ((ArrayDeque) j80Var.d).add(sd2Var2);
            if (!this.x) {
                String str = ((sw0) this.w.j).e;
                Iterator it = ((ArrayDeque) j80Var.e).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Iterator it2 = ((ArrayDeque) j80Var.d).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                sd2Var = null;
                                break;
                            } else {
                                sd2Var = (sd2) it2.next();
                                if (a21.h(((sw0) sd2Var.j.w.j).e, str)) {
                                    break;
                                }
                            }
                        }
                    } else {
                        sd2Var = (sd2) it.next();
                        if (a21.h(((sw0) sd2Var.j.w.j).e, str)) {
                            break;
                        }
                    }
                }
                if (sd2Var != null) {
                    sd2Var2.h = sd2Var.h;
                }
            }
        }
        j80Var.d();
    }

    public final xi2 f() {
        if (!this.j.compareAndSet(false, true)) {
            w82.r("Already Executed");
            return null;
        }
        this.i.i();
        ox1 ox1Var = ox1.a;
        this.k = ox1.a.g();
        try {
            j80 j80Var = this.v.h;
            synchronized (j80Var) {
                ((ArrayDeque) j80Var.f).add(this);
            }
            return h();
        } finally {
            j80 j80Var2 = this.v.h;
            j80Var2.getClass();
            j80Var2.b((ArrayDeque) j80Var2.f, this);
        }
    }

    public final void g(boolean z) {
        c5 c5Var;
        synchronized (this) {
            if (!this.r) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (c5Var = this.t) != null) {
            ((gf0) c5Var.e).cancel();
            ((vd2) c5Var.c).i(c5Var, true, true, null);
        }
        this.o = null;
    }

    public final xi2 h() {
        ArrayList arrayList = new ArrayList();
        at.W(arrayList, this.v.j);
        arrayList.add(new em(this.v));
        arrayList.add(new em(this.v.q));
        arrayList.add(new em(0, this.v.r));
        arrayList.add(pu.b);
        if (!this.x) {
            at.W(arrayList, this.v.k);
        }
        arrayList.add(new lm(this.x));
        c9 c9Var = this.w;
        vt1 vt1Var = this.v;
        try {
            try {
                xi2 b = new zd2(this, arrayList, 0, null, c9Var, vt1Var.E, vt1Var.F, vt1Var.G).b(c9Var);
                if (this.s) {
                    ka3.c(b);
                    throw new IOException("Canceled");
                }
                j(null);
                return b;
            } catch (IOException e) {
                IOException j = j(e);
                if (j == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw j;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                j(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:48:0x0011, B:10:0x0020, B:12:0x0024, B:13:0x0026, B:15:0x002a, B:19:0x0033, B:21:0x0037, B:7:0x001a), top: B:47:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0024 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:48:0x0011, B:10:0x0020, B:12:0x0024, B:13:0x0026, B:15:0x002a, B:19:0x0033, B:21:0x0037, B:7:0x001a), top: B:47:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.IOException i(defpackage.c5 r3, boolean r4, boolean r5, java.io.IOException r6) {
        /*
            r2 = this;
            r3.getClass()
            c5 r0 = r2.t
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Lc
            goto L5e
        Lc:
            monitor-enter(r2)
            r3 = 1
            r0 = 0
            if (r4 == 0) goto L18
            boolean r1 = r2.p     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L1e
            goto L18
        L16:
            r3 = move-exception
            goto L3f
        L18:
            if (r5 == 0) goto L41
            boolean r1 = r2.q     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L41
        L1e:
            if (r4 == 0) goto L22
            r2.p = r0     // Catch: java.lang.Throwable -> L16
        L22:
            if (r5 == 0) goto L26
            r2.q = r0     // Catch: java.lang.Throwable -> L16
        L26:
            boolean r4 = r2.p     // Catch: java.lang.Throwable -> L16
            if (r4 != 0) goto L30
            boolean r5 = r2.q     // Catch: java.lang.Throwable -> L16
            if (r5 != 0) goto L30
            r5 = r3
            goto L31
        L30:
            r5 = r0
        L31:
            if (r4 != 0) goto L3c
            boolean r4 = r2.q     // Catch: java.lang.Throwable -> L16
            if (r4 != 0) goto L3c
            boolean r4 = r2.r     // Catch: java.lang.Throwable -> L16
            if (r4 != 0) goto L3c
            r0 = r3
        L3c:
            r4 = r0
            r0 = r5
            goto L42
        L3f:
            monitor-exit(r2)
            throw r3
        L41:
            r4 = r0
        L42:
            monitor-exit(r2)
            if (r0 == 0) goto L57
            r5 = 0
            r2.t = r5
            yd2 r5 = r2.m
            if (r5 == 0) goto L57
            monitor-enter(r5)
            int r0 = r5.l     // Catch: java.lang.Throwable -> L54
            int r0 = r0 + r3
            r5.l = r0     // Catch: java.lang.Throwable -> L54
            monitor-exit(r5)
            goto L57
        L54:
            r2 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            throw r2
        L57:
            if (r4 == 0) goto L5e
            java.io.IOException r2 = r2.c(r6)
            return r2
        L5e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd2.i(c5, boolean, boolean, java.io.IOException):java.io.IOException");
    }

    public final IOException j(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.r) {
                this.r = false;
                if (!this.p) {
                    if (!this.q) {
                        z = true;
                    }
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket k() {
        yd2 yd2Var = this.m;
        yd2Var.getClass();
        byte[] bArr = ka3.a;
        ArrayList arrayList = yd2Var.o;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (a21.h((vd2) ((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            w82.r("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.m = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        yd2Var.p = System.nanoTime();
        zi0 zi0Var = this.h;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) zi0Var.d;
        l13 l13Var = (l13) zi0Var.b;
        byte[] bArr2 = ka3.a;
        if (!yd2Var.i) {
            l13Var.c((z70) zi0Var.c, 0L);
            return null;
        }
        yd2Var.i = true;
        concurrentLinkedQueue.remove(yd2Var);
        if (concurrentLinkedQueue.isEmpty()) {
            l13Var.a();
        }
        Socket socket = yd2Var.c;
        socket.getClass();
        return socket;
    }
}
