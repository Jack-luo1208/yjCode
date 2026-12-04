package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ni3 {
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(ni3.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ long f = rl2.a.objectFieldOffset(ni3.class.getDeclaredField("lastScheduledTask$volatile"));
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(ni3.class, "producerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(ni3.class, "consumerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(ni3.class, "blockingTasksInBuffer$volatile");

    public final h13 a(h13 h13Var, boolean z) {
        if (z) {
            return b(h13Var);
        }
        b.getClass();
        h13 h13Var2 = (h13) rl2.a.getAndSetObject(this, f, h13Var);
        if (h13Var2 == null) {
            return null;
        }
        return b(h13Var2);
    }

    public final h13 b(h13 h13Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c;
        if (atomicIntegerFieldUpdater.get(this) - d.get(this) == 127) {
            return h13Var;
        }
        if (h13Var.i) {
            e.incrementAndGet(this);
        }
        int i = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(i) == null) {
                atomicReferenceArray.lazySet(i, h13Var);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int c() {
        b.getClass();
        Object objectVolatile = rl2.a.getObjectVolatile(this, f);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c;
        return objectVolatile != null ? (atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this)) + 1 : atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this);
    }

    public final void d(eu0 eu0Var) {
        b.getClass();
        h13 h13Var = (h13) rl2.a.getAndSetObject(this, f, (Object) null);
        if (h13Var != null) {
            eu0Var.a(h13Var);
        }
        while (true) {
            h13 f2 = f();
            if (f2 == null) {
                return;
            } else {
                eu0Var.a(f2);
            }
        }
    }

    public final h13 e() {
        b.getClass();
        h13 h13Var = (h13) rl2.a.getAndSetObject(this, f, (Object) null);
        return h13Var == null ? f() : h13Var;
    }

    public final h13 f() {
        h13 h13Var;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (h13Var = (h13) this.a.getAndSet(i2, null)) != null) {
                if (h13Var.i) {
                    e.decrementAndGet(this);
                }
                return h13Var;
            }
        }
    }

    public final h13 g() {
        ni3 ni3Var;
        while (true) {
            b.getClass();
            Unsafe unsafe = rl2.a;
            long j = f;
            h13 h13Var = (h13) unsafe.getObjectVolatile(this, j);
            if (h13Var != null && h13Var.i) {
                while (true) {
                    Unsafe unsafe2 = rl2.a;
                    ni3Var = this;
                    if (unsafe2.compareAndSwapObject(ni3Var, f, h13Var, (Object) null)) {
                        return h13Var;
                    }
                    if (unsafe2.getObjectVolatile(ni3Var, j) != h13Var) {
                        break;
                    }
                    this = ni3Var;
                }
            }
            this = ni3Var;
        }
        ni3 ni3Var2 = this;
        int i = d.get(ni3Var2);
        int i2 = c.get(ni3Var2);
        while (i != i2 && e.get(ni3Var2) != 0) {
            i2--;
            h13 h = ni3Var2.h(i2, true);
            if (h != null) {
                return h;
            }
        }
        return null;
    }

    public final h13 h(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        h13 h13Var = (h13) atomicReferenceArray.get(i2);
        if (h13Var != null && h13Var.i == z) {
            while (!atomicReferenceArray.compareAndSet(i2, h13Var, null)) {
                if (atomicReferenceArray.get(i2) != h13Var) {
                }
            }
            if (z) {
                e.decrementAndGet(this);
            }
            return h13Var;
        }
        return null;
    }

    public final long i(int i, qf2 qf2Var) {
        ni3 ni3Var;
        while (true) {
            b.getClass();
            Unsafe unsafe = rl2.a;
            long j = f;
            h13 h13Var = (h13) unsafe.getObjectVolatile(this, j);
            if (h13Var == null) {
                return -2L;
            }
            if (((h13Var.i ? 1 : 2) & i) == 0) {
                return -2L;
            }
            p13.f.getClass();
            long nanoTime = System.nanoTime() - h13Var.h;
            long j2 = p13.b;
            if (nanoTime < j2) {
                return j2 - nanoTime;
            }
            while (true) {
                Unsafe unsafe2 = rl2.a;
                ni3Var = this;
                if (unsafe2.compareAndSwapObject(ni3Var, f, h13Var, (Object) null)) {
                    qf2Var.h = h13Var;
                    return -1L;
                }
                if (unsafe2.getObjectVolatile(ni3Var, j) != h13Var) {
                    break;
                }
                this = ni3Var;
            }
            this = ni3Var;
        }
    }
}
