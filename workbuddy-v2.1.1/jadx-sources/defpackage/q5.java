package defpackage;

import com.facebook.common.time.RealtimeSinceBootClock;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q5 {
    public final ph a;
    public final RealtimeSinceBootClock b;
    public final y83 c;
    public long e;
    public final ph f;
    public boolean d = false;
    public final a5 g = new a5(1, this);

    public q5(ph phVar, ph phVar2, RealtimeSinceBootClock realtimeSinceBootClock, y83 y83Var) {
        this.a = phVar;
        this.f = phVar2;
        this.b = realtimeSinceBootClock;
        this.c = y83Var;
    }

    public final void a() {
        this.a.a();
    }

    public final int b() {
        return this.a.c.z();
    }

    public final int c(int i) {
        return ((d5) this.a.c.i).e[i];
    }

    public final int d() {
        return this.a.c.A();
    }

    public final synchronized void e() {
        if (!this.d) {
            this.d = true;
            this.c.schedule(this.g, 1000L, TimeUnit.MILLISECONDS);
        }
    }
}
