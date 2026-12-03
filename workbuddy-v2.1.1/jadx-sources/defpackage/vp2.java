package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class vp2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(vp2.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d;
    public static final /* synthetic */ AtomicReferenceFieldUpdater e;
    public static final /* synthetic */ AtomicLongFieldUpdater f;
    public static final /* synthetic */ AtomicIntegerFieldUpdater g;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long i;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int a;
    public final rn b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = rl2.a;
        h = unsafe.objectFieldOffset(vp2.class.getDeclaredField("head$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(vp2.class, "deqIdx$volatile");
        e = AtomicReferenceFieldUpdater.newUpdater(vp2.class, Object.class, "tail$volatile");
        i = unsafe.objectFieldOffset(vp2.class.getDeclaredField("tail$volatile"));
        f = AtomicLongFieldUpdater.newUpdater(vp2.class, "enqIdx$volatile");
        g = AtomicIntegerFieldUpdater.newUpdater(vp2.class, "_availablePermits$volatile");
    }

    public vp2(int i2) {
        this.a = i2;
        if (i2 <= 0) {
            ya.f(jv1.d(i2, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i2 < 0) {
            ya.f(jv1.d(i2, "The number of acquired permits should be in 0.."));
            throw null;
        }
        yp2 yp2Var = new yp2(0L, null, 2);
        this.head$volatile = yp2Var;
        this.tail$volatile = yp2Var;
        this._availablePermits$volatile = i2;
        this.b = new rn(2, this);
    }

    public final boolean a(xf3 xf3Var) {
        Object x;
        Unsafe unsafe;
        vp2 vp2Var = this;
        e.getClass();
        Unsafe unsafe2 = rl2.a;
        long j = i;
        yp2 yp2Var = (yp2) unsafe2.getObjectVolatile(vp2Var, j);
        long andIncrement = f.getAndIncrement(vp2Var);
        tp2 tp2Var = tp2.h;
        long j2 = andIncrement / xp2.f;
        loop0: while (true) {
            x = aq1.x(yp2Var, j2, tp2Var);
            if (x == aq1.i) {
                break;
            }
            op2 x2 = wa2.x(x);
            while (true) {
                op2 op2Var = (op2) rl2.a.getObjectVolatile(vp2Var, j);
                if (op2Var.e >= x2.e) {
                    vp2Var = this;
                    break loop0;
                }
                if (!x2.k()) {
                    break;
                }
                do {
                    unsafe = rl2.a;
                    vp2Var = this;
                    if (unsafe.compareAndSwapObject(vp2Var, i, op2Var, x2)) {
                        if (op2Var.h()) {
                            op2Var.f();
                        }
                    }
                } while (unsafe.getObjectVolatile(vp2Var, j) == op2Var);
                if (x2.h()) {
                    x2.f();
                }
            }
            vp2Var = this;
        }
        yp2 yp2Var2 = (yp2) wa2.x(x);
        AtomicReferenceArray atomicReferenceArray = yp2Var2.g;
        int i2 = (int) (andIncrement % xp2.f);
        while (!atomicReferenceArray.compareAndSet(i2, null, xf3Var)) {
            if (atomicReferenceArray.get(i2) != null) {
                kc0 kc0Var = xp2.b;
                kc0 kc0Var2 = xp2.c;
                while (!atomicReferenceArray.compareAndSet(i2, kc0Var, kc0Var2)) {
                    if (atomicReferenceArray.get(i2) != kc0Var) {
                        return false;
                    }
                }
                ((qn) xf3Var).c(Unit.INSTANCE, vp2Var.b);
                return true;
            }
        }
        xf3Var.a(yp2Var2, i2);
        return true;
    }

    public final void b() {
        int i2;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i3 = this.a;
            if (andIncrement >= i3) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 <= i3) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, i3));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i3).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!c());
    }

    public final boolean c() {
        Object x;
        Unsafe unsafe;
        c.getClass();
        Unsafe unsafe2 = rl2.a;
        long j = h;
        yp2 yp2Var = (yp2) unsafe2.getObjectVolatile(this, j);
        long andIncrement = d.getAndIncrement(this);
        long j2 = andIncrement / xp2.f;
        up2 up2Var = up2.h;
        loop0: while (true) {
            x = aq1.x(yp2Var, j2, up2Var);
            if (x == aq1.i) {
                break;
            }
            op2 x2 = wa2.x(x);
            while (true) {
                op2 op2Var = (op2) rl2.a.getObjectVolatile(this, j);
                if (op2Var.e >= x2.e) {
                    break loop0;
                }
                if (!x2.k()) {
                    break;
                }
                do {
                    unsafe = rl2.a;
                    if (unsafe.compareAndSwapObject(this, h, op2Var, x2)) {
                        if (op2Var.h()) {
                            op2Var.f();
                        }
                    }
                } while (unsafe.getObjectVolatile(this, j) == op2Var);
                if (x2.h()) {
                    x2.f();
                }
            }
        }
        yp2 yp2Var2 = (yp2) wa2.x(x);
        AtomicReferenceArray atomicReferenceArray = yp2Var2.g;
        yp2Var2.a();
        boolean z = false;
        if (yp2Var2.e <= j2) {
            int i2 = (int) (andIncrement % xp2.f);
            Object andSet = atomicReferenceArray.getAndSet(i2, xp2.b);
            if (andSet == null) {
                int i3 = xp2.a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (atomicReferenceArray.get(i2) == xp2.c) {
                        return true;
                    }
                }
                kc0 kc0Var = xp2.b;
                kc0 kc0Var2 = xp2.d;
                while (true) {
                    if (atomicReferenceArray.compareAndSet(i2, kc0Var, kc0Var2)) {
                        z = true;
                        break;
                    }
                    if (atomicReferenceArray.get(i2) != kc0Var) {
                        break;
                    }
                }
                return !z;
            }
            if (andSet != xp2.e) {
                if (!(andSet instanceof qn)) {
                    ya.w("unexpected: ", andSet);
                    return false;
                }
                qn qnVar = (qn) andSet;
                kc0 d2 = qnVar.d(Unit.INSTANCE, this.b);
                if (d2 != null) {
                    qnVar.g(d2);
                    return true;
                }
            }
        }
        return false;
    }
}
