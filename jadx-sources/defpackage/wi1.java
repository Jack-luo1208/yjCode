package defpackage;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class wi1 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;
    public final Object g;

    public wi1(int i) {
        this.a = 0;
        this.b = i;
        if (i <= 0) {
            ya.i("maxSize <= 0");
            throw null;
        }
        this.f = new sq(1);
        this.g = new ms1(21);
    }

    public wi1(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.a = 1;
        this.g = staggeredGridLayoutManager;
        this.f = new ArrayList();
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = 0;
        this.e = i;
    }

    public void a() {
        View view = (View) ((ArrayList) this.f).get(r0.size() - 1);
        qw2 qw2Var = (qw2) view.getLayoutParams();
        this.c = ((StaggeredGridLayoutManager) this.g).r.f(view);
        qw2Var.getClass();
    }

    public void b() {
        ((ArrayList) this.f).clear();
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = 0;
    }

    public int c() {
        return ((StaggeredGridLayoutManager) this.g).w ? e(r1.size() - 1, -1) : e(0, ((ArrayList) this.f).size());
    }

    public int d() {
        return ((StaggeredGridLayoutManager) this.g).w ? e(0, ((ArrayList) this.f).size()) : e(r1.size() - 1, -1);
    }

    public int e(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.g;
        int o = staggeredGridLayoutManager.r.o();
        int k = staggeredGridLayoutManager.r.k();
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View view = (View) ((ArrayList) this.f).get(i);
            int i4 = staggeredGridLayoutManager.r.i(view);
            int f = staggeredGridLayoutManager.r.f(view);
            boolean z = i4 <= k;
            boolean z2 = f >= o;
            if (z && z2 && (i4 < o || f > k)) {
                return ve2.H(view);
            }
            i += i3;
        }
        return -1;
    }

    public Object f(Object obj) {
        synchronized (((ms1) this.g)) {
            sq sqVar = (sq) this.f;
            sqVar.getClass();
            Object obj2 = sqVar.a.get(obj);
            if (obj2 != null) {
                this.d++;
                return obj2;
            }
            this.e++;
            return null;
        }
    }

    public int g(int i) {
        int i2 = this.c;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (((ArrayList) this.f).size() == 0) {
            return i;
        }
        a();
        return this.c;
    }

    public View h(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.g;
        ArrayList arrayList = (ArrayList) this.f;
        View view = null;
        if (i2 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.w && ve2.H(view2) >= i) || ((!staggeredGridLayoutManager.w && ve2.H(view2) <= i) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            View view3 = (View) arrayList.get(i3);
            if ((staggeredGridLayoutManager.w && ve2.H(view3) <= i) || ((!staggeredGridLayoutManager.w && ve2.H(view3) >= i) || !view3.hasFocusable())) {
                break;
            }
            i3++;
            view = view3;
        }
        return view;
    }

    public int i(int i) {
        ArrayList arrayList = (ArrayList) this.f;
        int i2 = this.b;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (arrayList.size() == 0) {
            return i;
        }
        View view = (View) arrayList.get(0);
        qw2 qw2Var = (qw2) view.getLayoutParams();
        this.b = ((StaggeredGridLayoutManager) this.g).r.i(view);
        qw2Var.getClass();
        return this.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x008b, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(java.lang.Object r5, java.lang.Object r6) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.g
            ms1 r0 = (defpackage.ms1) r0
            monitor-enter(r0)
            int r1 = r4.c     // Catch: java.lang.Throwable -> L1e
            int r1 = r1 + 1
            r4.c = r1     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r1 = r4.f     // Catch: java.lang.Throwable -> L1e
            sq r1 = (defpackage.sq) r1     // Catch: java.lang.Throwable -> L1e
            java.util.LinkedHashMap r1 = r1.a     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r5 = r1.put(r5, r6)     // Catch: java.lang.Throwable -> L1e
            if (r5 == 0) goto L21
            int r6 = r4.c     // Catch: java.lang.Throwable -> L1e
            int r6 = r6 + (-1)
            r4.c = r6     // Catch: java.lang.Throwable -> L1e
            goto L21
        L1e:
            r4 = move-exception
            goto L96
        L21:
            monitor-exit(r0)
            int r6 = r4.b
        L24:
            java.lang.Object r0 = r4.g
            ms1 r0 = (defpackage.ms1) r0
            monitor-enter(r0)
            int r1 = r4.c     // Catch: java.lang.Throwable -> L3e
            if (r1 < 0) goto L8c
            java.lang.Object r1 = r4.f     // Catch: java.lang.Throwable -> L3e
            sq r1 = (defpackage.sq) r1     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r1 = r1.a     // Catch: java.lang.Throwable -> L3e
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L40
            int r1 = r4.c     // Catch: java.lang.Throwable -> L3e
            if (r1 != 0) goto L8c
            goto L40
        L3e:
            r4 = move-exception
            goto L94
        L40:
            int r1 = r4.c     // Catch: java.lang.Throwable -> L3e
            if (r1 <= r6) goto L8a
            java.lang.Object r1 = r4.f     // Catch: java.lang.Throwable -> L3e
            sq r1 = (defpackage.sq) r1     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r1 = r1.a     // Catch: java.lang.Throwable -> L3e
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L51
            goto L8a
        L51:
            java.lang.Object r1 = r4.f     // Catch: java.lang.Throwable -> L3e
            sq r1 = (defpackage.sq) r1     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r1 = r1.a     // Catch: java.lang.Throwable -> L3e
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L3e
            r1.getClass()     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r1 = defpackage.us.j0(r1)     // Catch: java.lang.Throwable -> L3e
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L3e
            if (r1 != 0) goto L68
            monitor-exit(r0)
            return r5
        L68:
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r3 = r4.f     // Catch: java.lang.Throwable -> L3e
            sq r3 = (defpackage.sq) r3     // Catch: java.lang.Throwable -> L3e
            r3.getClass()     // Catch: java.lang.Throwable -> L3e
            r2.getClass()     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r3 = r3.a     // Catch: java.lang.Throwable -> L3e
            r3.remove(r2)     // Catch: java.lang.Throwable -> L3e
            int r2 = r4.c     // Catch: java.lang.Throwable -> L3e
            r1.getClass()     // Catch: java.lang.Throwable -> L3e
            int r2 = r2 + (-1)
            r4.c = r2     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)
            goto L24
        L8a:
            monitor-exit(r0)
            return r5
        L8c:
            java.lang.String r4 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3e
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L3e
            throw r5     // Catch: java.lang.Throwable -> L3e
        L94:
            monitor-exit(r0)
            throw r4
        L96:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi1.j(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public String toString() {
        String str;
        switch (this.a) {
            case 0:
                synchronized (((ms1) this.g)) {
                    try {
                        int i = this.d;
                        int i2 = this.e + i;
                        str = "LruCache[maxSize=" + this.b + ",hits=" + this.d + ",misses=" + this.e + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }
}
