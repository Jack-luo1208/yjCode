package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ql2 implements Lazy, Serializable {
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(ql2.class, Object.class, "i");
    public static final /* synthetic */ long k = rl2.a.objectFieldOffset(ql2.class.getDeclaredField("i"));
    public volatile jr0 h;
    public volatile Object i;

    @Override // kotlin.Lazy
    public final Object getValue() {
        ql2 ql2Var;
        Object obj = this.i;
        h10 h10Var = h10.t;
        if (obj != h10Var) {
            return obj;
        }
        jr0 jr0Var = this.h;
        if (jr0Var != null) {
            Object invoke = jr0Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe = rl2.a;
                long j2 = k;
                ql2Var = this;
                if (unsafe.compareAndSwapObject(ql2Var, j2, h10Var, invoke)) {
                    ql2Var.h = null;
                    return invoke;
                }
                if (unsafe.getObjectVolatile(ql2Var, j2) != h10Var) {
                    break;
                }
                this = ql2Var;
            }
        } else {
            ql2Var = this;
        }
        return ql2Var.i;
    }

    public final String toString() {
        return this.i != h10.t ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
