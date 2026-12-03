package defpackage;

import android.graphics.Bitmap;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j10 implements Cloneable, Closeable {
    public static final h10 l;
    public static final nb0 m;
    public boolean h = false;
    public final mr2 i;
    public final js j;
    public final Throwable k;

    static {
        int i = 15;
        l = new h10(i);
        m = new nb0(i);
    }

    public j10(Object obj, ri2 ri2Var, js jsVar, Throwable th, boolean z) {
        this.i = new mr2(obj, ri2Var, z);
        this.j = jsVar;
        this.k = th;
    }

    public j10(mr2 mr2Var, js jsVar, Throwable th) {
        int i;
        boolean z;
        mr2Var.getClass();
        this.i = mr2Var;
        synchronized (mr2Var) {
            synchronized (mr2Var) {
                i = mr2Var.b;
                z = i > 0;
            }
            this.j = jsVar;
            this.k = th;
        }
        if (!z) {
            throw new qf("Null shared reference");
        }
        mr2Var.b = i + 1;
        this.j = jsVar;
        this.k = th;
    }

    public static boolean D(j10 j10Var) {
        return j10Var != null && j10Var.y();
    }

    public static j10 J(Closeable closeable) {
        return K(closeable, l, m);
    }

    public static j10 K(Object obj, ri2 ri2Var, js jsVar) {
        if (obj == null) {
            return null;
        }
        jsVar.f();
        if (!(obj instanceof Bitmap)) {
            boolean z = obj instanceof hs;
        }
        return new j10(obj, ri2Var, jsVar, null, true);
    }

    public static j10 m(j10 j10Var) {
        if (j10Var != null) {
            return j10Var.j();
        }
        return null;
    }

    public static void n(j10 j10Var) {
        if (j10Var != null) {
            j10Var.close();
        }
    }

    public static void r(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                n((j10) it.next());
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final j10 clone() {
        aq1.p(y());
        return new j10(this.i, this.j, this.k != null ? new Throwable() : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0079 A[ORIG_RETURN, RETURN] */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void close() {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.h     // Catch: java.lang.Throwable -> L7
            if (r0 == 0) goto La
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r0 = move-exception
            goto L89
        La:
            r0 = 1
            r4.h = r0     // Catch: java.lang.Throwable -> L7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7
            mr2 r1 = r4.i
            monitor-enter(r1)
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L7a
            int r4 = r1.b     // Catch: java.lang.Throwable -> L84
            r2 = 0
            if (r4 <= 0) goto L19
            r3 = r0
            goto L1a
        L19:
            r3 = r2
        L1a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7a
            if (r3 == 0) goto L7c
            if (r4 <= 0) goto L20
            r2 = r0
        L20:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L7a
            defpackage.aq1.l(r4)     // Catch: java.lang.Throwable -> L7a
            int r4 = r1.b     // Catch: java.lang.Throwable -> L7a
            int r4 = r4 - r0
            r1.b = r4     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r1)
            if (r4 != 0) goto L79
            monitor-enter(r1)
            java.lang.Object r4 = r1.a     // Catch: java.lang.Throwable -> L76
            r2 = 0
            r1.a = r2     // Catch: java.lang.Throwable -> L76
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L79
            ri2 r1 = r1.c
            if (r1 == 0) goto L3f
            r1.a(r4)
        L3f:
            java.util.IdentityHashMap r1 = defpackage.mr2.d
            monitor-enter(r1)
            java.lang.Object r2 = r1.get(r4)     // Catch: java.lang.Throwable -> L5a
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L5a
            if (r2 != 0) goto L5c
            java.lang.String r0 = "SharedReference"
            java.lang.String r2 = "No entry in sLiveObjects for value of type %s"
            java.lang.Class r4 = r4.getClass()     // Catch: java.lang.Throwable -> L5a
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L5a
            defpackage.wg0.w(r0, r2, r4)     // Catch: java.lang.Throwable -> L5a
            goto L72
        L5a:
            r4 = move-exception
            goto L74
        L5c:
            int r3 = r2.intValue()     // Catch: java.lang.Throwable -> L5a
            if (r3 != r0) goto L66
            r1.remove(r4)     // Catch: java.lang.Throwable -> L5a
            goto L72
        L66:
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L5a
            int r2 = r2 - r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L5a
            r1.put(r4, r0)     // Catch: java.lang.Throwable -> L5a
        L72:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5a
            goto L79
        L74:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5a
            throw r4
        L76:
            r4 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L76
            throw r4
        L79:
            return
        L7a:
            r4 = move-exception
            goto L87
        L7c:
            qf r4 = new qf     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = "Null shared reference"
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L7a
            throw r4     // Catch: java.lang.Throwable -> L7a
        L84:
            r4 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L84
            throw r4     // Catch: java.lang.Throwable -> L7a
        L87:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7a
            throw r4
        L89:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j10.close():void");
    }

    public final void finalize() {
        try {
            synchronized (this) {
                if (this.h) {
                    super.finalize();
                    return;
                }
                Object a = this.i.a();
                wg0.v("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.i)), a == null ? null : a.getClass().getName());
                js jsVar = this.j;
                if (jsVar != null) {
                    jsVar.k(this.i, this.k);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    public synchronized j10 j() {
        if (!y()) {
            return null;
        }
        return clone();
    }

    public final synchronized Object u() {
        Object a;
        aq1.p(!this.h);
        a = this.i.a();
        a.getClass();
        return a;
    }

    public synchronized boolean y() {
        return !this.h;
    }
}
