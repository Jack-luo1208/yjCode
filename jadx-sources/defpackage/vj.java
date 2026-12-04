package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vj {
    public volatile Object a;
    public final Object b;
    public volatile uj c = uj.h;
    public volatile String d = "";

    public vj(g13 g13Var) {
        this.a = g13Var;
        this.b = this.a;
    }

    public final synchronized Object a() {
        Object obj;
        obj = this.a;
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return obj;
    }

    public final synchronized Object b() {
        return this.a;
    }

    public final Object c(k82 k82Var) {
        boolean z;
        Object a;
        Object a2;
        synchronized (this) {
            uj ujVar = this.c;
            uj ujVar2 = uj.j;
            if (ujVar == ujVar2) {
                return a();
            }
            if (this.c == uj.k) {
                throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.d);
            }
            uj ujVar3 = this.c;
            uj ujVar4 = uj.i;
            boolean z2 = false;
            if (ujVar3 != ujVar4) {
                this.c = ujVar4;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                try {
                    this.a = k82Var.a();
                    synchronized (this) {
                        this.c = ujVar2;
                        notifyAll();
                        a = a();
                    }
                    return a;
                } catch (RuntimeException e) {
                    synchronized (this) {
                        this.c = uj.k;
                        this.d = String.valueOf(e.getMessage());
                        notifyAll();
                        w82.l("BridgelessAtomicRef: Failed to create object.", e);
                        return null;
                    }
                }
            }
            synchronized (this) {
                while (this.c == uj.i) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z2 = true;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                if (this.c == uj.k) {
                    throw new RuntimeException("BridgelessAtomicRef: Failed to create object. Reason: " + this.d);
                }
                a2 = a();
            }
            return a2;
        }
    }

    public final synchronized void d() {
        this.a = this.b;
        this.c = uj.h;
        this.d = "";
    }
}
