package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a20 extends jf0 implements Executor {
    public static final a20 h = new a20();
    public static final xx i;

    static {
        o93 o93Var = o93.h;
        int i2 = wz2.a;
        if (64 >= i2) {
            i2 = 64;
        }
        i = xx.limitedParallelism$default(o93Var, fr0.J(i2, 12, "kotlinx.coroutines.io.parallelism"), null, 2, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // defpackage.xx
    public final void dispatch(vx vxVar, Runnable runnable) {
        i.dispatch(vxVar, runnable);
    }

    @Override // defpackage.xx
    public final void dispatchYield(vx vxVar, Runnable runnable) {
        i.dispatchYield(vxVar, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch(xc0.h, runnable);
    }

    @Override // defpackage.xx
    public final xx limitedParallelism(int i2, String str) {
        return o93.h.limitedParallelism(i2, str);
    }

    @Override // defpackage.xx
    public final String toString() {
        return "Dispatchers.IO";
    }
}
