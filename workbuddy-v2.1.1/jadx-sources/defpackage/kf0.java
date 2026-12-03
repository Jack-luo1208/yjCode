package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kf0 extends jf0 implements o30 {
    public final ExecutorService h;

    public kf0(ExecutorService executorService) {
        Method method;
        this.h = executorService;
        Method method2 = nu.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executorService instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executorService : null;
            if (scheduledThreadPoolExecutor != null && (method = nu.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ExecutorService executorService = this.h;
        if (executorService == null) {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // defpackage.xx
    public final void dispatch(vx vxVar, Runnable runnable) {
        try {
            this.h.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            u41 u41Var = (u41) vxVar.get(is1.q);
            if (u41Var != null) {
                u41Var.r(cancellationException);
            }
            l20 l20Var = k80.a;
            a20.h.dispatch(vxVar, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof kf0) && ((kf0) obj).h == this.h;
    }

    public final int hashCode() {
        return System.identityHashCode(this.h);
    }

    @Override // defpackage.o30
    public final void j(long j, sn snVar) {
        ExecutorService executorService = this.h;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executorService instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorService : null;
        if (scheduledExecutorService != null) {
            u uVar = new u(this, snVar, 9, false);
            vx vxVar = snVar.l;
            try {
                scheduledFuture = scheduledExecutorService.schedule(uVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                u41 u41Var = (u41) vxVar.get(is1.q);
                if (u41Var != null) {
                    u41Var.r(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            snVar.x(new nn(0, scheduledFuture));
        } else {
            r10.q.j(j, snVar);
        }
    }

    @Override // defpackage.xx
    public final String toString() {
        return this.h.toString();
    }
}
