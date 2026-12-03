package defpackage;

import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j80 {
    public int a;
    public int b;
    public Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public j80() {
        this.a = 64;
        this.b = 5;
        this.d = new ArrayDeque();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
    }

    public j80(FrameLayout frameLayout, q qVar) {
        this.c = frameLayout;
        this.d = qVar;
        BottomSheetBehavior D = BottomSheetBehavior.D(frameLayout);
        this.e = D;
        this.a = 1;
        this.b = -1;
        this.f = new cj(3, this);
        D.N(true);
    }

    public static int e(int i, int i2) {
        if (i == -1) {
            i = i2 - 1;
        }
        int l = a21.l(i, 0, i2 - 1);
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3 || l == 0) {
                    return 4;
                }
                if (l == 1) {
                    return 6;
                }
            } else if (l == 0) {
                return 4;
            }
        }
        return 3;
    }

    public synchronized ExecutorService a() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (((ThreadPoolExecutor) this.c) == null) {
                this.c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ja3(ka3.g + " Dispatcher", false));
            }
            threadPoolExecutor = (ThreadPoolExecutor) this.c;
            threadPoolExecutor.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return threadPoolExecutor;
    }

    public void b(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        d();
    }

    public void c(sd2 sd2Var) {
        sd2Var.h.decrementAndGet();
        b((ArrayDeque) this.e, sd2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d() {
        /*
            r8 = this;
            byte[] r0 = defpackage.ka3.a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            monitor-enter(r8)
            java.lang.Object r1 = r8.d     // Catch: java.lang.Throwable -> L4a
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch: java.lang.Throwable -> L4a
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L4a
            r1.getClass()     // Catch: java.lang.Throwable -> L4a
        L13:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L4c
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L4a
            sd2 r2 = (defpackage.sd2) r2     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r3 = r8.e     // Catch: java.lang.Throwable -> L4a
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3     // Catch: java.lang.Throwable -> L4a
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L4a
            int r4 = r8.a     // Catch: java.lang.Throwable -> L4a
            if (r3 < r4) goto L2c
            goto L4c
        L2c:
            java.util.concurrent.atomic.AtomicInteger r3 = r2.h     // Catch: java.lang.Throwable -> L4a
            int r3 = r3.get()     // Catch: java.lang.Throwable -> L4a
            int r4 = r8.b     // Catch: java.lang.Throwable -> L4a
            if (r3 < r4) goto L37
            goto L13
        L37:
            r1.remove()     // Catch: java.lang.Throwable -> L4a
            java.util.concurrent.atomic.AtomicInteger r3 = r2.h     // Catch: java.lang.Throwable -> L4a
            r3.incrementAndGet()     // Catch: java.lang.Throwable -> L4a
            r0.add(r2)     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r3 = r8.e     // Catch: java.lang.Throwable -> L4a
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3     // Catch: java.lang.Throwable -> L4a
            r3.add(r2)     // Catch: java.lang.Throwable -> L4a
            goto L13
        L4a:
            r0 = move-exception
            goto La9
        L4c:
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r1 = r8.e     // Catch: java.lang.Throwable -> La6
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch: java.lang.Throwable -> La6
            r1.size()     // Catch: java.lang.Throwable -> La6
            java.lang.Object r1 = r8.f     // Catch: java.lang.Throwable -> La6
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch: java.lang.Throwable -> La6
            r1.size()     // Catch: java.lang.Throwable -> La6
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r8)
            int r1 = r0.size()
            r2 = 0
        L62:
            if (r2 >= r1) goto La5
            java.lang.Object r3 = r0.get(r2)
            sd2 r3 = (defpackage.sd2) r3
            java.util.concurrent.ExecutorService r4 = r8.a()
            r3.getClass()
            vd2 r5 = r3.j
            vt1 r6 = r5.v
            j80 r6 = r6.h
            byte[] r6 = defpackage.ka3.a
            java.util.concurrent.ThreadPoolExecutor r4 = (java.util.concurrent.ThreadPoolExecutor) r4     // Catch: java.util.concurrent.RejectedExecutionException -> L7f java.lang.Throwable -> L9c
            r4.execute(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> L7f java.lang.Throwable -> L9c
            goto L99
        L7f:
            r4 = move-exception
            java.io.InterruptedIOException r6 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L9c
            java.lang.String r7 = "executor rejected"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L9c
            r6.initCause(r4)     // Catch: java.lang.Throwable -> L9c
            r5.j(r6)     // Catch: java.lang.Throwable -> L9c
            rm r4 = r3.i     // Catch: java.lang.Throwable -> L9c
            r4.onFailure(r5, r6)     // Catch: java.lang.Throwable -> L9c
            vt1 r4 = r5.v
            j80 r4 = r4.h
            r4.c(r3)
        L99:
            int r2 = r2 + 1
            goto L62
        L9c:
            r8 = move-exception
            vt1 r0 = r5.v
            j80 r0 = r0.h
            r0.c(r3)
            throw r8
        La5:
            return
        La6:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> La6
            throw r0     // Catch: java.lang.Throwable -> L4a
        La9:
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j80.d():void");
    }
}
