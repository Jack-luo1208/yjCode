package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gs extends i10 {
    public k5 k;
    public boolean l;

    @Override // defpackage.kf, defpackage.hs
    public final boolean F() {
        return this.l;
    }

    @Override // defpackage.hs, defpackage.iy0
    public final synchronized int a() {
        k5 k5Var;
        k5Var = this.k;
        return k5Var == null ? 0 : k5Var.a.h();
    }

    @Override // defpackage.hs, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            try {
                k5 k5Var = this.k;
                if (k5Var == null) {
                    return;
                }
                this.k = null;
                synchronized (k5Var) {
                    j10.n(k5Var.b);
                    k5Var.b = null;
                    j10.r(k5Var.c);
                    k5Var.c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.hs, defpackage.iy0
    public final synchronized int d() {
        k5 k5Var;
        k5Var = this.k;
        return k5Var == null ? 0 : k5Var.a.k();
    }

    @Override // defpackage.hs
    public final synchronized boolean isClosed() {
        return this.k == null;
    }

    @Override // defpackage.hs
    public final synchronized int z() {
        k5 k5Var;
        k5Var = this.k;
        return k5Var == null ? 0 : k5Var.a.j();
    }
}
