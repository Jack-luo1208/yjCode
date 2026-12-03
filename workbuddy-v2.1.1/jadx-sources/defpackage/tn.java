package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tn {
    public boolean a;
    public dd b;
    public boolean c;

    public final void a() {
        synchronized (this) {
            try {
                if (this.a) {
                    return;
                }
                this.a = true;
                this.c = true;
                dd ddVar = this.b;
                if (ddVar != null) {
                    try {
                        Runnable runnable = (Runnable) ddVar.i;
                        l53 l53Var = (l53) ddVar.j;
                        Runnable runnable2 = (Runnable) ddVar.k;
                        if (runnable == null) {
                            l53Var.d();
                            runnable2.run();
                        } else {
                            runnable.run();
                        }
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.c = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                synchronized (this) {
                    this.c = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }
}
