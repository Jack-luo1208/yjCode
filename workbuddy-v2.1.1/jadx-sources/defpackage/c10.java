package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c10 implements Runnable {
    public final ph h;
    public final qh i;
    public final int j;
    public final int k;
    public final /* synthetic */ d10 l;

    public c10(d10 d10Var, ph phVar, qh qhVar, int i, int i2) {
        this.l = d10Var;
        this.h = phVar;
        this.i = qhVar;
        this.j = i;
        this.k = i2;
    }

    public final boolean a(int i, int i2) {
        j10 f;
        d10 d10Var = this.l;
        ph phVar = this.h;
        int i3 = 2;
        try {
            if (i2 == 1) {
                f = this.i.f();
            } else {
                if (i2 != 2) {
                    return false;
                }
                try {
                    f = ((px1) d10Var.i).a(phVar.k, phVar.l, (Bitmap.Config) d10Var.k);
                    i3 = -1;
                } catch (RuntimeException e) {
                    d10Var.getClass();
                    wg0.q(d10.class, "Failed to create frame bitmap", e);
                    return false;
                }
            }
            j10 j10Var = f;
            boolean b = b(i, j10Var, i2);
            j10.n(j10Var);
            return (b || i3 == -1) ? b : a(i, i3);
        } catch (Throwable th) {
            j10.n(null);
            throw th;
        }
    }

    public final boolean b(int i, j10 j10Var, int i2) {
        if (!j10.D(j10Var) || j10Var == null || !((c5) this.l.j).p(i, (Bitmap) j10Var.u())) {
            return false;
        }
        this.l.getClass();
        wg0.n("Frame %d ready.", Integer.valueOf(i), d10.class);
        synchronized (((SparseArray) this.l.m)) {
            this.i.c(i, j10Var);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.i.a(this.j)) {
                this.l.getClass();
                wg0.n("Frame %d is cached already.", Integer.valueOf(this.j), d10.class);
                d10 d10Var = this.l;
                synchronized (((SparseArray) d10Var.m)) {
                    ((SparseArray) d10Var.m).remove(this.k);
                }
                return;
            }
            boolean a = a(this.j, 1);
            d10 d10Var2 = this.l;
            if (a) {
                d10Var2.getClass();
                wg0.n("Prepared frame %d.", Integer.valueOf(this.j), d10.class);
            } else {
                d10Var2.getClass();
                Object[] objArr = {Integer.valueOf(this.j)};
                wg0.a.getClass();
                if (js1.k(6)) {
                    js1.n(d10.class.getSimpleName(), 6, wg0.k("Could not prepare frame %d.", Arrays.copyOf(objArr, 1)));
                }
            }
            d10 d10Var3 = this.l;
            synchronized (((SparseArray) d10Var3.m)) {
                ((SparseArray) d10Var3.m).remove(this.k);
            }
        } catch (Throwable th) {
            d10 d10Var4 = this.l;
            synchronized (((SparseArray) d10Var4.m)) {
                ((SparseArray) d10Var4.m).remove(this.k);
                throw th;
            }
        }
    }
}
