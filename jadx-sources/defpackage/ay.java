package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ay extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater p = AtomicIntegerFieldUpdater.newUpdater(ay.class, "workerCtl$volatile");
    public final ni3 h;
    public final qf2 i;
    private volatile int indexInArray;
    public cy j;
    public long k;
    public long l;
    public int m;
    public boolean n;
    private volatile Object nextParkedWorker;
    public final /* synthetic */ dy o;
    private volatile /* synthetic */ int workerCtl$volatile;

    public ay(dy dyVar, int i) {
        this.o = dyVar;
        setDaemon(true);
        setContextClassLoader(dy.class.getClassLoader());
        this.h = new ni3();
        this.i = new qf2();
        this.j = cy.k;
        this.nextParkedWorker = dy.r;
        int nanoTime = (int) System.nanoTime();
        this.m = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final h13 a(boolean z) {
        h13 e;
        h13 e2;
        long j;
        cy cyVar = this.j;
        dy dyVar = this.o;
        ni3 ni3Var = this.h;
        cy cyVar2 = cy.h;
        if (cyVar != cyVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = dy.p;
            do {
                j = atomicLongFieldUpdater.get(dyVar);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    h13 g = ni3Var.g();
                    return (g == null && (g = (h13) dyVar.m.d()) == null) ? i(1) : g;
                }
            } while (!dy.p.compareAndSet(dyVar, j, j - 4398046511104L));
            this.j = cyVar2;
        }
        if (z) {
            boolean z2 = d(dyVar.h * 2) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            h13 e3 = ni3Var.e();
            if (e3 != null) {
                return e3;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            h13 e4 = e();
            if (e4 != null) {
                return e4;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.m;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.m = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final h13 e() {
        int d = d(2);
        dy dyVar = this.o;
        eu0 eu0Var = dyVar.m;
        eu0 eu0Var2 = dyVar.l;
        if (d == 0) {
            h13 h13Var = (h13) eu0Var2.d();
            return h13Var != null ? h13Var : (h13) eu0Var.d();
        }
        h13 h13Var2 = (h13) eu0Var.d();
        return h13Var2 != null ? h13Var2 : (h13) eu0Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.o.k);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(cy cyVar) {
        cy cyVar2 = this.j;
        boolean z = cyVar2 == cy.h;
        if (z) {
            dy.p.addAndGet(this.o, 4398046511104L);
        }
        if (cyVar2 != cyVar) {
            this.j = cyVar;
        }
        return z;
    }

    public final h13 i(int i) {
        h13 h13Var;
        long i2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = dy.p;
        dy dyVar = this.o;
        int i3 = (int) (atomicLongFieldUpdater.get(dyVar) & 2097151);
        if (i3 < 2) {
            return null;
        }
        int d = d(i3);
        long j = Long.MAX_VALUE;
        for (int i4 = 0; i4 < i3; i4++) {
            d++;
            if (d > i3) {
                d = 1;
            }
            ay ayVar = (ay) dyVar.n.b(d);
            if (ayVar != null && ayVar != this) {
                ni3 ni3Var = ayVar.h;
                if (i == 3) {
                    h13Var = ni3Var.f();
                } else {
                    ni3Var.getClass();
                    int i5 = ni3.d.get(ni3Var);
                    int i6 = ni3.c.get(ni3Var);
                    boolean z = i == 1;
                    while (i5 != i6 && (!z || ni3.e.get(ni3Var) != 0)) {
                        int i7 = i5 + 1;
                        h13Var = ni3Var.h(i5, z);
                        if (h13Var != null) {
                            break;
                        }
                        i5 = i7;
                    }
                    h13Var = null;
                }
                qf2 qf2Var = this.i;
                if (h13Var != null) {
                    qf2Var.h = h13Var;
                    i2 = -1;
                } else {
                    i2 = ni3Var.i(i, qf2Var);
                }
                if (i2 == -1) {
                    h13 h13Var2 = (h13) qf2Var.h;
                    qf2Var.h = null;
                    return h13Var2;
                }
                if (i2 > 0) {
                    j = Math.min(j, i2);
                }
            }
        }
        if (j == Long.MAX_VALUE) {
            j = 0;
        }
        this.l = j;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay.run():void");
    }
}
