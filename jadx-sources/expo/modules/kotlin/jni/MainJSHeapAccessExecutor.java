package expo.modules.kotlin.jni;

import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.aj1;
import defpackage.nk;
import defpackage.us;
import defpackage.w82;
import defpackage.z7;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000b\fJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lexpo/modules/kotlin/jni/MainJSHeapAccessExecutor;", "Lexpo/modules/kotlin/jni/JSHeapAccessExecutor;", "Ljava/lang/Runnable;", "runnable", "onCancellation", "", "runOnQueue", "(Ljava/lang/Runnable;Ljava/lang/Runnable;)Z", "", "runOnQueueSync", "(Ljava/lang/Runnable;)V", "aj1", "bj1", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class MainJSHeapAccessExecutor implements JSHeapAccessExecutor {
    public final ReactApplicationContext a;
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final Object c = new Object();
    public final ConcurrentHashMap.KeySetView d = ConcurrentHashMap.newKeySet();

    public MainJSHeapAccessExecutor(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
    }

    public final aj1 a(Runnable runnable, Runnable runnable2) {
        boolean z;
        aj1 aj1Var = new aj1(this, runnable, runnable2);
        synchronized (this.c) {
            if (this.b.get()) {
                this.d.add(aj1Var);
                z = this.b.get();
            } else {
                z = false;
            }
        }
        if (!z) {
            runnable2.run();
            return null;
        }
        if (!this.b.get()) {
            aj1Var.a();
            return null;
        }
        if (this.a.runOnJSQueueThread(aj1Var)) {
            return aj1Var;
        }
        aj1Var.a();
        return null;
    }

    @Override // expo.modules.kotlin.jni.JSHeapAccessExecutor
    public final void invalidate() {
        List G0;
        synchronized (this.c) {
            this.b.set(false);
            ConcurrentHashMap.KeySetView keySetView = this.d;
            keySetView.getClass();
            G0 = us.G0(keySetView);
        }
        Iterator it = G0.iterator();
        Throwable th = null;
        while (it.hasNext()) {
            try {
                ((aj1) it.next()).a();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    @Override // expo.modules.kotlin.jni.JSHeapAccessExecutor
    public boolean runOnQueue(Runnable runnable, Runnable onCancellation) {
        runnable.getClass();
        onCancellation.getClass();
        return a(runnable, onCancellation) != null;
    }

    @Override // expo.modules.kotlin.jni.JSHeapAccessExecutor
    public void runOnQueueSync(Runnable runnable) {
        runnable.getClass();
        if (this.a.isOnJSQueueThread()) {
            runnable.run();
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        aj1 a = a(new nk(runnable, atomicReference, countDownLatch, 4), new z7(atomicReference, 7, countDownLatch));
        if (a == null) {
            w82.r("Cannot schedule synchronous JavaScript task.");
            return;
        }
        try {
            if (!countDownLatch.await(5000L, TimeUnit.MILLISECONDS)) {
                if (a.a()) {
                    throw new IllegalStateException("Timed out waiting to run synchronous JavaScript task. The JS thread may be blocked or shutting down.");
                }
                countDownLatch.await();
            }
            Throwable th = (Throwable) atomicReference.get();
            if (th != null) {
                throw th;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw e;
        }
    }
}
