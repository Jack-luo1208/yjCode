package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class uh1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(uh1.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater i;
    public static final /* synthetic */ AtomicReferenceFieldUpdater j;
    public static final /* synthetic */ long k;
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = rl2.a;
        k = unsafe.objectFieldOffset(uh1.class.getDeclaredField("_next$volatile"));
        i = AtomicReferenceFieldUpdater.newUpdater(uh1.class, Object.class, "_prev$volatile");
        l = unsafe.objectFieldOffset(uh1.class.getDeclaredField("_prev$volatile"));
        j = AtomicReferenceFieldUpdater.newUpdater(uh1.class, Object.class, "_removedRef$volatile");
        m = unsafe.objectFieldOffset(uh1.class.getDeclaredField("_removedRef$volatile"));
    }

    public static uh1 i(uh1 uh1Var) {
        while (uh1Var.n()) {
            i.getClass();
            uh1Var = (uh1) rl2.a.getObjectVolatile(uh1Var, l);
        }
        return uh1Var;
    }

    public final boolean e(uh1 uh1Var, int i2) {
        uh1 m2;
        do {
            m2 = m();
            if (m2 instanceof ig1) {
                return (((ig1) m2).n & i2) == 0 && m2.e(uh1Var, i2);
            }
        } while (!m2.f(uh1Var, this));
        return true;
    }

    public final boolean f(uh1 uh1Var, uh1 uh1Var2) {
        i.getClass();
        Unsafe unsafe = rl2.a;
        unsafe.putObjectVolatile(uh1Var, l, this);
        h.getClass();
        long j2 = k;
        unsafe.putObjectVolatile(uh1Var, j2, uh1Var2);
        while (true) {
            Unsafe unsafe2 = rl2.a;
            uh1 uh1Var3 = this;
            uh1 uh1Var4 = uh1Var;
            uh1 uh1Var5 = uh1Var2;
            if (unsafe2.compareAndSwapObject(uh1Var3, k, uh1Var5, uh1Var4)) {
                uh1Var4.j(uh1Var5);
                return true;
            }
            if (unsafe2.getObjectVolatile(uh1Var3, j2) != uh1Var5) {
                return false;
            }
            this = uh1Var3;
            uh1Var2 = uh1Var5;
            uh1Var = uh1Var4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        r9 = r4;
        r10 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(defpackage.os1 r10) {
        /*
            r9 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.uh1.i
            r0.getClass()
            sun.misc.Unsafe r0 = defpackage.rl2.a
            long r1 = defpackage.uh1.l
            r0.putObjectVolatile(r10, r1, r9)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = defpackage.uh1.h
            r1.getClass()
            long r1 = defpackage.uh1.k
            r0.putObjectVolatile(r10, r1, r9)
        L16:
            java.lang.Object r0 = r9.k()
            if (r0 == r9) goto L1d
            return
        L1d:
            sun.misc.Unsafe r3 = defpackage.rl2.a
            long r5 = defpackage.uh1.k
            r7 = r9
            r4 = r9
            r8 = r10
            boolean r9 = r3.compareAndSwapObject(r4, r5, r7, r8)
            if (r9 == 0) goto L2e
            r8.j(r4)
            return
        L2e:
            java.lang.Object r9 = r3.getObjectVolatile(r4, r1)
            if (r9 == r4) goto L37
            r9 = r4
            r10 = r8
            goto L16
        L37:
            r9 = r4
            r10 = r8
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh1.g(os1):void");
    }

    public final uh1 h() {
        uh1 uh1Var;
        uh1 uh1Var2;
        Unsafe unsafe;
        loop0: while (true) {
            i.getClass();
            Unsafe unsafe2 = rl2.a;
            long j2 = l;
            uh1 uh1Var3 = (uh1) unsafe2.getObjectVolatile(this, j2);
            uh1 uh1Var4 = null;
            uh1Var = uh1Var3;
            while (true) {
                h.getClass();
                if (uh1Var == null) {
                    ya.a();
                    return null;
                }
                Unsafe unsafe3 = rl2.a;
                long j3 = k;
                Object objectVolatile = unsafe3.getObjectVolatile(uh1Var, j3);
                if (objectVolatile != this) {
                    uh1 uh1Var5 = uh1Var3;
                    uh1Var2 = this;
                    if (uh1Var2.n()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof nh2)) {
                        objectVolatile.getClass();
                        uh1Var4 = uh1Var;
                        uh1Var = (uh1) objectVolatile;
                    } else if (uh1Var4 != null) {
                        uh1 uh1Var6 = ((nh2) objectVolatile).a;
                        do {
                            uh1 uh1Var7 = uh1Var;
                            unsafe = rl2.a;
                            boolean compareAndSwapObject = unsafe.compareAndSwapObject(uh1Var4, k, uh1Var7, uh1Var6);
                            uh1Var = uh1Var7;
                            if (compareAndSwapObject) {
                                this = uh1Var2;
                                uh1Var = uh1Var4;
                                uh1Var3 = uh1Var5;
                                uh1Var4 = null;
                            }
                        } while (unsafe.getObjectVolatile(uh1Var4, j3) == uh1Var);
                    } else {
                        if (uh1Var == null) {
                            ya.a();
                            return null;
                        }
                        uh1Var = (uh1) unsafe3.getObjectVolatile(uh1Var, j2);
                    }
                    this = uh1Var2;
                    uh1Var3 = uh1Var5;
                } else {
                    if (uh1Var3 == uh1Var) {
                        break;
                    }
                    while (true) {
                        Unsafe unsafe4 = rl2.a;
                        uh1 uh1Var8 = this;
                        boolean compareAndSwapObject2 = unsafe4.compareAndSwapObject(uh1Var8, l, uh1Var3, uh1Var);
                        uh1 uh1Var9 = uh1Var3;
                        uh1Var2 = uh1Var8;
                        if (compareAndSwapObject2) {
                            break loop0;
                        }
                        if (unsafe4.getObjectVolatile(uh1Var2, j2) != uh1Var9) {
                            break;
                        }
                        this = uh1Var2;
                        uh1Var3 = uh1Var9;
                    }
                }
            }
            this = uh1Var2;
        }
        return uh1Var;
    }

    public final void j(uh1 uh1Var) {
        uh1 uh1Var2;
        while (true) {
            i.getClass();
            if (uh1Var == null) {
                ya.a();
                return;
            }
            Unsafe unsafe = rl2.a;
            long j2 = l;
            uh1 uh1Var3 = (uh1) unsafe.getObjectVolatile(uh1Var, j2);
            if (this.k() != uh1Var) {
                return;
            }
            while (uh1Var != null) {
                Unsafe unsafe2 = rl2.a;
                uh1Var2 = this;
                uh1 uh1Var4 = uh1Var;
                if (unsafe2.compareAndSwapObject(uh1Var4, l, uh1Var3, uh1Var2)) {
                    if (uh1Var2.n()) {
                        uh1Var4.h();
                        return;
                    }
                    return;
                } else {
                    if (uh1Var4 == null) {
                        ya.a();
                        return;
                    }
                    uh1Var = uh1Var4;
                    if (unsafe2.getObjectVolatile(uh1Var4, j2) != uh1Var3) {
                        break;
                    } else {
                        this = uh1Var2;
                    }
                }
            }
            ya.a();
            return;
            this = uh1Var2;
        }
    }

    public final Object k() {
        h.getClass();
        return rl2.a.getObjectVolatile(this, k);
    }

    public final uh1 l() {
        Object k2 = k();
        nh2 nh2Var = k2 instanceof nh2 ? (nh2) k2 : null;
        if (nh2Var != null) {
            return nh2Var.a;
        }
        k2.getClass();
        return (uh1) k2;
    }

    public final uh1 m() {
        uh1 h2 = h();
        if (h2 != null) {
            return h2;
        }
        i.getClass();
        return i((uh1) rl2.a.getObjectVolatile(this, l));
    }

    public boolean n() {
        return k() instanceof nh2;
    }

    public final uh1 o() {
        uh1 uh1Var;
        while (true) {
            Object k2 = this.k();
            if (k2 instanceof nh2) {
                return ((nh2) k2).a;
            }
            if (k2 == this) {
                return (uh1) k2;
            }
            k2.getClass();
            uh1 uh1Var2 = (uh1) k2;
            nh2 p = uh1Var2.p();
            while (true) {
                h.getClass();
                Unsafe unsafe = rl2.a;
                long j2 = k;
                uh1Var = this;
                if (unsafe.compareAndSwapObject(uh1Var, j2, k2, p)) {
                    uh1Var2.h();
                    return null;
                }
                if (unsafe.getObjectVolatile(uh1Var, j2) != k2) {
                    break;
                }
                this = uh1Var;
            }
            this = uh1Var;
        }
    }

    public final nh2 p() {
        j.getClass();
        Unsafe unsafe = rl2.a;
        long j2 = m;
        nh2 nh2Var = (nh2) unsafe.getObjectVolatile(this, j2);
        if (nh2Var != null) {
            return nh2Var;
        }
        nh2 nh2Var2 = new nh2(this);
        unsafe.putObjectVolatile(this, j2, nh2Var2);
        return nh2Var2;
    }

    public String toString() {
        return new th1(this, f00.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + f00.I(this);
    }
}
