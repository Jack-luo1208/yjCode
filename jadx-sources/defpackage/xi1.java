package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xi1 implements ky, vl1 {
    public final i9 h;
    public final i9 i;
    public final xa3 j;
    public final sy2 k;
    public wl1 l;
    public long m;

    public xi1(xa3 xa3Var, sy2 sy2Var) {
        new WeakHashMap();
        this.j = xa3Var;
        this.h = new i9(new oc0(this, xa3Var));
        this.i = new i9(new oc0(this, xa3Var));
        this.k = sy2Var;
        wl1 wl1Var = (wl1) sy2Var.get();
        aq1.o("mMemoryCacheParamsSupplier returned null", wl1Var);
        this.l = wl1Var;
        this.m = SystemClock.uptimeMillis();
    }

    public static void d(jy jyVar) {
        tw2 tw2Var;
        if (jyVar == null || (tw2Var = jyVar.e) == null) {
            return;
        }
        gm gmVar = (gm) jyVar.a;
        l lVar = (l) tw2Var.i;
        synchronized (lVar) {
            ((LinkedHashSet) lVar.l).remove(gmVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        if (r5 <= (r7.l.a - r4)) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.j10 a(java.lang.Object r8, defpackage.j10 r9, defpackage.tw2 r10) {
        /*
            r7 = this;
            r8.getClass()
            r9.getClass()
            r7.e()
            monitor-enter(r7)
            i9 r0 = r7.h     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r0 = r0.j(r8)     // Catch: java.lang.Throwable -> L2d
            jy r0 = (defpackage.jy) r0     // Catch: java.lang.Throwable -> L2d
            i9 r1 = r7.i     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r1 = r1.j(r8)     // Catch: java.lang.Throwable -> L2d
            jy r1 = (defpackage.jy) r1     // Catch: java.lang.Throwable -> L2d
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L2d
            boolean r4 = r1.d     // Catch: java.lang.Throwable -> L2f
            r4 = r4 ^ r2
            defpackage.aq1.p(r4)     // Catch: java.lang.Throwable -> L2f
            r1.d = r2     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L2d
            j10 r1 = r7.g(r1)     // Catch: java.lang.Throwable -> L2d
            goto L33
        L2d:
            r8 = move-exception
            goto L99
        L2f:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L2f
            throw r8     // Catch: java.lang.Throwable -> L2d
        L32:
            r1 = r3
        L33:
            java.lang.Object r4 = r9.u()     // Catch: java.lang.Throwable -> L2d
            xa3 r5 = r7.j     // Catch: java.lang.Throwable -> L2d
            int r4 = r5.j(r4)     // Catch: java.lang.Throwable -> L2d
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L2d
            wl1 r5 = r7.l     // Catch: java.lang.Throwable -> L71
            int r5 = r5.d     // Catch: java.lang.Throwable -> L71
            if (r4 > r5) goto L79
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L71
            i9 r5 = r7.i     // Catch: java.lang.Throwable -> L76
            int r5 = r5.d()     // Catch: java.lang.Throwable -> L76
            i9 r6 = r7.h     // Catch: java.lang.Throwable -> L76
            int r6 = r6.d()     // Catch: java.lang.Throwable -> L76
            int r5 = r5 - r6
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L71
            wl1 r6 = r7.l     // Catch: java.lang.Throwable -> L71
            int r6 = r6.b     // Catch: java.lang.Throwable -> L71
            int r6 = r6 - r2
            if (r5 > r6) goto L79
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L71
            i9 r5 = r7.i     // Catch: java.lang.Throwable -> L73
            int r5 = r5.f()     // Catch: java.lang.Throwable -> L73
            i9 r6 = r7.h     // Catch: java.lang.Throwable -> L73
            int r6 = r6.f()     // Catch: java.lang.Throwable -> L73
            int r5 = r5 - r6
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L71
            wl1 r6 = r7.l     // Catch: java.lang.Throwable -> L71
            int r6 = r6.a     // Catch: java.lang.Throwable -> L71
            int r6 = r6 - r4
            if (r5 > r6) goto L79
            goto L7a
        L71:
            r8 = move-exception
            goto L97
        L73:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L73
            throw r8     // Catch: java.lang.Throwable -> L71
        L76:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L76
            throw r8     // Catch: java.lang.Throwable -> L71
        L79:
            r2 = 0
        L7a:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L8c
            jy r2 = new jy     // Catch: java.lang.Throwable -> L2d
            r3 = -1
            r2.<init>(r8, r9, r10, r3)     // Catch: java.lang.Throwable -> L2d
            i9 r9 = r7.i     // Catch: java.lang.Throwable -> L2d
            r9.i(r8, r2)     // Catch: java.lang.Throwable -> L2d
            j10 r3 = r7.f(r2)     // Catch: java.lang.Throwable -> L2d
        L8c:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L2d
            defpackage.j10.n(r1)
            d(r0)
            r7.c()
            return r3
        L97:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L71
            throw r8     // Catch: java.lang.Throwable -> L2d
        L99:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L2d
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi1.a(java.lang.Object, j10, tw2):j10");
    }

    public final synchronized void b(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jy jyVar = (jy) it.next();
                synchronized (this) {
                    jyVar.getClass();
                    aq1.p(!jyVar.d);
                    jyVar.d = true;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r5 = this;
            monitor-enter(r5)
            wl1 r0 = r5.l     // Catch: java.lang.Throwable -> L74
            r0.getClass()     // Catch: java.lang.Throwable -> L74
            wl1 r0 = r5.l     // Catch: java.lang.Throwable -> L74
            int r0 = r0.b     // Catch: java.lang.Throwable -> L74
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L74
            i9 r1 = r5.i     // Catch: java.lang.Throwable -> L79
            int r1 = r1.d()     // Catch: java.lang.Throwable -> L79
            i9 r2 = r5.h     // Catch: java.lang.Throwable -> L79
            int r2 = r2.d()     // Catch: java.lang.Throwable -> L79
            int r1 = r1 - r2
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L74
            int r0 = r0 - r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r0 = java.lang.Math.min(r1, r0)     // Catch: java.lang.Throwable -> L74
            wl1 r1 = r5.l     // Catch: java.lang.Throwable -> L74
            int r2 = r1.c     // Catch: java.lang.Throwable -> L74
            int r1 = r1.a     // Catch: java.lang.Throwable -> L74
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L74
            i9 r3 = r5.i     // Catch: java.lang.Throwable -> L76
            int r3 = r3.f()     // Catch: java.lang.Throwable -> L76
            i9 r4 = r5.h     // Catch: java.lang.Throwable -> L76
            int r4 = r4.f()     // Catch: java.lang.Throwable -> L76
            int r3 = r3 - r4
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L74
            int r1 = r1 - r3
            int r1 = java.lang.Math.min(r2, r1)     // Catch: java.lang.Throwable -> L74
            java.util.ArrayList r0 = r5.h(r0, r1)     // Catch: java.lang.Throwable -> L74
            r5.b(r0)     // Catch: java.lang.Throwable -> L74
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L5d
            java.util.Iterator r1 = r0.iterator()
        L49:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L5d
            java.lang.Object r2 = r1.next()
            jy r2 = (defpackage.jy) r2
            j10 r2 = r5.g(r2)
            defpackage.j10.n(r2)
            goto L49
        L5d:
            if (r0 == 0) goto L73
            java.util.Iterator r5 = r0.iterator()
        L63:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r5.next()
            jy r0 = (defpackage.jy) r0
            d(r0)
            goto L63
        L73:
            return
        L74:
            r0 = move-exception
            goto L7c
        L76:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r0     // Catch: java.lang.Throwable -> L74
        L79:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L79
            throw r0     // Catch: java.lang.Throwable -> L74
        L7c:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L74
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi1.c():void");
    }

    public final synchronized void e() {
        long j = this.m;
        this.l.getClass();
        if (j + 300000 > SystemClock.uptimeMillis()) {
            return;
        }
        this.m = SystemClock.uptimeMillis();
        wl1 wl1Var = (wl1) this.k.get();
        aq1.o("mMemoryCacheParamsSupplier returned null", wl1Var);
        this.l = wl1Var;
    }

    public final synchronized j10 f(jy jyVar) {
        synchronized (this) {
            aq1.p(!jyVar.d);
            jyVar.c++;
        }
        return j10.K(jyVar.b.u(), new jp0(this, jyVar, 13, false), j10.m);
        return j10.K(jyVar.b.u(), new jp0(this, jyVar, 13, false), j10.m);
    }

    public final synchronized j10 g(jy jyVar) {
        jyVar.getClass();
        return (jyVar.d && jyVar.c == 0) ? jyVar.b : null;
    }

    @Override // defpackage.vl1
    public final j10 get(Object obj) {
        jy jyVar;
        Object obj2;
        j10 f;
        obj.getClass();
        synchronized (this) {
            try {
                jyVar = (jy) this.h.j(obj);
                i9 i9Var = this.i;
                synchronized (i9Var) {
                    obj2 = ((LinkedHashMap) i9Var.d).get(obj);
                }
                jy jyVar2 = (jy) obj2;
                f = jyVar2 != null ? f(jyVar2) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        d(jyVar);
        e();
        c();
        return f;
    }

    public final synchronized ArrayList h(int i, int i2) {
        Object next;
        int max = Math.max(i, 0);
        int max2 = Math.max(i2, 0);
        if (this.h.d() <= max && this.h.f() <= max2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (this.h.d() <= max && this.h.f() <= max2) {
                return arrayList;
            }
            i9 i9Var = this.h;
            synchronized (i9Var) {
                next = ((LinkedHashMap) i9Var.d).isEmpty() ? null : ((LinkedHashMap) i9Var.d).keySet().iterator().next();
            }
            if (next == null) {
                throw new IllegalStateException(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(this.h.d()), Integer.valueOf(this.h.f())));
            }
            this.h.j(next);
            arrayList.add((jy) this.i.j(next));
        }
    }

    @Override // defpackage.vl1
    public final synchronized boolean m(ej ejVar) {
        return !this.i.e(ejVar).isEmpty();
    }

    @Override // defpackage.vl1
    public final int s(az1 az1Var) {
        ArrayList k;
        ArrayList k2;
        synchronized (this) {
            k = this.h.k(az1Var);
            k2 = this.i.k(az1Var);
            b(k2);
        }
        Iterator it = k2.iterator();
        while (it.hasNext()) {
            j10.n(g((jy) it.next()));
        }
        Iterator it2 = k.iterator();
        while (it2.hasNext()) {
            d((jy) it2.next());
        }
        e();
        c();
        return k2.size();
    }

    @Override // defpackage.vl1
    public final j10 z(Object obj, j10 j10Var) {
        return a(obj, j10Var, null);
    }
}
