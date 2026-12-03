package defpackage;

import android.util.Pair;
import java.io.Closeable;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uh implements oz1 {
    public final HashMap a;
    public final oz1 b;
    public final String c;
    public final String d;
    public final ty0 e;
    public final /* synthetic */ int f;
    public final h10 g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public uh(h10 h10Var, oz1 oz1Var, ty0 ty0Var) {
        this(oz1Var, "EncodedCacheKeyMultiplexProducer", "multiplex_enc_cnt", ty0Var);
        this.f = 1;
        this.g = h10Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public uh(h10 h10Var, wh whVar, ty0 ty0Var) {
        this(whVar, "BitmapMemoryCacheKeyMultiplexProducer", "multiplex_bmp_cnt", ty0Var);
        this.f = 0;
        this.g = h10Var;
    }

    public uh(oz1 oz1Var, String str, String str2, ty0 ty0Var) {
        this.b = oz1Var;
        this.a = new HashMap();
        this.c = str;
        this.d = str2;
        this.e = ty0Var;
    }

    @Override // defpackage.oz1
    public final void b(lf lfVar, tf tfVar) {
        xo1 xo1Var;
        int i;
        boolean z;
        try {
            ir0.d0();
            tfVar.c.f(tfVar, this.c);
            Pair d = d(tfVar);
            do {
                synchronized (this) {
                    synchronized (this) {
                        xo1Var = (xo1) this.a.get(d);
                    }
                }
                i = 1;
                if (xo1Var == null) {
                    synchronized (this) {
                        xo1Var = new xo1(this, d);
                        this.a.put(d, xo1Var);
                        z = true;
                    }
                } else {
                    z = false;
                }
            } while (!xo1Var.a(lfVar, tfVar));
            if (z) {
                if (!tfVar.g()) {
                    i = 2;
                }
                xo1Var.i(i);
            }
        } finally {
            ir0.d0();
        }
    }

    public final Closeable c(Closeable closeable) {
        switch (this.f) {
            case 0:
                return j10.m((j10) closeable);
            default:
                return ed0.b((ed0) closeable);
        }
    }

    public final Pair d(tf tfVar) {
        int i = this.f;
        h10 h10Var = this.g;
        switch (i) {
            case 0:
                tfVar.l.t.getClass();
                xy0 xy0Var = tfVar.a;
                h10Var.getClass();
                return Pair.create(h10.E0(xy0Var), tfVar.e);
            default:
                xy0 xy0Var2 = tfVar.a;
                h10Var.getClass();
                return Pair.create(h10.F0(xy0Var2, xy0Var2.b), tfVar.e);
        }
    }

    public final synchronized void e(Object obj, xo1 xo1Var) {
        if (this.a.get(obj) == xo1Var) {
            this.a.remove(obj);
        }
    }
}
