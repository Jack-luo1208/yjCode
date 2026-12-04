package defpackage;

import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m20 extends AbstractExecutorService implements gq2, AutoCloseable {
    public static final /* synthetic */ int o = 0;
    public final String h;
    public final Executor i;
    public volatile int j;
    public final LinkedBlockingQueue k;
    public final a5 l;
    public final AtomicInteger m;
    public final AtomicInteger n;

    public m20(Executor executor) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.h = "SerialExecutor";
        this.i = executor;
        this.j = 1;
        this.k = linkedBlockingQueue;
        this.l = new a5(6, this);
        this.m = new AtomicInteger(0);
        this.n = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    public final void b(Runnable runnable) {
        if (runnable == null) {
            ya.v("runnable parameter is null");
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue = this.k;
        boolean offer = linkedBlockingQueue.offer(runnable);
        String str = this.h;
        if (!offer) {
            throw new RejectedExecutionException(str + " queue is full, size=" + linkedBlockingQueue.size());
        }
        int size = linkedBlockingQueue.size();
        AtomicInteger atomicInteger = this.n;
        int i = atomicInteger.get();
        if (size > i && atomicInteger.compareAndSet(i, size)) {
            wg0.l(m20.class, "%s: max pending work in queue = %d", str, Integer.valueOf(size));
        }
        j();
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        if (this == ForkJoinPool.commonPool()) {
            return;
        }
        shutdown();
        throw null;
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        b(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return false;
    }

    public final void j() {
        int i = this.m.get();
        while (i < this.j) {
            int i2 = i + 1;
            boolean compareAndSet = this.m.compareAndSet(i, i2);
            String str = this.h;
            if (compareAndSet) {
                wg0.m(m20.class, "%s: starting worker %d of %d", str, Integer.valueOf(i2), Integer.valueOf(this.j));
                this.i.execute(this.l);
                return;
            } else {
                wg0.n("%s: race in startWorkerIfNeeded; retrying", str, m20.class);
                i = this.m.get();
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        throw new UnsupportedOperationException();
    }
}
