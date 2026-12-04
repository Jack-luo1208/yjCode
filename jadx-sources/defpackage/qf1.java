package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qf1 extends xx implements o30 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(qf1.class, "runningWorkers$volatile");
    public final /* synthetic */ o30 h;
    public final xx i;
    public final int j;
    public final String k;
    public final vh1 l;
    public final Object m;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public qf1(xx xxVar, int i, String str) {
        o30 o30Var = xxVar instanceof o30 ? (o30) xxVar : null;
        this.h = o30Var == null ? s10.a : o30Var;
        this.i = xxVar;
        this.j = i;
        this.k = str;
        this.l = new vh1();
        this.m = new Object();
    }

    public final boolean D() {
        synchronized (this.m) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
            if (atomicIntegerFieldUpdater.get(this) >= this.j) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.xx
    public final void dispatch(vx vxVar, Runnable runnable) {
        Runnable y;
        this.l.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        if (atomicIntegerFieldUpdater.get(this) >= this.j || !D() || (y = y()) == null) {
            return;
        }
        try {
            ij.Z(this.i, this, new u(this, 7, y));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.xx
    public final void dispatchYield(vx vxVar, Runnable runnable) {
        Runnable y;
        this.l.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        if (atomicIntegerFieldUpdater.get(this) >= this.j || !D() || (y = y()) == null) {
            return;
        }
        try {
            this.i.dispatchYield(this, new u(this, 7, y));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.o30
    public final void j(long j, sn snVar) {
        this.h.j(j, snVar);
    }

    @Override // defpackage.xx
    public final xx limitedParallelism(int i, String str) {
        fr0.b(i);
        return i >= this.j ? str != null ? new jp1(this, str) : this : super.limitedParallelism(i, str);
    }

    @Override // defpackage.xx
    public final String toString() {
        String str = this.k;
        if (str != null) {
            return str;
        }
        return this.i + ".limitedParallelism(" + this.j + ')';
    }

    public final Runnable y() {
        while (true) {
            Runnable runnable = (Runnable) this.l.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.m) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.l.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
