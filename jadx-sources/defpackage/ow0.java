package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ow0 {
    public long a;
    public long b;
    public long c;
    public long d;
    public final ArrayDeque e;
    public boolean f;
    public final mw0 g;
    public final lw0 h;
    public final nw0 i;
    public final nw0 j;
    public int k;
    public IOException l;
    public final int m;
    public final hw0 n;

    public ow0(int i, hw0 hw0Var, boolean z, boolean z2, xu0 xu0Var) {
        hw0Var.getClass();
        this.m = i;
        this.n = hw0Var;
        this.d = hw0Var.x.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.e = arrayDeque;
        this.g = new mw0(this, hw0Var.w.a(), z2);
        this.h = new lw0(this, z);
        this.i = new nw0(this);
        this.j = new nw0(this);
        if (xu0Var == null) {
            if (h()) {
                return;
            }
            w82.r("remotely-initiated streams should have headers");
            throw null;
        }
        if (h()) {
            w82.r("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(xu0Var);
    }

    public final void a() {
        boolean z;
        boolean i;
        byte[] bArr = ka3.a;
        synchronized (this) {
            try {
                mw0 mw0Var = this.g;
                if (!mw0Var.l && mw0Var.j) {
                    lw0 lw0Var = this.h;
                    if (!lw0Var.j) {
                        if (lw0Var.i) {
                        }
                    }
                    z = true;
                    i = i();
                }
                z = false;
                i = i();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(9, null);
        } else {
            if (i) {
                return;
            }
            this.n.m(this.m);
        }
    }

    public final void b() {
        lw0 lw0Var = this.h;
        if (lw0Var.i) {
            ya.t("stream closed");
            return;
        }
        if (lw0Var.j) {
            ya.t("stream finished");
            return;
        }
        int i = this.k;
        if (i != 0) {
            IOException iOException = this.l;
            if (iOException != null) {
                throw iOException;
            }
            if (i == 0) {
                throw null;
            }
            throw new vx2(i);
        }
    }

    public final void c(int i, IOException iOException) {
        if (i == 0) {
            throw null;
        }
        if (d(i, iOException)) {
            hw0 hw0Var = this.n;
            hw0Var.getClass();
            hw0Var.D.y(this.m, i);
        }
    }

    public final boolean d(int i, IOException iOException) {
        byte[] bArr = ka3.a;
        synchronized (this) {
            if (this.k != 0) {
                return false;
            }
            if (this.g.l && this.h.j) {
                return false;
            }
            this.k = i;
            this.l = iOException;
            notifyAll();
            this.n.m(this.m);
            return true;
        }
    }

    public final void e(int i) {
        if (i == 0) {
            throw null;
        }
        if (d(i, null)) {
            this.n.y(this.m, i);
        }
    }

    public final synchronized int f() {
        return this.k;
    }

    public final lw0 g() {
        synchronized (this) {
            if (!this.f && !h()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.h;
    }

    public final boolean h() {
        boolean z = (this.m & 1) == 1;
        this.n.getClass();
        return true == z;
    }

    public final synchronized boolean i() {
        try {
            if (this.k != 0) {
                return false;
            }
            mw0 mw0Var = this.g;
            if (!mw0Var.l) {
                if (mw0Var.j) {
                }
                return true;
            }
            lw0 lw0Var = this.h;
            if (lw0Var.j || lw0Var.i) {
                if (this.f) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0006, B:8:0x000e, B:10:0x001f, B:11:0x0023, B:19:0x0016), top: B:3:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(defpackage.xu0 r3, boolean r4) {
        /*
            r2 = this;
            r3.getClass()
            byte[] r0 = defpackage.ka3.a
            monitor-enter(r2)
            boolean r0 = r2.f     // Catch: java.lang.Throwable -> L14
            r1 = 1
            if (r0 == 0) goto L16
            if (r4 != 0) goto Le
            goto L16
        Le:
            mw0 r3 = r2.g     // Catch: java.lang.Throwable -> L14
            r3.getClass()     // Catch: java.lang.Throwable -> L14
            goto L1d
        L14:
            r3 = move-exception
            goto L35
        L16:
            r2.f = r1     // Catch: java.lang.Throwable -> L14
            java.util.ArrayDeque r0 = r2.e     // Catch: java.lang.Throwable -> L14
            r0.add(r3)     // Catch: java.lang.Throwable -> L14
        L1d:
            if (r4 == 0) goto L23
            mw0 r3 = r2.g     // Catch: java.lang.Throwable -> L14
            r3.l = r1     // Catch: java.lang.Throwable -> L14
        L23:
            boolean r3 = r2.i()     // Catch: java.lang.Throwable -> L14
            r2.notifyAll()     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)
            if (r3 != 0) goto L34
            hw0 r3 = r2.n
            int r2 = r2.m
            r3.m(r2)
        L34:
            return
        L35:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow0.j(xu0, boolean):void");
    }
}
