package defpackage;

import android.util.Pair;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xo1 {
    public final Object a;
    public final CopyOnWriteArraySet b = new CopyOnWriteArraySet();
    public Closeable c;
    public float d;
    public int e;
    public tf f;
    public n0 g;
    public final /* synthetic */ uh h;

    public xo1(uh uhVar, Object obj) {
        this.h = uhVar;
        this.a = obj;
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public final boolean a(lf lfVar, tf tfVar) {
        xo1 xo1Var;
        Pair create = Pair.create(lfVar, tfVar);
        synchronized (this) {
            try {
                uh uhVar = this.h;
                Object obj = this.a;
                synchronized (uhVar) {
                    xo1Var = (xo1) uhVar.a.get(obj);
                }
                if (xo1Var != this) {
                    return false;
                }
                this.b.add(create);
                ArrayList k = k();
                ArrayList l = l();
                ArrayList j = j();
                Closeable closeable = this.c;
                float f = this.d;
                int i = this.e;
                tf.c(k);
                tf.d(l);
                tf.b(j);
                synchronized (create) {
                    try {
                        synchronized (this) {
                            if (closeable != this.c) {
                                closeable = null;
                            } else if (closeable != null) {
                                closeable = this.h.c(closeable);
                            }
                        }
                        if (closeable != null) {
                            if (f > 0.0f) {
                                lfVar.g(f);
                            }
                            lfVar.e(i, closeable);
                            b(closeable);
                        }
                    } catch (Throwable th) {
                        throw th;
                    } finally {
                    }
                }
                tfVar.a(new tw0(this, create, 1, false));
                return true;
            } finally {
            }
        }
    }

    public final synchronized boolean c() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (((tf) ((Pair) it.next()).second).f()) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean d() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (!((tf) ((Pair) it.next()).second).g()) {
                return false;
            }
        }
        return true;
    }

    public final synchronized hz1 e() {
        hz1 hz1Var;
        hz1 hz1Var2;
        hz1Var = hz1.i;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            tf tfVar = (tf) ((Pair) it.next()).second;
            synchronized (tfVar) {
                hz1Var2 = tfVar.h;
            }
            hz1.h.getClass();
            hz1Var2.getClass();
            if (hz1Var.ordinal() <= hz1Var2.ordinal()) {
                hz1Var = hz1Var2;
            }
        }
        return hz1Var;
    }

    public final void f(n0 n0Var, Throwable th) {
        synchronized (this) {
            try {
                if (this.g != n0Var) {
                    return;
                }
                Iterator it = this.b.iterator();
                this.b.clear();
                this.h.e(this.a, this);
                b(this.c);
                this.c = null;
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    synchronized (pair) {
                        try {
                            Object obj = pair.second;
                            ((tf) obj).c.i((tf) obj, this.h.c, th, null);
                            tf tfVar = this.f;
                            if (tfVar != null) {
                                ((tf) pair.second).i(tfVar.f);
                            }
                            ((lf) pair.first).c(th);
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    public final void g(n0 n0Var, Closeable closeable, int i) {
        synchronized (this) {
            try {
                if (this.g != n0Var) {
                    return;
                }
                b(this.c);
                this.c = null;
                Iterator it = this.b.iterator();
                int size = this.b.size();
                int i2 = i & 1;
                if (i2 == 1) {
                    this.b.clear();
                    this.h.e(this.a, this);
                } else {
                    this.c = this.h.c(closeable);
                    this.e = i;
                }
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    synchronized (pair) {
                        if (i2 == 1) {
                            try {
                                Object obj = pair.second;
                                ((tf) obj).c.b((tf) obj, this.h.c, null);
                                tf tfVar = this.f;
                                if (tfVar != null) {
                                    ((tf) pair.second).i(tfVar.f);
                                }
                                ((tf) pair.second).h(this.h.d, Integer.valueOf(size));
                            } finally {
                            }
                        }
                        ((lf) pair.first).e(i, closeable);
                    }
                }
            } finally {
            }
        }
    }

    public final void h(n0 n0Var, float f) {
        this.h.e.t.getClass();
        this.h.e.t.getClass();
        synchronized (this) {
            try {
                if (this.g != n0Var) {
                    return;
                }
                this.d = f;
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    synchronized (pair) {
                        ((lf) pair.first).g(f);
                    }
                }
            } finally {
            }
        }
    }

    public final void i(int i) {
        synchronized (this) {
            try {
                boolean z = false;
                aq1.l(Boolean.valueOf(this.f == null));
                aq1.l(Boolean.valueOf(this.g == null));
                if (this.b.isEmpty()) {
                    this.h.e(this.a, this);
                    return;
                }
                tf tfVar = (tf) ((Pair) this.b.iterator().next()).second;
                tf tfVar2 = new tf(tfVar.a, tfVar.b, tfVar.c, tfVar.d, tfVar.e, d(), c(), e(), tfVar.l);
                this.f = tfVar2;
                tfVar2.i(tfVar.f);
                if (i == 0) {
                    throw null;
                }
                if (i != 3) {
                    tf tfVar3 = this.f;
                    int x = st2.x(i);
                    if (x == 0) {
                        z = true;
                    } else if (x != 1) {
                        if (x == 2) {
                            throw new IllegalStateException("No boolean equivalent for UNSET");
                        }
                        throw new IllegalStateException("Unrecognized TriState value: ".concat(i != 1 ? i != 2 ? i != 3 ? "null" : "UNSET" : "NO" : "YES"));
                    }
                    tfVar3.h("started_as_prefetch", Boolean.valueOf(z));
                }
                n0 n0Var = new n0(1, this);
                this.g = n0Var;
                this.h.b.b(n0Var, this.f);
            } finally {
            }
        }
    }

    public final synchronized ArrayList j() {
        tf tfVar = this.f;
        ArrayList arrayList = null;
        if (tfVar == null) {
            return null;
        }
        boolean c = c();
        synchronized (tfVar) {
            if (c != tfVar.i) {
                tfVar.i = c;
                arrayList = new ArrayList(tfVar.k);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList k() {
        tf tfVar = this.f;
        ArrayList arrayList = null;
        if (tfVar == null) {
            return null;
        }
        boolean d = d();
        synchronized (tfVar) {
            if (d != tfVar.g) {
                tfVar.g = d;
                arrayList = new ArrayList(tfVar.k);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList l() {
        tf tfVar = this.f;
        ArrayList arrayList = null;
        if (tfVar == null) {
            return null;
        }
        hz1 e = e();
        synchronized (tfVar) {
            if (e != tfVar.h) {
                tfVar.h = e;
                arrayList = new ArrayList(tfVar.k);
            }
        }
        return arrayList;
    }
}
