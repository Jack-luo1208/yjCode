package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j13 {
    public static final ch g;
    public static final j13 h;
    public static final j13 i;
    public boolean b;
    public boolean c;
    public Object d;
    public Exception e;
    public final Object a = new Object();
    public ArrayList f = new ArrayList();

    static {
        ii iiVar = ii.c;
        ExecutorService executorService = iiVar.a;
        g = iiVar.b;
        p4 p4Var = q4.b.a;
        new j13((Boolean) null);
        h = new j13(Boolean.TRUE);
        i = new j13(Boolean.FALSE);
        new j13(0);
    }

    public j13() {
    }

    public j13(int i2) {
        f();
    }

    public j13(Boolean bool) {
        g(bool);
    }

    public static j13 a(Callable callable, Executor executor) {
        uz1 uz1Var = new uz1(21);
        try {
            executor.execute(new u(uz1Var, callable, 11, false));
        } catch (Exception e) {
            uz1Var.o(new qf(e));
        }
        return (j13) uz1Var.i;
    }

    public static j13 b(Exception exc) {
        j13 j13Var = new j13();
        synchronized (j13Var.a) {
            try {
                if (j13Var.b) {
                    w82.r("Cannot set the error on a completed task.");
                    return null;
                }
                j13Var.b = true;
                j13Var.e = exc;
                j13Var.a.notifyAll();
                j13Var.e();
                return j13Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Exception c() {
        Exception exc;
        synchronized (this.a) {
            exc = this.e;
        }
        return exc;
    }

    public final boolean d() {
        boolean z;
        synchronized (this.a) {
            z = c() != null;
        }
        return z;
    }

    public final void e() {
        synchronized (this.a) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                try {
                    ((qw) it.next()).a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f = null;
        }
    }

    public final boolean f() {
        synchronized (this.a) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.c = true;
                this.a.notifyAll();
                e();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g(Object obj) {
        synchronized (this.a) {
            try {
                if (this.b) {
                    return false;
                }
                this.b = true;
                this.d = obj;
                this.a.notifyAll();
                e();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
