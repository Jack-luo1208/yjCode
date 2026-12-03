package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dy implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater o = AtomicLongFieldUpdater.newUpdater(dy.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater p = AtomicLongFieldUpdater.newUpdater(dy.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater q = AtomicIntegerFieldUpdater.newUpdater(dy.class, "_isTerminated$volatile");
    public static final kc0 r = new kc0("NOT_IN_STACK", 2);
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    public final int h;
    public final int i;
    public final long j;
    public final String k;
    public final eu0 l;
    public final eu0 m;
    public final hi2 n;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public dy(int i, int i2, long j, String str) {
        this.h = i;
        this.i = i2;
        this.j = j;
        this.k = str;
        if (i < 1) {
            ya.f(st2.g("Core pool size ", i, " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            ya.f(st2.e(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            ya.f(st2.g("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.l = new eu0();
        this.m = new eu0();
        this.n = new hi2((i + 1) * 2);
        this.controlState$volatile = i << 42;
    }

    public static /* synthetic */ void m(dy dyVar, Runnable runnable, int i) {
        dyVar.j(runnable, false, (i & 4) == 0);
    }

    public final int b() {
        synchronized (this.n) {
            try {
                if (q.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = p;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.h) {
                    return 0;
                }
                if (i >= this.i) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.n.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                ay ayVar = new ay(this, i3);
                this.n.c(i3, ayVar);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                ayVar.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x006c, code lost:
    
        if (r0 == null) goto L33;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.dy.q
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof defpackage.ay
            r3 = 0
            if (r1 == 0) goto L17
            ay r0 = (defpackage.ay) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L20
            dy r1 = r0.o
            if (r1 == r8) goto L1f
            goto L20
        L1f:
            r3 = r0
        L20:
            hi2 r0 = r8.n
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = defpackage.dy.p     // Catch: java.lang.Throwable -> La7
            long r4 = r1.get(r8)     // Catch: java.lang.Throwable -> La7
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r1 = (int) r4
            monitor-exit(r0)
            if (r2 > r1) goto L5c
            r0 = r2
        L32:
            hi2 r4 = r8.n
            java.lang.Object r4 = r4.b(r0)
            r4.getClass()
            ay r4 = (defpackage.ay) r4
            if (r4 == r3) goto L57
        L3f:
            java.lang.Thread$State r5 = r4.getState()
            java.lang.Thread$State r6 = java.lang.Thread.State.TERMINATED
            if (r5 == r6) goto L50
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r5 = 10000(0x2710, double:4.9407E-320)
            r4.join(r5)
            goto L3f
        L50:
            ni3 r4 = r4.h
            eu0 r5 = r8.m
            r4.d(r5)
        L57:
            if (r0 == r1) goto L5c
            int r0 = r0 + 1
            goto L32
        L5c:
            eu0 r0 = r8.m
            r0.b()
            eu0 r0 = r8.l
            r0.b()
        L66:
            if (r3 == 0) goto L6e
            h13 r0 = r3.a(r2)
            if (r0 != 0) goto L96
        L6e:
            eu0 r0 = r8.l
            java.lang.Object r0 = r0.d()
            h13 r0 = (defpackage.h13) r0
            if (r0 != 0) goto L96
            eu0 r0 = r8.m
            java.lang.Object r0 = r0.d()
            h13 r0 = (defpackage.h13) r0
            if (r0 != 0) goto L96
            if (r3 == 0) goto L89
            cy r0 = defpackage.cy.l
            r3.h(r0)
        L89:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.dy.o
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.dy.p
            r0.set(r8, r1)
            return
        L96:
            r0.run()     // Catch: java.lang.Throwable -> L9a
            goto L66
        L9a:
            r0 = move-exception
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r1.getUncaughtExceptionHandler()
            r4.uncaughtException(r1, r0)
            goto L66
        La7:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy.close():void");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m(this, runnable, 6);
    }

    public final void j(Runnable runnable, boolean z, boolean z2) {
        h13 k13Var;
        cy cyVar;
        p13.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof h13) {
            k13Var = (h13) runnable;
            k13Var.h = nanoTime;
            k13Var.i = z;
        } else {
            k13Var = new k13(runnable, nanoTime, z);
        }
        boolean z3 = k13Var.i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p;
        long addAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        ay ayVar = null;
        ay ayVar2 = currentThread instanceof ay ? (ay) currentThread : null;
        if (ayVar2 != null && ayVar2.o == this) {
            ayVar = ayVar2;
        }
        if (ayVar != null && (cyVar = ayVar.j) != cy.l && (k13Var.i || cyVar != cy.i)) {
            ayVar.n = true;
            k13Var = ayVar.h.a(k13Var, z2);
        }
        if (k13Var != null) {
            if (!(k13Var.i ? this.m.a(k13Var) : this.l.a(k13Var))) {
                throw new RejectedExecutionException(st2.o(new StringBuilder(), this.k, " was terminated"));
            }
        }
        if (z3) {
            if (u() || r(addAndGet)) {
                return;
            }
            u();
            return;
        }
        if (u() || r(atomicLongFieldUpdater.get(this))) {
            return;
        }
        u();
    }

    public final void n(ay ayVar, int i, int i2) {
        while (true) {
            long j = o.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = ayVar.c();
                    while (true) {
                        if (c == r) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        ay ayVar2 = (ay) c;
                        int b = ayVar2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = ayVar2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                dy dyVar = this;
                if (o.compareAndSet(dyVar, j, i3 | j2)) {
                    return;
                } else {
                    this = dyVar;
                }
            }
        }
    }

    public final boolean r(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.h;
        if (i < i2) {
            int b = b();
            if (b == 1 && i2 > 1) {
                b();
            }
            if (b > 0) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        hi2 hi2Var = this.n;
        int a = hi2Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            ay ayVar = (ay) hi2Var.b(i6);
            if (ayVar != null) {
                int c = ayVar.h.c();
                int ordinal = ayVar.j.ordinal();
                if (ordinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(c);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(c);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i3++;
                } else if (ordinal == 3) {
                    i4++;
                    if (c > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(c);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (ordinal != 4) {
                        ka1.a();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = p.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.k);
        sb4.append('@');
        sb4.append(f00.I(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.h;
        sb4.append(i7);
        sb4.append(", max = ");
        sb4.append(this.i);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.l.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.m.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public final boolean u() {
        dy dyVar;
        kc0 kc0Var;
        int i;
        while (true) {
            long j = o.get(this);
            ay ayVar = (ay) this.n.b((int) (2097151 & j));
            if (ayVar == null) {
                ayVar = null;
                dyVar = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = ayVar.c();
                while (true) {
                    kc0Var = r;
                    if (c == kc0Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    ay ayVar2 = (ay) c;
                    i = ayVar2.b();
                    if (i != 0) {
                        break;
                    }
                    c = ayVar2.c();
                    j = j;
                }
                if (i >= 0) {
                    dy dyVar2 = this;
                    boolean compareAndSet = o.compareAndSet(dyVar2, j, i | j2);
                    dyVar = dyVar2;
                    if (compareAndSet) {
                        ayVar.g(kc0Var);
                    }
                    this = dyVar;
                } else {
                    continue;
                }
            }
            if (ayVar == null) {
                return false;
            }
            if (ay.p.compareAndSet(ayVar, -1, 0)) {
                LockSupport.unpark(ayVar);
                return true;
            }
            this = dyVar;
        }
    }
}
