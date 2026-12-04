package defpackage;

import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e80 {
    public final hb0 a;
    public final js1 b;
    public final is1 c;
    public final long d;
    public final long e;
    public long f;
    public final HashSet g;
    public long h;
    public final fx2 i;
    public final c80 j;
    public final js1 k;
    public final Object l;

    public e80(hb0 hb0Var, js1 js1Var, d80 d80Var, js1 js1Var2, is1 is1Var, ExecutorService executorService) {
        fx2 fx2Var;
        js1Var.getClass();
        is1Var.getClass();
        executorService.getClass();
        this.a = hb0Var;
        this.b = js1Var;
        this.c = is1Var;
        this.l = new Object();
        this.d = d80Var.a;
        long j = d80Var.b;
        this.e = j;
        this.f = j;
        synchronized (fx2.class) {
            try {
                if (fx2.h == null) {
                    fx2.h = new fx2();
                }
                fx2Var = fx2.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        fx2Var.getClass();
        this.i = fx2Var;
        this.h = -1L;
        c80 c80Var = new c80();
        c80Var.b = -1L;
        c80Var.c = -1L;
        this.j = c80Var;
        this.k = js1.u;
        this.g = new HashSet();
        new CountDownLatch(0);
    }

    public final void a(long j) {
        hb0 hb0Var = this.a;
        try {
            Collection a = hb0Var.a();
            a.getClass();
            ArrayList c = c(a);
            c80 c80Var = this.j;
            long a2 = c80Var.a() - j;
            Iterator it = c.iterator();
            int i = 0;
            long j2 = 0;
            while (it.hasNext()) {
                o10 o10Var = (o10) it.next();
                if (j2 > a2) {
                    break;
                }
                long g = hb0Var.g(o10Var);
                this.g.remove(o10Var.a);
                if (g > 0) {
                    i++;
                    j2 += g;
                    tw2.C().F();
                }
            }
            c80Var.b(-j2, -i);
            hb0Var.d();
        } catch (IOException e) {
            e.getMessage();
            this.c.getClass();
            throw e;
        }
    }

    public final th0 b(ds2 ds2Var) {
        th0 th0Var;
        tw2 C = tw2.C();
        try {
            synchronized (this.l) {
                try {
                    ArrayList C2 = ir0.C(ds2Var);
                    int size = C2.size();
                    Object obj = null;
                    th0Var = null;
                    for (int i = 0; i < size; i++) {
                        obj = C2.get(i);
                        obj.getClass();
                        th0Var = this.a.b((String) obj, ds2Var);
                        if (th0Var == null) {
                        }
                    }
                    if (th0Var == null) {
                        this.g.remove(obj);
                    } else {
                        if (obj == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        this.g.add(obj);
                    }
                } finally {
                }
            }
            return th0Var;
        } catch (IOException unused) {
            this.c.getClass();
            return null;
        } finally {
            C.F();
        }
    }

    public final ArrayList c(Collection collection) {
        this.k.getClass();
        long currentTimeMillis = System.currentTimeMillis() + 7200000;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            o10 o10Var = (o10) it.next();
            if (o10Var.a() > currentTimeMillis) {
                arrayList.add(o10Var);
            } else {
                arrayList2.add(o10Var);
            }
        }
        this.b.getClass();
        zs.U(arrayList2, new hl1(4));
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final boolean d(ds2 ds2Var) {
        synchronized (this.l) {
            if (e(ds2Var)) {
                return true;
            }
            try {
                ArrayList C = ir0.C(ds2Var);
                int size = C.size();
                for (int i = 0; i < size; i++) {
                    String str = (String) C.get(i);
                    if (this.a.c(str, ds2Var)) {
                        this.g.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    public final boolean e(ds2 ds2Var) {
        synchronized (this.l) {
            ArrayList C = ir0.C(ds2Var);
            int size = C.size();
            for (int i = 0; i < size; i++) {
                if (this.g.contains((String) C.get(i))) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void f(rk rkVar, gm gmVar) {
        String x0;
        th0 t;
        gmVar.getClass();
        tw2 C = tw2.C();
        synchronized (this.l) {
            try {
                if (gmVar instanceof oo1) {
                    Object obj = ((oo1) gmVar).a.get(0);
                    obj.getClass();
                    x0 = ir0.x0((gm) obj);
                } else {
                    x0 = ir0.x0(gmVar);
                }
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            try {
                rz h = h(x0, gmVar);
                try {
                    h.X(rkVar, gmVar);
                    synchronized (this.l) {
                        t = h.t(gmVar);
                        this.g.add(x0);
                        this.j.b(t.a.length(), 1L);
                    }
                    t.a.length();
                    this.j.a();
                } finally {
                    File file = (File) h.j;
                    if (!(!file.exists() || file.delete())) {
                        wg0.f("Failed to delete temp file", e80.class);
                    }
                }
            } finally {
                C.F();
            }
        } catch (IOException e2) {
            wg0.e(e80.class, "Failed inserting a file into the cache", e2);
            throw e2;
        }
    }

    public final boolean g() {
        boolean z;
        boolean z2;
        Iterator it;
        boolean z3;
        int i;
        long j;
        long j2;
        this.k.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        c80 c80Var = this.j;
        synchronized (c80Var) {
            z = c80Var.a;
        }
        boolean z4 = false;
        long j3 = -1;
        if (z) {
            long j4 = this.h;
            if (j4 != -1 && currentTimeMillis - j4 <= 1800000) {
                return false;
            }
        }
        this.k.getClass();
        long currentTimeMillis2 = System.currentTimeMillis();
        long j5 = 7200000 + currentTimeMillis2;
        try {
            Collection a = this.a.a();
            a.getClass();
            it = a.iterator();
            z3 = false;
            i = 0;
            j = 0;
        } catch (IOException e) {
            e = e;
            z2 = z4;
        }
        while (true) {
            z2 = z4;
            if (!it.hasNext()) {
                break;
            }
            try {
                o10 o10Var = (o10) it.next();
                i++;
                if (o10Var.c < 0) {
                    o10Var.c = o10Var.b.a.length();
                }
                j += o10Var.c;
                if (o10Var.a() > j5) {
                    if (o10Var.c < 0) {
                        o10Var.c = o10Var.b.a.length();
                    }
                    j3 = (long) Math.max(o10Var.a() - currentTimeMillis2, j3);
                    z3 = true;
                }
                z4 = z2;
            } catch (IOException e2) {
                e = e2;
            }
            e = e2;
            is1 is1Var = this.c;
            e.getMessage();
            is1Var.getClass();
            return z2;
        }
        if (z3) {
            this.c.getClass();
        }
        c80 c80Var2 = this.j;
        synchronized (c80Var2) {
            j2 = c80Var2.c;
        }
        long j6 = i;
        if (j2 != j6 || this.j.a() != j) {
            c80 c80Var3 = this.j;
            synchronized (c80Var3) {
                c80Var3.c = j6;
                c80Var3.b = j;
                c80Var3.a = true;
            }
        }
        this.h = currentTimeMillis2;
        return true;
    }

    public final rz h(String str, gm gmVar) {
        synchronized (this.l) {
            boolean g = g();
            i();
            long a = this.j.a();
            if (a > this.f && !g) {
                c80 c80Var = this.j;
                synchronized (c80Var) {
                    c80Var.a = false;
                    c80Var.c = -1L;
                    c80Var.b = -1L;
                }
                g();
            }
            long j = this.f;
            if (a > j) {
                a((j * 9) / 10);
            }
        }
        hb0 hb0Var = this.a;
        gmVar.getClass();
        rz f = hb0Var.f(str, gmVar);
        f.getClass();
        return f;
    }

    public final void i() {
        char c = this.a.isExternal() ? (char) 2 : (char) 1;
        fx2 fx2Var = this.i;
        long a = this.e - this.j.a();
        fx2Var.a();
        fx2Var.a();
        ReentrantLock reentrantLock = fx2Var.f;
        if (reentrantLock.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - fx2Var.e > 120000) {
                    fx2Var.a = fx2.b(fx2Var.a, fx2Var.b);
                    fx2Var.c = fx2.b(fx2Var.c, fx2Var.d);
                    fx2Var.e = SystemClock.uptimeMillis();
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        StatFs statFs = c == 1 ? fx2Var.a : fx2Var.c;
        long availableBlocksLong = statFs != null ? statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong() : 0L;
        if (availableBlocksLong <= 0 || availableBlocksLong < a) {
            this.f = this.d;
        } else {
            this.f = this.e;
        }
    }
}
