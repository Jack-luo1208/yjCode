package defpackage;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fi extends r {
    public final Thread m;
    public final ve0 n;

    public fi(vx vxVar, Thread thread, ve0 ve0Var) {
        super(vxVar, true);
        this.m = thread;
        this.n = ve0Var;
    }

    @Override // defpackage.e51
    public final void e(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.m;
        if (a21.h(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
