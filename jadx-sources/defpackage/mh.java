package defpackage;

import android.os.Looper;
import androidx.lifecycle.b;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class mh extends zd3 {
    public b A;
    public Executor d;
    public ir0 e;
    public ie f;
    public l g;
    public m9 h;
    public m9 i;
    public lh j;
    public String k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public b r;
    public b s;
    public b t;
    public b u;
    public b v;
    public b x;
    public b z;
    public int l = 0;
    public boolean w = true;
    public int y = 0;

    public static void h(b bVar, Object obj) {
        boolean z;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            bVar.f(obj);
            return;
        }
        synchronized (bVar.a) {
            z = bVar.f == b.k;
            bVar.f = obj;
        }
        if (z) {
            sb M0 = sb.M0();
            a5 a5Var = bVar.j;
            d30 d30Var = M0.f;
            if (d30Var.g == null) {
                synchronized (d30Var.f) {
                    try {
                        if (d30Var.g == null) {
                            d30Var.g = d30.M0(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            d30Var.g.post(a5Var);
        }
    }

    public final int c() {
        if (this.f != null) {
            return this.g != null ? 15 : 255;
        }
        return 0;
    }

    public final void d(vg vgVar) {
        if (this.s == null) {
            this.s = new b();
        }
        h(this.s, vgVar);
    }

    public final void e(CharSequence charSequence) {
        if (this.A == null) {
            this.A = new b();
        }
        h(this.A, charSequence);
    }

    public final void f(int i) {
        if (this.z == null) {
            this.z = new b();
        }
        h(this.z, Integer.valueOf(i));
    }

    public final void g(boolean z) {
        if (this.v == null) {
            this.v = new b();
        }
        h(this.v, Boolean.valueOf(z));
    }
}
