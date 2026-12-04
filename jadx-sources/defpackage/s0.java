package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s0 extends tx2 {
    public final AtomicReferenceFieldUpdater o;
    public final AtomicReferenceFieldUpdater p;
    public final AtomicReferenceFieldUpdater q;
    public final AtomicReferenceFieldUpdater r;
    public final AtomicReferenceFieldUpdater s;

    public s0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.o = atomicReferenceFieldUpdater;
        this.p = atomicReferenceFieldUpdater2;
        this.q = atomicReferenceFieldUpdater3;
        this.r = atomicReferenceFieldUpdater4;
        this.s = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.tx2
    public final void O(u0 u0Var, u0 u0Var2) {
        this.p.lazySet(u0Var, u0Var2);
    }

    @Override // defpackage.tx2
    public final void P(u0 u0Var, Thread thread) {
        this.o.lazySet(u0Var, thread);
    }

    @Override // defpackage.tx2
    public final boolean n(v0 v0Var, r0 r0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.r;
            if (atomicReferenceFieldUpdater.compareAndSet(v0Var, r0Var, r0.b)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(v0Var) == r0Var);
        return false;
    }

    @Override // defpackage.tx2
    public final boolean o(v0 v0Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.s;
            if (atomicReferenceFieldUpdater.compareAndSet(v0Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(v0Var) == obj);
        return false;
    }

    @Override // defpackage.tx2
    public final boolean p(v0 v0Var, u0 u0Var, u0 u0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.q;
            if (atomicReferenceFieldUpdater.compareAndSet(v0Var, u0Var, u0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(v0Var) == u0Var);
        return false;
    }
}
