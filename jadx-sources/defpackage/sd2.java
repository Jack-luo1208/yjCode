package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sd2 implements Runnable {
    public volatile AtomicInteger h;
    public final rm i;
    public final /* synthetic */ vd2 j;

    public sd2(vd2 vd2Var, rm rmVar) {
        rmVar.getClass();
        this.j = vd2Var;
        this.i = rmVar;
        this.h = new AtomicInteger(0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        vt1 vt1Var;
        String concat = "OkHttp ".concat(((sw0) this.j.w.j).f());
        Thread currentThread = Thread.currentThread();
        currentThread.getClass();
        String name = currentThread.getName();
        currentThread.setName(concat);
        try {
            this.j.i.i();
            boolean z = false;
            try {
                try {
                    try {
                        this.i.onResponse(this.j, this.j.h());
                        vt1Var = this.j.v;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            ox1 ox1Var = ox1.a;
                            ox1 ox1Var2 = ox1.a;
                            String concat2 = "Callback failure for ".concat(vd2.a(this.j));
                            ox1Var2.getClass();
                            ox1.i(concat2, 4, e);
                        } else {
                            this.i.onFailure(this.j, e);
                        }
                        vt1Var = this.j.v;
                        vt1Var.h.c(this);
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        this.j.d();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            f73.b(iOException, th);
                            this.i.onFailure(this.j, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.j.v.h.c(this);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            vt1Var.h.c(this);
        } finally {
            currentThread.setName(name);
        }
    }
}
