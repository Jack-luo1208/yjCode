package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hd extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        kd l;
        while (true) {
            try {
                f4 f4Var = kd.h;
                reentrantLock = kd.j;
                reentrantLock.lock();
                try {
                    l = jj1.l();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
                continue;
            }
            if (l == kd.i) {
                kd.i = null;
                reentrantLock.unlock();
                return;
            } else {
                reentrantLock.unlock();
                if (l != null) {
                    l.k();
                }
            }
        }
    }
}
