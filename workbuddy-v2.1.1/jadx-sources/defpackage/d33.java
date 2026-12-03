package defpackage;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d33 implements oz1 {
    public final ji2 a;
    public long b;
    public final ConcurrentLinkedQueue c;
    public final Executor d;

    public d33(Executor executor, ji2 ji2Var) {
        executor.getClass();
        this.d = executor;
        this.a = ji2Var;
        this.c = new ConcurrentLinkedQueue();
        this.b = 0L;
    }

    @Override // defpackage.oz1
    public final void b(lf lfVar, tf tfVar) {
        boolean z;
        tfVar.c.f(tfVar, "ThrottlingProducer");
        synchronized (this) {
            try {
                long j = this.b;
                if (j >= 5) {
                    this.c.add(Pair.create(lfVar, tfVar));
                    z = true;
                } else {
                    this.b = j + 1;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        tfVar.c.b(tfVar, "ThrottlingProducer", null);
        this.a.b(new c33(this, lfVar), tfVar);
    }
}
