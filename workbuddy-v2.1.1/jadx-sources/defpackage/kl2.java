package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kl2 implements pw, gy {
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(kl2.class, Object.class, "result");
    public static final /* synthetic */ long j = rl2.a.objectFieldOffset(kl2.class.getDeclaredField("result"));
    public final pw h;
    private volatile Object result;

    public kl2(pw pwVar) {
        fy fyVar = fy.i;
        this.h = pwVar;
        this.result = fyVar;
    }

    public final Object a() {
        fy fyVar = fy.h;
        Object obj = this.result;
        fy fyVar2 = fy.i;
        if (obj == fyVar2) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe = rl2.a;
                long j2 = j;
                kl2 kl2Var = this;
                if (unsafe.compareAndSwapObject(kl2Var, j2, fyVar2, fyVar)) {
                    return fyVar;
                }
                if (unsafe.getObjectVolatile(kl2Var, j2) != fyVar2) {
                    obj = kl2Var.result;
                    break;
                }
                this = kl2Var;
            }
        }
        if (obj == fy.j) {
            return fyVar;
        }
        if (obj instanceof cj2) {
            throw ((cj2) obj).h;
        }
        return obj;
    }

    @Override // defpackage.gy
    public final gy getCallerFrame() {
        pw pwVar = this.h;
        if (pwVar instanceof gy) {
            return (gy) pwVar;
        }
        return null;
    }

    @Override // defpackage.pw
    public final vx getContext() {
        return this.h.getContext();
    }

    @Override // defpackage.pw
    public final void resumeWith(Object obj) {
        kl2 kl2Var;
        Object obj2;
        Unsafe unsafe;
        long j2;
        while (true) {
            Object obj3 = this.result;
            fy fyVar = fy.i;
            if (obj3 == fyVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
                while (true) {
                    atomicReferenceFieldUpdater.getClass();
                    Unsafe unsafe2 = rl2.a;
                    long j3 = j;
                    kl2Var = this;
                    obj2 = obj;
                    if (unsafe2.compareAndSwapObject(kl2Var, j3, fyVar, obj2)) {
                        return;
                    }
                    if (unsafe2.getObjectVolatile(kl2Var, j3) != fyVar) {
                        break;
                    }
                    this = kl2Var;
                    obj = obj2;
                }
            } else {
                kl2Var = this;
                obj2 = obj;
                fy fyVar2 = fy.h;
                if (obj3 != fyVar2) {
                    w82.r("Already resumed");
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i;
                fy fyVar3 = fy.j;
                do {
                    atomicReferenceFieldUpdater2.getClass();
                    unsafe = rl2.a;
                    j2 = j;
                    if (unsafe.compareAndSwapObject(kl2Var, j2, fyVar2, fyVar3)) {
                        kl2Var.h.resumeWith(obj2);
                        return;
                    }
                } while (unsafe.getObjectVolatile(kl2Var, j2) == fyVar2);
            }
            this = kl2Var;
            obj = obj2;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.h;
    }
}
