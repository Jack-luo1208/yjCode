package defpackage;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a51 {
    public final Executor a;
    public final z41 b;
    public final y41 c = new y41(this, 0);
    public final y41 d = new y41(this, 1);
    public ed0 e = null;
    public int f = 0;
    public int g = 1;
    public long h = 0;
    public long i = 0;

    public a51(Executor executor, z41 z41Var) {
        this.a = executor;
        this.b = z41Var;
    }

    public static boolean d(ed0 ed0Var, int i) {
        if (!((i & 1) == 1)) {
            if (!((i & 4) == 4) && !ed0.K(ed0Var)) {
                return false;
            }
        }
        return true;
    }

    public final void a(long j) {
        y41 y41Var = this.d;
        if (j <= 0) {
            y41Var.run();
            return;
        }
        if (m83.e == null) {
            m83.e = Executors.newSingleThreadScheduledExecutor();
        }
        m83.e.schedule(y41Var, j, TimeUnit.MILLISECONDS);
    }

    public final void b() {
        boolean z;
        long j;
        long uptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                z = true;
                if (this.g == 4) {
                    j = Math.max(this.i + 100, uptimeMillis);
                    this.h = uptimeMillis;
                    this.g = 2;
                } else {
                    this.g = 1;
                    j = 0;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            a(j - uptimeMillis);
        }
    }

    public final void c() {
        boolean z;
        long j;
        long uptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (d(this.e, this.f)) {
                    int x = st2.x(this.g);
                    if (x != 0) {
                        if (x == 2) {
                            this.g = 4;
                        }
                        j = 0;
                        z = false;
                    } else {
                        long max = Math.max(this.i + 100, uptimeMillis);
                        this.h = uptimeMillis;
                        this.g = 2;
                        z = true;
                        j = max;
                    }
                    if (z) {
                        a(j - uptimeMillis);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e(ed0 ed0Var, int i) {
        ed0 ed0Var2;
        if (!d(ed0Var, i)) {
            return false;
        }
        synchronized (this) {
            ed0Var2 = this.e;
            this.e = ed0.b(ed0Var);
            this.f = i;
        }
        ed0.j(ed0Var2);
        return true;
    }
}
