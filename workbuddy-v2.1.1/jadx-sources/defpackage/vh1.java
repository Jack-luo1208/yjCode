package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class vh1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(vh1.class, Object.class, "_cur$volatile");
    public static final /* synthetic */ long b = rl2.a.objectFieldOffset(vh1.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new xh1(8, false);

    public final boolean a(Runnable runnable) {
        vh1 vh1Var;
        while (true) {
            a.getClass();
            Unsafe unsafe = rl2.a;
            long j = b;
            xh1 xh1Var = (xh1) unsafe.getObjectVolatile(this, j);
            int a2 = xh1Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                xh1 d = xh1Var.d();
                while (true) {
                    Unsafe unsafe2 = rl2.a;
                    vh1Var = this;
                    if (!unsafe2.compareAndSwapObject(vh1Var, b, xh1Var, d) && unsafe2.getObjectVolatile(vh1Var, j) == xh1Var) {
                        this = vh1Var;
                    }
                }
            } else {
                if (a2 == 2) {
                    return false;
                }
                vh1Var = this;
            }
            this = vh1Var;
        }
    }

    public final void b() {
        vh1 vh1Var;
        while (true) {
            a.getClass();
            Unsafe unsafe = rl2.a;
            long j = b;
            xh1 xh1Var = (xh1) unsafe.getObjectVolatile(this, j);
            if (xh1Var.c()) {
                return;
            }
            xh1 d = xh1Var.d();
            while (true) {
                Unsafe unsafe2 = rl2.a;
                vh1Var = this;
                if (!unsafe2.compareAndSwapObject(vh1Var, b, xh1Var, d) && unsafe2.getObjectVolatile(vh1Var, j) == xh1Var) {
                    this = vh1Var;
                }
            }
            this = vh1Var;
        }
    }

    public final int c() {
        a.getClass();
        xh1 xh1Var = (xh1) rl2.a.getObjectVolatile(this, b);
        xh1Var.getClass();
        long j = xh1.f.get(xh1Var);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final Object d() {
        vh1 vh1Var;
        while (true) {
            a.getClass();
            Unsafe unsafe = rl2.a;
            long j = b;
            xh1 xh1Var = (xh1) unsafe.getObjectVolatile(this, j);
            Object e = xh1Var.e();
            if (e != xh1.g) {
                return e;
            }
            xh1 d = xh1Var.d();
            while (true) {
                Unsafe unsafe2 = rl2.a;
                vh1Var = this;
                if (!unsafe2.compareAndSwapObject(vh1Var, b, xh1Var, d) && unsafe2.getObjectVolatile(vh1Var, j) == xh1Var) {
                    this = vh1Var;
                }
            }
            this = vh1Var;
        }
    }
}
