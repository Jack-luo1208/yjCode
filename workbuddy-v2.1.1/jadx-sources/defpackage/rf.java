package defpackage;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class rf implements cy1 {
    public final String h;
    public final dm1 i;
    public final gy1 j;
    public final SparseArray k;
    public final Set l;
    public final boolean m;
    public final uc n;
    public final uc o;
    public final hy1 p;

    public rf(dm1 dm1Var, gy1 gy1Var, hy1 hy1Var) {
        dm1Var.getClass();
        gy1Var.getClass();
        hy1Var.getClass();
        this.h = getClass().getSimpleName().toString();
        this.i = dm1Var;
        this.j = gy1Var;
        SparseArray sparseArray = new SparseArray();
        this.k = sparseArray;
        this.p = hy1Var;
        SparseIntArray sparseIntArray = new SparseIntArray(0);
        synchronized (this) {
            try {
                sparseArray.clear();
                SparseIntArray sparseIntArray2 = gy1Var.a;
                if (sparseIntArray2 != null) {
                    int size = sparseIntArray2.size();
                    for (int i = 0; i < size; i++) {
                        int keyAt = sparseIntArray2.keyAt(i);
                        int valueAt = sparseIntArray2.valueAt(i);
                        int i2 = sparseIntArray.get(keyAt, 0);
                        SparseArray sparseArray2 = this.k;
                        int g = g(keyAt);
                        this.j.getClass();
                        sparseArray2.put(keyAt, new ck(g, valueAt, i2));
                    }
                    this.m = false;
                } else {
                    this.m = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        newSetFromMap.getClass();
        this.l = newSetFromMap;
        this.o = new uc();
        this.n = new uc();
    }

    @Override // defpackage.ri2
    public final void a(Object obj) {
        ck ckVar;
        boolean k = js1.k(2);
        obj.getClass();
        int f = f(obj);
        int g = g(f);
        synchronized (this) {
            try {
                synchronized (this) {
                    ckVar = (ck) this.k.get(f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.l.remove(obj)) {
            if (ckVar != null) {
                if (ckVar.b.size() + ckVar.c <= ckVar.a && i(obj)) {
                    int i = ckVar.c;
                    if (i > 0) {
                        ckVar.c = i - 1;
                        ckVar.a(obj);
                    } else {
                        wg0.i("BUCKET", "Tried to release value %s from an empty bucket!", obj);
                    }
                    uc ucVar = this.o;
                    ucVar.a++;
                    ucVar.b += g;
                    this.n.a(g);
                    this.p.getClass();
                    wg0.a.getClass();
                    if (k) {
                        wg0.o(this.h, "release (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(f));
                    }
                }
            }
            if (ckVar != null) {
                aq1.p(ckVar.c > 0);
                ckVar.c--;
            }
            wg0.a.getClass();
            if (k) {
                wg0.o(this.h, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(f));
            }
            c(obj);
            this.n.a(g);
            this.p.getClass();
        } else {
            wg0.i(this.h, "release (free, value unrecognized) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(f));
            c(obj);
            this.p.getClass();
        }
        j();
    }

    public abstract Object b(int i);

    public abstract void c(Object obj);

    public final synchronized ck d(int i) {
        boolean k = js1.k(2);
        synchronized (this) {
            try {
                ck ckVar = (ck) this.k.get(i);
                if (ckVar == null && this.m) {
                    wg0.a.getClass();
                    if (k) {
                        String str = this.h;
                        Integer valueOf = Integer.valueOf(i);
                        if (k) {
                            str.getClass();
                            js1.n(str, 2, wg0.k("creating new bucket %s", valueOf));
                        }
                    }
                    ck k2 = k(i);
                    this.k.put(i, k2);
                    return k2;
                }
                return ckVar;
            } finally {
            }
        }
    }

    public abstract int e(int i);

    public abstract int f(Object obj);

    public abstract int g(int i);

    @Override // defpackage.cy1
    public final Object get(int i) {
        Object obj;
        Object h;
        boolean k = js1.k(2);
        int e = e(i);
        synchronized (this) {
            ck d = d(e);
            if (d != null && (h = h(d)) != null) {
                if (!this.l.add(h)) {
                    throw new IllegalStateException("Check failed.");
                }
                int f = f(h);
                int g = g(f);
                uc ucVar = this.n;
                ucVar.a++;
                ucVar.b += g;
                this.o.a(g);
                this.p.getClass();
                j();
                wg0.a.getClass();
                if (k) {
                    wg0.o(this.h, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(h)), Integer.valueOf(f));
                }
                return h;
            }
            int g2 = g(e);
            uc ucVar2 = this.n;
            ucVar2.a++;
            ucVar2.b += g2;
            if (d != null) {
                d.c++;
            }
            try {
                obj = b(e);
            } catch (Throwable th) {
                synchronized (this) {
                    this.n.a(g2);
                    ck d2 = d(e);
                    if (d2 != null) {
                        aq1.p(d2.c > 0);
                        d2.c--;
                    }
                    if (Error.class.isInstance(th)) {
                        throw ((Throwable) Error.class.cast(th));
                    }
                    if (RuntimeException.class.isInstance(th)) {
                        throw ((Throwable) RuntimeException.class.cast(th));
                    }
                    obj = null;
                }
            }
            synchronized (this) {
                if (!this.l.add(obj)) {
                    throw new IllegalStateException("Check failed.");
                }
                this.p.getClass();
                j();
                wg0.a.getClass();
                if (k) {
                    wg0.o(this.h, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(e));
                }
            }
            obj.getClass();
            return obj;
        }
    }

    public synchronized Object h(ck ckVar) {
        Object b;
        b = ckVar.b();
        if (b != null) {
            ckVar.c++;
        }
        return b;
    }

    public boolean i(Object obj) {
        obj.getClass();
        return true;
    }

    public final void j() {
        boolean k = js1.k(2);
        wg0.a.getClass();
        if (k) {
            uc ucVar = this.n;
            Integer valueOf = Integer.valueOf(ucVar.a);
            Integer valueOf2 = Integer.valueOf(ucVar.b);
            uc ucVar2 = this.o;
            Integer valueOf3 = Integer.valueOf(ucVar2.a);
            Integer valueOf4 = Integer.valueOf(ucVar2.b);
            if (k) {
                String str = this.h;
                str.getClass();
                js1.n(str, 2, wg0.k("Used = (%d, %d); Free = (%d, %d)", valueOf, valueOf2, valueOf3, valueOf4));
            }
        }
    }

    public ck k(int i) {
        int g = g(i);
        this.j.getClass();
        return new ck(g, Integer.MAX_VALUE, 0);
    }
}
