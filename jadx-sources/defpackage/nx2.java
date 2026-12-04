package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class nx2 implements Runnable {
    public final AtomicInteger h;
    public final lf i;
    public final qz1 j;
    public final tf k;
    public final String l;

    public nx2(lf lfVar, qz1 qz1Var, tf tfVar, String str) {
        lfVar.getClass();
        qz1Var.getClass();
        tfVar.getClass();
        str.getClass();
        this.h = new AtomicInteger(0);
        this.i = lfVar;
        this.j = qz1Var;
        this.k = tfVar;
        this.l = str;
        qz1Var.f(tfVar, str);
    }

    public final void a() {
        if (this.h.compareAndSet(0, 2)) {
            e();
        }
    }

    public abstract void b(Object obj);

    public Map c(Object obj) {
        return null;
    }

    public abstract Object d();

    public void e() {
        qz1 qz1Var = this.j;
        tf tfVar = this.k;
        String str = this.l;
        qz1Var.j(tfVar, str);
        qz1Var.g(tfVar, str);
        this.i.a();
    }

    public void f(Exception exc) {
        qz1 qz1Var = this.j;
        tf tfVar = this.k;
        String str = this.l;
        qz1Var.j(tfVar, str);
        qz1Var.i(tfVar, str, exc, null);
        this.i.c(exc);
    }

    public void g(Object obj) {
        qz1 qz1Var = this.j;
        tf tfVar = this.k;
        String str = this.l;
        qz1Var.b(tfVar, str, qz1Var.j(tfVar, str) ? c(obj) : null);
        this.i.e(1, obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger = this.h;
        if (atomicInteger.compareAndSet(0, 1)) {
            try {
                Object d = d();
                atomicInteger.set(3);
                try {
                    g(d);
                } finally {
                    b(d);
                }
            } catch (Exception e) {
                atomicInteger.set(4);
                f(e);
            }
        }
    }
}
