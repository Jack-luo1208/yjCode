package defpackage;

import android.os.SystemClock;
import com.facebook.react.modules.core.JavaTimerManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c41 implements Runnable {
    public final long h;
    public volatile boolean i;
    public final /* synthetic */ JavaTimerManager j;

    public c41(JavaTimerManager javaTimerManager, long j) {
        this.j = javaTimerManager;
        this.h = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        if (this.i) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis() - (this.h / 1000000);
        long currentTimeMillis = System.currentTimeMillis() - uptimeMillis;
        if (16.666666f - uptimeMillis < 1.0f) {
            return;
        }
        JavaTimerManager javaTimerManager = this.j;
        synchronized (javaTimerManager.m) {
            z = javaTimerManager.v;
        }
        if (z) {
            this.j.i.callIdleCallbacks(currentTimeMillis);
        }
        this.j.s = null;
    }
}
