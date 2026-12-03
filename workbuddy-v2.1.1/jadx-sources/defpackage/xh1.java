package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xh1 {
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(xh1.class, Object.class, "_next$volatile");
    public static final /* synthetic */ long h = rl2.a.objectFieldOffset(xh1.class.getDeclaredField("_next$volatile"));
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(xh1.class, "_state$volatile");
    public static final kc0 g = new kc0("REMOVE_FROZEN", 2);

    public xh1(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            w82.r("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        w82.r("Check failed.");
        throw null;
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = this.b;
            AtomicReferenceArray atomicReferenceArray = this.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                xh1 xh1Var = this;
                if (f.compareAndSet(xh1Var, j, ((-1152921503533105153L) & j) | (((i2 + 1) & 1073741823) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    xh1 xh1Var2 = xh1Var;
                    while ((atomicLongFieldUpdater.get(xh1Var2) & 1152921504606846976L) != 0) {
                        xh1Var2 = xh1Var2.d();
                        AtomicReferenceArray atomicReferenceArray2 = xh1Var2.d;
                        int i4 = xh1Var2.c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof wh1) && ((wh1) obj2).a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            xh1Var2 = null;
                        }
                        if (xh1Var2 == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                this = xh1Var;
            } else {
                int i5 = this.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final xh1 b(long j) {
        xh1 xh1Var;
        while (true) {
            e.getClass();
            Unsafe unsafe = rl2.a;
            long j2 = h;
            xh1 xh1Var2 = (xh1) unsafe.getObjectVolatile(this, j2);
            if (xh1Var2 != null) {
                return xh1Var2;
            }
            xh1 xh1Var3 = new xh1(this.a * 2, this.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object obj = this.d.get(i4);
                if (obj == null) {
                    obj = new wh1(i);
                }
                xh1Var3.d.set(xh1Var3.c & i, obj);
                i++;
            }
            f.set(xh1Var3, (-1152921504606846977L) & j);
            while (true) {
                Unsafe unsafe2 = rl2.a;
                xh1Var = this;
                if (!unsafe2.compareAndSwapObject(xh1Var, h, (Object) null, xh1Var3) && unsafe2.getObjectVolatile(xh1Var, j2) == null) {
                    this = xh1Var;
                }
            }
            this = xh1Var;
        }
    }

    public final boolean c() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
            xh1 xh1Var = this;
            if (atomicLongFieldUpdater.compareAndSet(xh1Var, j, 2305843009213693952L | j)) {
                return true;
            }
            this = xh1Var;
        }
    }

    public final xh1 d() {
        long j;
        xh1 xh1Var;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                xh1Var = this;
                break;
            }
            long j2 = 1152921504606846976L | j;
            xh1Var = this;
            if (atomicLongFieldUpdater.compareAndSet(xh1Var, j, j2)) {
                j = j2;
                break;
            }
            this = xh1Var;
        }
        return xh1Var.b(j);
    }

    public final Object e() {
        xh1 xh1Var = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(xh1Var);
            if ((j & 1152921504606846976L) != 0) {
                return g;
            }
            int i = (int) (j & 1073741823);
            int i2 = xh1Var.c;
            int i3 = i & i2;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i2) == i3) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = xh1Var.d;
            Object obj = atomicReferenceArray.get(i3);
            boolean z = xh1Var.b;
            if (obj == null) {
                if (z) {
                    break;
                }
            } else {
                if (obj instanceof wh1) {
                    break;
                }
                long j2 = (i + 1) & 1073741823;
                if (f.compareAndSet(xh1Var, j, (j & (-1073741824)) | j2)) {
                    atomicReferenceArray.set(i3, null);
                    return obj;
                }
                xh1Var = this;
                if (z) {
                    while (true) {
                        long j3 = atomicLongFieldUpdater.get(xh1Var);
                        int i4 = (int) (j3 & 1073741823);
                        if ((j3 & 1152921504606846976L) != 0) {
                            xh1Var = xh1Var.d();
                        } else {
                            xh1 xh1Var2 = xh1Var;
                            if (f.compareAndSet(xh1Var2, j3, (j3 & (-1073741824)) | j2)) {
                                xh1Var2.d.set(i4 & xh1Var2.c, null);
                                xh1Var = null;
                            } else {
                                xh1Var = xh1Var2;
                            }
                        }
                        if (xh1Var == null) {
                            return obj;
                        }
                    }
                }
            }
        }
        return null;
    }
}
