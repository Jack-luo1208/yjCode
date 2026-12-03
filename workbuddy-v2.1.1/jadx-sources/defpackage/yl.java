package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yl implements Closeable, Flushable {
    public final a80 h;

    public yl(File file, long j) {
        this.h = new a80(file, j, n13.h);
    }

    public final void b(c9 c9Var) {
        c9Var.getClass();
        a80 a80Var = this.h;
        String M = n20.M((sw0) c9Var.j);
        synchronized (a80Var) {
            M.getClass();
            a80Var.r();
            a80Var.b();
            a80.O(M);
            x70 x70Var = (x70) a80Var.n.get(M);
            if (x70Var != null) {
                a80Var.M(x70Var);
                if (a80Var.l <= a80Var.h) {
                    a80Var.t = false;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.h.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.h.flush();
    }
}
