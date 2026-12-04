package defpackage;

import android.graphics.Bitmap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qy1 extends p30 {
    public final qz1 c;
    public final py1 d;
    public final tf e;
    public boolean f;
    public j10 g;
    public int h;
    public boolean i;
    public boolean j;
    public final /* synthetic */ p70 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy1(p70 p70Var, lf lfVar, qz1 qz1Var, py1 py1Var, tf tfVar) {
        super(lfVar);
        lfVar.getClass();
        qz1Var.getClass();
        py1Var.getClass();
        tfVar.getClass();
        this.k = p70Var;
        this.c = qz1Var;
        this.d = py1Var;
        this.e = tfVar;
        tfVar.a(new w00(6, this));
    }

    @Override // defpackage.p30, defpackage.lf
    public final void b() {
        if (j()) {
            this.b.a();
        }
    }

    @Override // defpackage.p30, defpackage.lf
    public final void d(Throwable th) {
        if (j()) {
            this.b.c(th);
        }
    }

    @Override // defpackage.lf
    public final void f(int i, Object obj) {
        j10 j10Var = (j10) obj;
        if (!j10.D(j10Var)) {
            if ((i & 1) == 1) {
                l(i, null);
                return;
            }
            return;
        }
        synchronized (this) {
            if (this.f) {
                return;
            }
            j10 j10Var2 = this.g;
            this.g = j10.m(j10Var);
            this.h = i;
            this.i = true;
            boolean n = n();
            j10.n(j10Var2);
            if (n) {
                ((Executor) this.k.d).execute(new a5(17, this));
            }
        }
    }

    public final boolean j() {
        synchronized (this) {
            if (this.f) {
                return false;
            }
            j10 j10Var = this.g;
            this.g = null;
            this.f = true;
            j10.n(j10Var);
            return true;
        }
    }

    public final void k(int i, j10 j10Var) {
        Map a;
        py1 py1Var = this.d;
        aq1.l(Boolean.valueOf(j10.D(j10Var)));
        j10Var.getClass();
        if (!(((hs) j10Var.u()) instanceof k10)) {
            l(i, j10Var);
            return;
        }
        qz1 qz1Var = this.c;
        tf tfVar = this.e;
        qz1Var.f(tfVar, "PostprocessorProducer");
        j10 j10Var2 = null;
        Map a2 = null;
        try {
            try {
                j10 m = m((hs) j10Var.u());
                try {
                    if (qz1Var.j(tfVar, "PostprocessorProducer")) {
                        py1Var.getClass();
                        a2 = gz0.a("Postprocessor", py1Var.getName());
                    }
                    qz1Var.b(tfVar, "PostprocessorProducer", a2);
                    l(i, m);
                    j10.n(m);
                } catch (Throwable th) {
                    th = th;
                    j10Var2 = m;
                    j10.n(j10Var2);
                    throw th;
                }
            } catch (Exception e) {
                if (qz1Var.j(tfVar, "PostprocessorProducer")) {
                    py1Var.getClass();
                    a = gz0.a("Postprocessor", py1Var.getName());
                } else {
                    a = null;
                }
                qz1Var.i(tfVar, "PostprocessorProducer", e, a);
                if (j()) {
                    this.b.c(e);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void l(int i, j10 j10Var) {
        boolean z = (i & 1) == 1;
        if ((z || this.f) && !(z && j())) {
            return;
        }
        this.b.e(i, j10Var);
    }

    public final j10 m(hs hsVar) {
        k10 k10Var = (k10) hsVar;
        Bitmap bitmap = k10Var.l;
        if (bitmap == null) {
            w82.r("Underlying bitmap is null (image may be closed)");
            return null;
        }
        j10 a = this.d.a(bitmap, (px1) this.k.b);
        a.getClass();
        int i = k10Var.n;
        int i2 = k10Var.o;
        try {
            hz0 f = hsVar.f();
            int i3 = k10.p;
            k10 k10Var2 = new k10(a, f, i, i2);
            k10Var2.b(k10Var.h);
            return j10.J(k10Var2);
        } finally {
            a.close();
        }
    }

    public final synchronized boolean n() {
        if (this.f || !this.i || this.j || !j10.D(this.g)) {
            return false;
        }
        this.j = true;
        return true;
    }
}
