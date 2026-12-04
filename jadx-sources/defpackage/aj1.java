package defpackage;

import expo.modules.kotlin.jni.MainJSHeapAccessExecutor;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class aj1 implements Runnable {
    public final Runnable h;
    public final Runnable i;
    public final AtomicReference j = new AtomicReference(bj1.h);
    public final /* synthetic */ MainJSHeapAccessExecutor k;

    public aj1(MainJSHeapAccessExecutor mainJSHeapAccessExecutor, Runnable runnable, Runnable runnable2) {
        this.k = mainJSHeapAccessExecutor;
        this.h = runnable;
        this.i = runnable2;
    }

    public final boolean a() {
        AtomicReference atomicReference;
        bj1 bj1Var;
        do {
            atomicReference = this.j;
            bj1Var = bj1.h;
            if (atomicReference.compareAndSet(bj1Var, bj1.j)) {
                this.k.d.remove(this);
                this.i.run();
                return true;
            }
        } while (atomicReference.get() == bj1Var);
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        bj1 bj1Var;
        bj1 bj1Var2 = bj1.k;
        ConcurrentHashMap.KeySetView keySetView = this.k.d;
        do {
            atomicReference = this.j;
            bj1Var = bj1.h;
            if (atomicReference.compareAndSet(bj1Var, bj1.i)) {
                try {
                    this.h.run();
                    return;
                } finally {
                    atomicReference.set(bj1Var2);
                    keySetView.remove(this);
                }
            }
        } while (atomicReference.get() == bj1Var);
    }
}
