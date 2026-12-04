package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fp1 extends vp2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(fp1.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long k = rl2.a.objectFieldOffset(fp1.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public fp1() {
        super(1);
        this.owner$volatile = f73.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0032, code lost:
    
        r0.c(kotlin.Unit.INSTANCE, r3.b);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.ez2 r4) {
        /*
            r3 = this;
            int r0 = r3.e()
            if (r0 == 0) goto L56
            r1 = 1
            if (r0 == r1) goto L19
            r3 = 2
            r4 = 0
            if (r0 == r3) goto L13
            java.lang.String r3 = "unexpected"
            defpackage.w82.r(r3)
            return r4
        L13:
            java.lang.String r3 = "This mutex is already locked by the specified owner: null"
            defpackage.w82.d(r3)
            return r4
        L19:
            pw r4 = defpackage.a21.G(r4)
            sn r4 = defpackage.aq1.C(r4)
            ep1 r0 = new ep1     // Catch: java.lang.Throwable -> L51
            r0.<init>(r3, r4)     // Catch: java.lang.Throwable -> L51
        L26:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = defpackage.vp2.g     // Catch: java.lang.Throwable -> L51
            int r1 = r1.getAndDecrement(r3)     // Catch: java.lang.Throwable -> L51
            int r2 = r3.a     // Catch: java.lang.Throwable -> L51
            if (r1 > r2) goto L26
            if (r1 <= 0) goto L3a
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L51
            rn r3 = r3.b     // Catch: java.lang.Throwable -> L51
            r0.c(r1, r3)     // Catch: java.lang.Throwable -> L51
            goto L40
        L3a:
            boolean r1 = r3.a(r0)     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L26
        L40:
            java.lang.Object r3 = r4.s()
            fy r4 = defpackage.fy.h
            if (r3 != r4) goto L49
            goto L4b
        L49:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
        L4b:
            if (r3 != r4) goto L4e
            return r3
        L4e:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L51:
            r3 = move-exception
            r4.B()
            throw r3
        L56:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp1.d(ez2):java.lang.Object");
    }

    public final int e() {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = vp2.g;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = this.a;
            if (i2 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i > i3) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i3));
            } else {
                if (i2 <= 0) {
                    return 1;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    j.getClass();
                    rl2.a.putObjectVolatile(this, k, (Object) null);
                    return 0;
                }
            }
        }
    }

    public final void f(Object obj) {
        while (Math.max(vp2.g.get(this), 0) == 0) {
            j.getClass();
            Unsafe unsafe = rl2.a;
            long j2 = k;
            Object objectVolatile = unsafe.getObjectVolatile(this, j2);
            kc0 kc0Var = f73.b;
            if (objectVolatile != kc0Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = rl2.a;
                    fp1 fp1Var = this;
                    if (unsafe2.compareAndSwapObject(fp1Var, k, objectVolatile, kc0Var)) {
                        fp1Var.b();
                        return;
                    } else {
                        if (unsafe2.getObjectVolatile(fp1Var, j2) != objectVolatile) {
                            this = fp1Var;
                            break;
                        }
                        this = fp1Var;
                    }
                }
            }
        }
        w82.r("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(f00.I(this));
        sb.append("[isLocked=");
        sb.append(Math.max(vp2.g.get(this), 0) == 0);
        sb.append(",owner=");
        j.getClass();
        sb.append(rl2.a.getObjectVolatile(this, k));
        sb.append(']');
        return sb.toString();
    }
}
