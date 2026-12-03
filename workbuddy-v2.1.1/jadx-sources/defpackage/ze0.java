package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ze0 extends ve0 implements o30 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater l = AtomicReferenceFieldUpdater.newUpdater(ze0.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater m;
    public static final /* synthetic */ AtomicIntegerFieldUpdater n;
    public static final /* synthetic */ long o;
    public static final /* synthetic */ long p;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = rl2.a;
        p = unsafe.objectFieldOffset(ze0.class.getDeclaredField("_queue$volatile"));
        m = AtomicReferenceFieldUpdater.newUpdater(ze0.class, Object.class, "_delayed$volatile");
        o = unsafe.objectFieldOffset(ze0.class.getDeclaredField("_delayed$volatile"));
        n = AtomicIntegerFieldUpdater.newUpdater(ze0.class, "_isCompleted$volatile");
    }

    @Override // defpackage.ve0
    public final long K() {
        if (L()) {
            return 0L;
        }
        P();
        Runnable N = N();
        if (N == null) {
            return R();
        }
        N.run();
        return 0L;
    }

    public final void M() {
        ze0 ze0Var;
        Unsafe unsafe;
        kc0 kc0Var = jo0.c;
        while (true) {
            l.getClass();
            Unsafe unsafe2 = rl2.a;
            long j = p;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe3 = rl2.a;
                    ze0Var = this;
                    if (unsafe3.compareAndSwapObject(ze0Var, p, (Object) null, kc0Var)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(ze0Var, j) != null) {
                        break;
                    } else {
                        this = ze0Var;
                    }
                }
            } else {
                ze0Var = this;
                if (objectVolatile instanceof xh1) {
                    ((xh1) objectVolatile).c();
                    return;
                }
                if (objectVolatile == kc0Var) {
                    return;
                }
                xh1 xh1Var = new xh1(8, true);
                xh1Var.a((Runnable) objectVolatile);
                do {
                    unsafe = rl2.a;
                    if (unsafe.compareAndSwapObject(ze0Var, p, objectVolatile, xh1Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(ze0Var, j) == objectVolatile);
            }
            this = ze0Var;
        }
    }

    public final Runnable N() {
        ze0 ze0Var;
        Unsafe unsafe;
        while (true) {
            l.getClass();
            Unsafe unsafe2 = rl2.a;
            long j = p;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                return null;
            }
            if (objectVolatile instanceof xh1) {
                xh1 xh1Var = (xh1) objectVolatile;
                Object e = xh1Var.e();
                if (e != xh1.g) {
                    return (Runnable) e;
                }
                xh1 d = xh1Var.d();
                while (true) {
                    Unsafe unsafe3 = rl2.a;
                    ze0Var = this;
                    if (!unsafe3.compareAndSwapObject(ze0Var, p, objectVolatile, d) && unsafe3.getObjectVolatile(ze0Var, j) == objectVolatile) {
                        this = ze0Var;
                    }
                }
            } else {
                ze0Var = this;
                if (objectVolatile == jo0.c) {
                    return null;
                }
                do {
                    unsafe = rl2.a;
                    if (unsafe.compareAndSwapObject(ze0Var, p, objectVolatile, (Object) null)) {
                        return (Runnable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(ze0Var, j) == objectVolatile);
            }
            this = ze0Var;
        }
    }

    public void O(Runnable runnable) {
        P();
        if (!Q(runnable)) {
            r10.q.O(runnable);
            return;
        }
        Thread S = S();
        if (Thread.currentThread() != S) {
            LockSupport.unpark(S);
        }
    }

    public final void P() {
        xe0 xe0Var;
        m.getClass();
        ye0 ye0Var = (ye0) rl2.a.getObjectVolatile(this, o);
        if (ye0Var == null || z23.b.get(ye0Var) == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (ye0Var) {
                try {
                    xe0[] xe0VarArr = ye0Var.a;
                    xe0 xe0Var2 = xe0VarArr != null ? xe0VarArr[0] : null;
                    if (xe0Var2 != null) {
                        xe0Var = ((nanoTime - xe0Var2.h) > 0L ? 1 : ((nanoTime - xe0Var2.h) == 0L ? 0 : -1)) >= 0 ? Q(xe0Var2) : false ? ye0Var.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (xe0Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Q(java.lang.Runnable r10) {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.ze0.l
            r0.getClass()
            sun.misc.Unsafe r0 = defpackage.rl2.a
            long r6 = defpackage.ze0.p
            java.lang.Object r4 = r0.getObjectVolatile(r9, r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.ze0.n
            int r0 = r0.get(r9)
            r8 = 1
            if (r0 != r8) goto L17
            goto L5c
        L17:
            if (r4 != 0) goto L2e
        L19:
            sun.misc.Unsafe r0 = defpackage.rl2.a
            long r2 = defpackage.ze0.p
            r4 = 0
            r1 = r9
            r5 = r10
            boolean r2 = r0.compareAndSwapObject(r1, r2, r4, r5)
            if (r2 == 0) goto L27
            goto L79
        L27:
            java.lang.Object r0 = r0.getObjectVolatile(r9, r6)
            if (r0 == 0) goto L19
            goto L0
        L2e:
            boolean r0 = r4 instanceof defpackage.xh1
            if (r0 == 0) goto L58
            r0 = r4
            xh1 r0 = (defpackage.xh1) r0
            int r2 = r0.a(r10)
            if (r2 == 0) goto L79
            if (r2 == r8) goto L41
            r0 = 2
            if (r2 == r0) goto L5c
            goto L0
        L41:
            xh1 r5 = r0.d()
        L45:
            sun.misc.Unsafe r0 = defpackage.rl2.a
            long r2 = defpackage.ze0.p
            r1 = r9
            boolean r2 = r0.compareAndSwapObject(r1, r2, r4, r5)
            if (r2 == 0) goto L51
            goto L0
        L51:
            java.lang.Object r0 = r0.getObjectVolatile(r9, r6)
            if (r0 == r4) goto L45
            goto L0
        L58:
            kc0 r0 = defpackage.jo0.c
            if (r4 != r0) goto L5e
        L5c:
            r0 = 0
            return r0
        L5e:
            xh1 r5 = new xh1
            r0 = 8
            r5.<init>(r0, r8)
            r0 = r4
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r5.a(r0)
            r5.a(r10)
        L6e:
            sun.misc.Unsafe r0 = defpackage.rl2.a
            long r2 = defpackage.ze0.p
            r1 = r9
            boolean r2 = r0.compareAndSwapObject(r1, r2, r4, r5)
            if (r2 == 0) goto L7a
        L79:
            return r8
        L7a:
            java.lang.Object r0 = r0.getObjectVolatile(r9, r6)
            if (r0 == r4) goto L6e
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ze0.Q(java.lang.Runnable):boolean");
    }

    public final long R() {
        xe0 xe0Var;
        wb wbVar = this.j;
        if (((wbVar == null || wbVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
            l.getClass();
            Unsafe unsafe = rl2.a;
            Object objectVolatile = unsafe.getObjectVolatile(this, p);
            if (objectVolatile != null) {
                if (objectVolatile instanceof xh1) {
                    long j = xh1.f.get((xh1) objectVolatile);
                    if (((int) (1073741823 & j)) != ((int) ((j & 1152921503533105152L) >> 30))) {
                        return 0L;
                    }
                } else if (objectVolatile == jo0.c) {
                    return Long.MAX_VALUE;
                }
            }
            m.getClass();
            ye0 ye0Var = (ye0) unsafe.getObjectVolatile(this, o);
            if (ye0Var != null) {
                synchronized (ye0Var) {
                    xe0[] xe0VarArr = ye0Var.a;
                    xe0Var = xe0VarArr != null ? xe0VarArr[0] : null;
                }
                if (xe0Var != null) {
                    long nanoTime = xe0Var.h - System.nanoTime();
                    if (nanoTime >= 0) {
                        return nanoTime;
                    }
                }
            }
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public abstract Thread S();

    public final boolean T() {
        wb wbVar = this.j;
        if (wbVar != null ? wbVar.isEmpty() : true) {
            m.getClass();
            Unsafe unsafe = rl2.a;
            ye0 ye0Var = (ye0) unsafe.getObjectVolatile(this, o);
            if (ye0Var != null && z23.b.get(ye0Var) != 0) {
                return false;
            }
            l.getClass();
            Object objectVolatile = unsafe.getObjectVolatile(this, p);
            if (objectVolatile != null) {
                if (objectVolatile instanceof xh1) {
                    long j = xh1.f.get((xh1) objectVolatile);
                    return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == jo0.c) {
                }
            }
            return true;
        }
        return false;
    }

    public void U(long j, xe0 xe0Var) {
        r10.q.X(j, xe0Var);
    }

    public final void V() {
        xe0 b;
        long nanoTime = System.nanoTime();
        while (true) {
            m.getClass();
            ye0 ye0Var = (ye0) rl2.a.getObjectVolatile(this, o);
            if (ye0Var == null) {
                return;
            }
            synchronized (ye0Var) {
                b = z23.b.get(ye0Var) > 0 ? ye0Var.b(0) : null;
            }
            if (b == null) {
                return;
            } else {
                U(nanoTime, b);
            }
        }
    }

    public final void W() {
        l.getClass();
        Unsafe unsafe = rl2.a;
        unsafe.putObjectVolatile(this, p, (Object) null);
        m.getClass();
        unsafe.putObjectVolatile(this, o, (Object) null);
    }

    public final void X(long j, xe0 xe0Var) {
        Thread S;
        int Y = Y(j, xe0Var);
        if (Y == 0) {
            if (!Z(xe0Var) || Thread.currentThread() == (S = S())) {
                return;
            }
            LockSupport.unpark(S);
            return;
        }
        if (Y == 1) {
            U(j, xe0Var);
        } else {
            if (Y == 2) {
                return;
            }
            w82.r("unexpected result");
        }
    }

    public final int Y(long j, xe0 xe0Var) {
        ze0 ze0Var;
        Unsafe unsafe;
        if (n.get(this) == 1) {
            return 1;
        }
        m.getClass();
        Unsafe unsafe2 = rl2.a;
        long j2 = o;
        ye0 ye0Var = (ye0) unsafe2.getObjectVolatile(this, j2);
        if (ye0Var == null) {
            ye0 ye0Var2 = new ye0();
            ye0Var2.c = j;
            while (true) {
                unsafe = rl2.a;
                ze0Var = this;
                if (!unsafe.compareAndSwapObject(ze0Var, o, (Object) null, ye0Var2) && unsafe.getObjectVolatile(ze0Var, j2) == null) {
                    this = ze0Var;
                }
            }
            Object objectVolatile = unsafe.getObjectVolatile(ze0Var, j2);
            objectVolatile.getClass();
            ye0Var = (ye0) objectVolatile;
        } else {
            ze0Var = this;
        }
        return xe0Var.b(j, ye0Var, ze0Var);
    }

    public final boolean Z(xe0 xe0Var) {
        m.getClass();
        ye0 ye0Var = (ye0) rl2.a.getObjectVolatile(this, o);
        if (ye0Var != null) {
            synchronized (ye0Var) {
                xe0[] xe0VarArr = ye0Var.a;
                r0 = xe0VarArr != null ? xe0VarArr[0] : null;
            }
        }
        return r0 == xe0Var;
    }

    @Override // defpackage.xx
    public final void dispatch(vx vxVar, Runnable runnable) {
        O(runnable);
    }

    @Override // defpackage.o30
    public final void j(long j, sn snVar) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            we0 we0Var = new we0(this, j2 + nanoTime, snVar);
            X(nanoTime, we0Var);
            snVar.x(new nn(2, we0Var));
        }
    }

    @Override // defpackage.ve0
    public void shutdown() {
        y23.a.set(null);
        n.set(this, 1);
        M();
        while (K() <= 0) {
        }
        V();
    }
}
