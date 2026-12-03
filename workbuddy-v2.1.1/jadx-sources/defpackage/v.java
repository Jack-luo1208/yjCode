package defpackage;

import android.util.Pair;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class v implements sz {
    public Map a;
    public Object d = null;
    public Throwable e = null;
    public float f = 0.0f;
    public boolean c = false;
    public int b = 1;
    public final ConcurrentLinkedQueue g = new ConcurrentLinkedQueue();

    @Override // defpackage.sz
    public synchronized Object a() {
        return this.d;
    }

    @Override // defpackage.sz
    public synchronized boolean b() {
        return this.d != null;
    }

    public void c(Object obj) {
    }

    @Override // defpackage.sz
    public boolean close() {
        synchronized (this) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                Object obj = this.d;
                this.d = null;
                if (obj != null) {
                    c(obj);
                }
                if (!g()) {
                    h();
                }
                synchronized (this) {
                    this.g.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Throwable d() {
        return this.e;
    }

    public final synchronized float e() {
        return this.f;
    }

    public final synchronized boolean f() {
        return this.c;
    }

    public final synchronized boolean g() {
        return this.b != 1;
    }

    public final void h() {
        boolean z;
        synchronized (this) {
            z = this.b == 3;
        }
        boolean m = m();
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ((Executor) pair.second).execute(new t(this, z, (uz) pair.first, m));
        }
    }

    public final boolean i(Throwable th, Map map) {
        boolean z;
        synchronized (this) {
            if (!this.c) {
                z = true;
                if (this.b == 1) {
                    this.b = 3;
                    this.e = th;
                    this.a = map;
                }
            }
            z = false;
        }
        if (z) {
            h();
        }
        return z;
    }

    public final boolean j(float f) {
        int i;
        boolean z;
        synchronized (this) {
            i = 0;
            if (!this.c) {
                z = true;
                if (this.b == 1) {
                    if (f < this.f) {
                        z = false;
                    } else {
                        this.f = f;
                    }
                }
            }
            z = false;
        }
        if (z) {
            Iterator it = this.g.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                ((Executor) pair.second).execute(new u(this, i, (uz) pair.first));
            }
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if (r1 == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0033, code lost:
    
        if (r3 != null) goto L22;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0019 -> B:29:0x003c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean k(java.lang.Object r3, boolean r4, java.util.Map r5) {
        /*
            r2 = this;
            r2.a = r5
            r5 = 0
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L3e
            boolean r0 = r2.c     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto L31
            int r0 = r2.b     // Catch: java.lang.Throwable -> L18
            r1 = 1
            if (r0 == r1) goto Le
            goto L31
        Le:
            if (r4 == 0) goto L1a
            r4 = 2
            r2.b = r4     // Catch: java.lang.Throwable -> L18
            r4 = 1065353216(0x3f800000, float:1.0)
            r2.f = r4     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r3 = move-exception
            goto L3c
        L1a:
            java.lang.Object r4 = r2.d     // Catch: java.lang.Throwable -> L18
            if (r4 == r3) goto L25
            r2.d = r3     // Catch: java.lang.Throwable -> L22
            r3 = r4
            goto L26
        L22:
            r3 = move-exception
            r5 = r4
            goto L3c
        L25:
            r3 = r5
        L26:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L36
        L29:
            r2.c(r3)
            goto L36
        L2d:
            r4 = move-exception
            r5 = r3
            r3 = r4
            goto L3c
        L31:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2d
            r1 = 0
            if (r3 == 0) goto L36
            goto L29
        L36:
            if (r1 == 0) goto L3b
            r2.h()
        L3b:
            return r1
        L3c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r3     // Catch: java.lang.Throwable -> L3e
        L3e:
            r3 = move-exception
            if (r5 == 0) goto L44
            r2.c(r5)
        L44:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v.k(java.lang.Object, boolean, java.util.Map):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0050 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(defpackage.uz r5, java.util.concurrent.Executor r6) {
        /*
            r4 = this;
            r5.getClass()
            r6.getClass()
            monitor-enter(r4)
            boolean r0 = r4.c     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto Lf
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            r5 = move-exception
            goto L51
        Lf:
            int r0 = r4.b     // Catch: java.lang.Throwable -> Ld
            r1 = 1
            if (r0 != r1) goto L1d
            java.util.concurrent.ConcurrentLinkedQueue r0 = r4.g     // Catch: java.lang.Throwable -> Ld
            android.util.Pair r2 = android.util.Pair.create(r5, r6)     // Catch: java.lang.Throwable -> Ld
            r0.add(r2)     // Catch: java.lang.Throwable -> Ld
        L1d:
            boolean r0 = r4.b()     // Catch: java.lang.Throwable -> Ld
            r2 = 0
            if (r0 != 0) goto L33
            boolean r0 = r4.g()     // Catch: java.lang.Throwable -> Ld
            if (r0 != 0) goto L33
            boolean r0 = r4.m()     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto L31
            goto L33
        L31:
            r0 = r2
            goto L34
        L33:
            r0 = r1
        L34:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto L50
            monitor-enter(r4)
            int r0 = r4.b     // Catch: java.lang.Throwable -> L4d
            r3 = 3
            if (r0 != r3) goto L3e
            goto L3f
        L3e:
            r1 = r2
        L3f:
            monitor-exit(r4)
            boolean r0 = r4.m()
            t r2 = new t
            r2.<init>(r4, r1, r5, r0)
            r6.execute(r2)
            return
        L4d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4d
            throw r5
        L50:
            return
        L51:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ld
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v.l(uz, java.util.concurrent.Executor):void");
    }

    public final synchronized boolean m() {
        boolean z;
        if (f()) {
            z = g() ? false : true;
        }
        return z;
    }
}
