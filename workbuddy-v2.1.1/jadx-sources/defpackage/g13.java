package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g13 {
    public static final g13 g = new g13((Boolean) null);
    public static final g13 h = new g13(Boolean.TRUE);
    public static final g13 i = new g13(Boolean.FALSE);
    public static final g13 j = new g13(0);
    public boolean b;
    public boolean c;
    public Object d;
    public Exception e;
    public final Object a = new Object();
    public final ArrayList f = new ArrayList();

    public g13() {
    }

    public g13(int i2) {
        i();
    }

    public g13(Boolean bool) {
        j(bool);
    }

    public final g13 a(ow owVar, Executor executor) {
        boolean z;
        int i2;
        executor.getClass();
        uz1 uz1Var = new uz1(20);
        synchronized (this.a) {
            synchronized (this.a) {
                z = this.b;
            }
            i2 = 1;
            if (!z) {
                this.f.add(new b13(uz1Var, owVar, executor, i2));
            }
        }
        if (z) {
            try {
                executor.execute(new f13(owVar, this, uz1Var, i2));
            } catch (Exception e) {
                uz1Var.o(new qf(e));
            }
        }
        return (g13) uz1Var.i;
    }

    public final g13 b(ow owVar, Executor executor) {
        boolean z;
        executor.getClass();
        uz1 uz1Var = new uz1(20);
        synchronized (this.a) {
            synchronized (this.a) {
                z = this.b;
            }
            if (!z) {
                this.f.add(new b13(uz1Var, owVar, executor, 0));
            }
        }
        if (z) {
            ms1.f(uz1Var, owVar, this, executor);
        }
        return (g13) uz1Var.i;
    }

    public final Exception c() {
        Exception exc;
        synchronized (this.a) {
            exc = this.e;
        }
        return exc;
    }

    public final Object d() {
        Object obj;
        synchronized (this.a) {
            obj = this.d;
        }
        return obj;
    }

    public final boolean e() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    public final boolean f() {
        boolean z;
        synchronized (this.a) {
            z = c() != null;
        }
        return z;
    }

    public final g13 g(ow owVar, Executor executor) {
        executor.getClass();
        return b(new c13(owVar, 0), executor);
    }

    public final void h() {
        synchronized (this.a) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                try {
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f.clear();
        }
    }

    public final boolean i() {
        synchronized (this.a) {
            if (this.b) {
                return false;
            }
            this.b = true;
            this.c = true;
            this.a.notifyAll();
            h();
            return true;
        }
    }

    public final boolean j(Object obj) {
        synchronized (this.a) {
            if (this.b) {
                return false;
            }
            this.b = true;
            this.d = obj;
            this.a.notifyAll();
            h();
            return true;
        }
    }
}
